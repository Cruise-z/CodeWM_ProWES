"""
Protocol-level test for the Snake Game.

This test ensures basic runtime wiring and validates one small core rule
by testing the collision detection between snake and food.
"""

import pytest
from unittest.mock import patch, MagicMock

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main modules can be imported and instantiated without errors."""
    # Test importing modules
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
    
    # Test instantiating Game
    game = Game()
    assert game is not None
    assert hasattr(game, 'snake')
    assert hasattr(game, 'food')
    assert hasattr(game, 'score')


def test_collision_detection():
    """Test the core collision rule between snake head and food."""
    # Create test data
    snake_head = (100, 100)
    food_position = (100, 100)
    segment_size = 20
    
    # Test collision when snake head and food are at the same position
    result = Collision.check_collision_with_food(snake_head, food_position, segment_size)
    assert result is True
    
    # Test no collision when snake head and food are at different positions
    food_position = (120, 100)
    result = Collision.check_collision_with_food(snake_head, food_position, segment_size)
    assert result is False
    
    # Test no collision when snake head and food are at different positions (vertical)
    food_position = (100, 120)
    result = Collision.check_collision_with_food(snake_head, food_position, segment_size)
    assert result is False


def test_snake_growth():
    """Test that the snake grows when it eats food."""
    # Create snake
    snake = Snake(initial_position=(100, 100), segment_size=20, initial_length=3)
    
    # Store initial segments count
    initial_segments = len(snake.get_body())
    
    # Grow snake
    snake.grow()
    
    # Check that snake has grown
    final_segments = len(snake.get_body())
    assert final_segments == initial_segments + 1


def test_food_generation():
    """Test that food generates at a valid position."""
    # Create food
    food = Food(screen_width=800, screen_height=600, segment_size=20)
    
    # Get initial position
    initial_position = food.get_position()
    
    # Generate new food
    food.generate_food()
    
    # Check that new position is different (probabilistically)
    new_position = food.get_position()
    # Note: We can't guarantee they won't be equal, but they should be valid
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2
    assert isinstance(new_position[0], int)
    assert isinstance(new_position[1], int)
    # Check position is within bounds
    assert 0 <= new_position[0] <= 780  # 800 - 20
    assert 0 <= new_position[1] <= 580  # 600 - 20


def test_wall_collision():
    """Test wall collision detection."""
    # Create test case where snake head is outside boundaries
    snake_head = (-10, 100)
    screen_width = 800
    screen_height = 600
    segment_size = 20
    
    result = Collision.check_collision_with_walls(snake_head, screen_width, screen_height, segment_size)
    assert result is True
    
    # Test case where snake head is inside boundaries
    snake_head = (100, 100)
    result = Collision.check_collision_with_walls(snake_head, screen_width, screen_height, segment_size)
    assert result is False
    
    # Test boundary condition (at edge)
    snake_head = (800, 100)  # At right boundary
    result = Collision.check_collision_with_walls(snake_head, screen_width, screen_height, segment_size)
    assert result is True


def test_self_collision():
    """Test self collision detection."""
    # Create snake with a self collision (head overlapping body)
    segments = [(100, 100), (80, 100), (60, 100), (100, 100)]  # Head overlaps body
    segment_size = 20
    
    result = Collision.check_collision_with_self(segments, segment_size)
    assert result is True
    
    # Create snake without self collision
    segments = [(100, 100), (80, 100), (60, 100), (40, 100)]
    result = Collision.check_collision_with_self(segments, segment_size)
    assert result is False


def test_game_initialization():
    """Test that game initializes correctly."""
    # Create game with default parameters
    game = Game()
    
    # Check basic attributes
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.score == 0
    assert game.game_over is False
    assert game.running is True
    assert game.snake is not None
    assert game.food is not None


def test_game_reset():
    """Test that game reset works correctly."""
    # Create game
    game = Game()
    
    # Modify game state
    game.score = 50
    game.game_over = True
    original_snake = game.snake
    original_food = game.food
    
    # Reset game
    game.reset_game()
    
    # Check that game state was reset
    assert game.score == 0
    assert game.game_over is False
    assert game.snake is not None
    assert game.food is not None
    # Check that new instances were created
    assert game.snake != original_snake
    assert game.food != original_food


def test_snake_movement():
    """Test that snake movement updates position correctly."""
    # Create snake
    snake = Snake(initial_position=(100, 100), segment_size=20, initial_length=3)
    
    # Store initial head position
    initial_head = snake.get_head()
    
    # Move snake
    snake.move()
    
    # Check that head moved
    new_head = snake.get_head()
    assert new_head != initial_head
    
    # Check that it moved in the correct direction (default is RIGHT)
    expected_x = initial_head[0] + 20
    expected_y = initial_head[1]
    assert new_head == (expected_x, expected_y)


def test_snake_direction_change():
    """Test that snake changes direction correctly."""
    # Create snake
    snake = Snake(initial_position=(100, 100), segment_size=20, initial_length=3)
    
    # Check initial direction
    assert snake.direction == "RIGHT"
    assert snake.next_direction == "RIGHT"
    
    # Change direction
    snake.change_direction("UP")
    
    # Check direction was updated
    assert snake.next_direction == "UP"
    
    # Move snake to apply direction
    snake.move()
    
    # Check direction was applied
    assert snake.direction == "UP"
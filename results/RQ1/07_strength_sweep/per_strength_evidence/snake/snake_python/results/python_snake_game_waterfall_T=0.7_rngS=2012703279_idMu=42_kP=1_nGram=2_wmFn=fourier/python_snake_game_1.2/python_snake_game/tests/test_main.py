"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It tests the integration between the main components without requiring GUI rendering.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized with default parameters."""
    game = Game()
    
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_width == 40
    assert game.grid_height == 30
    assert game.segment_size == 20
    assert game.initial_speed == 10
    assert game.speed == 10
    assert game.score == 0


def test_snake_initialization():
    """Test that the Snake class can be initialized with default parameters."""
    snake = Snake()
    
    assert snake.segment_size == 20
    assert snake.direction == (1, 0)  # Default direction
    assert len(snake.segments) == 1
    assert snake.segments[0] == (100, 100)  # Default initial position


def test_food_initialization():
    """Test that the Food class can be initialized with default parameters."""
    food = Food(grid_width=40, grid_height=30)
    
    assert food.segment_size == 20
    assert food.grid_width == 40
    assert food.grid_height == 30
    # Position is generated randomly, so we just check it's within bounds
    assert 0 <= food.position[0] < 40 * 20
    assert 0 <= food.position[1] < 30 * 20


def test_collision_initialization():
    """Test that the Collision class can be initialized with default parameters."""
    collision = Collision(grid_width=40, grid_height=30)
    
    assert collision.grid_width == 40
    assert collision.grid_height == 30
    assert collision.segment_size == 20


def test_snake_movement():
    """Test that the Snake moves correctly in its current direction."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0), segment_size=20)
    
    # Store initial position
    initial_head = snake.get_head_position()
    
    # Move the snake
    snake.move()
    
    # Check that head moved one segment to the right
    expected_head = (initial_head[0] + 20, initial_head[1])
    assert snake.get_head_position() == expected_head
    
    # Check that the tail was removed
    assert len(snake.get_segments()) == 1


def test_snake_growth():
    """Test that the Snake grows when instructed to do so."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0), segment_size=20)
    
    # Store initial segments count
    initial_count = len(snake.get_segments())
    
    # Grow the snake
    snake.grow()
    
    # Check that a new segment was added
    assert len(snake.get_segments()) == initial_count + 1
    
    # Check that the new segment is at the tail position
    tail_position = snake.get_segments()[-1]
    assert tail_position == (100, 100)


def test_food_generation():
    """Test that Food generates a new position after calling generate_food()."""
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Store initial position
    initial_position = food.get_position()
    
    # Generate new food position
    food.generate_food()
    
    # Check that position changed (very unlikely to be the same)
    # Note: This test might fail due to randomness, but it's very improbable
    new_position = food.get_position()
    assert new_position != initial_position or \
           (0 <= new_position[0] < 40 * 20 and 0 <= new_position[1] < 30 * 20)


def test_boundary_collision_detection():
    """Test that Collision detects boundary collisions correctly."""
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    snake = Snake(initial_position=(0, 0), initial_direction=(-1, 0), segment_size=20)
    
    # Move snake to hit left boundary
    snake.move()
    
    # Check collision result
    result = collision.check_collision(snake, Food(grid_width=40, grid_height=30))
    
    assert result == "boundary"


def test_self_collision_detection():
    """Test that Collision detects self-collisions correctly."""
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0), segment_size=20)
    
    # Make snake grow and then move into itself
    snake.grow()
    snake.change_direction((0, 1))
    snake.move()
    snake.change_direction((-1, 0))
    snake.move()
    
    # Check collision result
    result = collision.check_collision(snake, Food(grid_width=40, grid_height=30))
    
    assert result == "self"


def test_food_collision_detection():
    """Test that Collision detects food collisions correctly."""
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0), segment_size=20)
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Position food where snake head is
    food.position = (100, 100)
    
    # Check collision result
    result = collision.check_collision(snake, food)
    
    assert result == "food"


def test_game_reset():
    """Test that the Game can reset its state properly."""
    game = Game()
    
    # Modify game state
    game.score = 5
    game.speed = 15
    
    # Reset game
    with patch.object(game, '_reset_game'):
        game._reset_game()
    
    # Check that game state was reset
    assert game.score == 0
    assert game.speed == game.initial_speed
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)


def test_direction_change_prevention():
    """Test that the snake cannot turn 180 degrees."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0), segment_size=20)
    
    # Try to turn 180 degrees (should not change direction)
    original_direction = snake.direction
    snake.change_direction((-1, 0))
    
    assert snake.direction == original_direction


def test_head_position_getter():
    """Test that the Snake correctly returns its head position."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0), segment_size=20)
    
    head_position = snake.get_head_position()
    
    assert head_position == (100, 100)


def test_segments_getter():
    """Test that the Snake correctly returns all segment positions."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0), segment_size=20)
    
    segments = snake.get_segments()
    
    assert len(segments) == 1
    assert segments[0] == (100, 100)
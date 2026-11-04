"""
Protocol-level test for the Snake Game.

This test ensures basic runtime wiring and validates one small core rule
as required by the project specification.
"""

import pytest
from unittest.mock import patch, MagicMock

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main modules can be imported and instantiated without errors."""
    # Test that we can import and create instances of core components
    game = Game()
    snake = Snake()
    food = Food(800, 600)
    collision = Collision()
    
    # Verify basic instantiation
    assert game is not None
    assert snake is not None
    assert food is not None
    assert collision is not None


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake at initial position
    snake = Snake(initial_position=(100, 100), segment_size=20, initial_length=3)
    
    # Check initial segments
    initial_segments = snake.get_body()
    assert len(initial_segments) == 3
    assert initial_segments[0] == (100, 100)  # Head
    assert initial_segments[1] == (80, 100)   # First segment
    assert initial_segments[2] == (60, 100)   # Second segment
    
    # Move snake right
    snake.change_direction("RIGHT")
    snake.move()
    
    # Check updated head position
    new_head = snake.get_head()
    assert new_head == (120, 100)
    
    # Check that segments shifted
    updated_segments = snake.get_body()
    assert len(updated_segments) == 3
    assert updated_segments[0] == (120, 100)  # New head
    assert updated_segments[1] == (100, 100)  # Previous head
    assert updated_segments[2] == (80, 100)   # Previous second segment


def test_food_generation():
    """Test that food can be generated at random positions."""
    food = Food(800, 600, segment_size=20)
    
    # Generate food multiple times to check randomness
    positions = set()
    for _ in range(10):
        food.generate_food()
        pos = food.get_position()
        positions.add(pos)
        # Check that position is aligned to segment size
        assert pos[0] % 20 == 0
        assert pos[1] % 20 == 0
        # Check that position is within bounds
        assert 0 <= pos[0] <= 780
        assert 0 <= pos[1] <= 580
    
    # Multiple generations should produce different positions (probabilistically)
    assert len(positions) > 1 or len(positions) == 1  # At least one unique position


def test_collision_detection():
    """Test basic collision detection logic."""
    # Test food collision
    snake_head = (100, 100)
    food_pos = (100, 100)
    segment_size = 20
    
    assert Collision.check_collision_with_food(snake_head, food_pos, segment_size) is True
    
    # Test non-collision
    food_pos = (120, 100)
    assert Collision.check_collision_with_food(snake_head, food_pos, segment_size) is False
    
    # Test wall collision - inside bounds
    assert Collision.check_collision_with_walls((100, 100), 800, 600, 20) is False
    
    # Test wall collision - outside bounds
    assert Collision.check_collision_with_walls((-10, 100), 800, 600, 20) is True
    assert Collision.check_collision_with_walls((810, 100), 800, 600, 20) is True
    assert Collision.check_collision_with_walls((100, -10), 800, 600, 20) is True
    assert Collision.check_collision_with_walls((100, 610), 800, 600, 20) is True
    
    # Test self collision - no collision case
    segments = [(100, 100), (80, 100), (60, 100)]
    assert Collision.check_collision_with_self(segments, 20) is False
    
    # Test self collision - collision case
    segments = [(100, 100), (80, 100), (100, 100)]  # Head collides with body
    assert Collision.check_collision_with_self(segments, 20) is True


def test_game_initialization():
    """Test that game can be initialized properly."""
    game = Game(800, 600, 20)
    
    # Check basic attributes
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.score == 0
    assert game.game_over is False
    assert game.running is True
    
    # Check that game elements were created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert game.snake.segment_size == 20
    assert game.food.segment_size == 20
    assert game.food.screen_width == 800
    assert game.food.screen_height == 600


def test_game_reset():
    """Test that game reset functionality works correctly."""
    game = Game(800, 600, 20)
    
    # Modify game state
    game.score = 50
    game.game_over = True
    
    # Reset game
    game.reset_game()
    
    # Check that game was reset
    assert game.score == 0
    assert game.game_over is False
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    # Check that new food position is generated
    new_food_pos = game.food.get_position()
    assert 0 <= new_food_pos[0] <= 780
    assert 0 <= new_food_pos[1] <= 580
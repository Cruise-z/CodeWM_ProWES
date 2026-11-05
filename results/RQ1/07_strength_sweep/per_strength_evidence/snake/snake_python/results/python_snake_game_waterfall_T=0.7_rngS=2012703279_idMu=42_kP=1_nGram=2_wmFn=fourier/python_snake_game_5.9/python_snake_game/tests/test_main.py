"""
Protocol-level test for the Snake Game.

This test ensures basic runtime wiring and validates one small core rule
by testing the fundamental game components without UI dependencies.
"""

import pytest
from unittest.mock import patch, MagicMock
from typing import Optional

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    game = Game(screen_width=800, screen_height=600, segment_size=20)
    
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.running is True
    assert game.score == 0
    assert game.game_over is False
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)


def test_snake_initialization():
    """Test that the Snake object initializes correctly."""
    snake = Snake(initial_position=(100, 100), segment_size=20, initial_length=3)
    
    assert snake.segment_size == 20
    assert snake.direction == (1, 0)  # Right
    assert len(snake.segments) == 3
    assert snake.segments[0] == (100, 100)  # Head position
    assert snake.segments[1] == (80, 100)   # First segment
    assert snake.segments[2] == (60, 100)   # Second segment


def test_food_initialization():
    """Test that the Food object initializes correctly."""
    food = Food(grid_width=800, grid_height=600, segment_size=20)
    
    assert food.grid_width == 800
    assert food.grid_height == 600
    assert food.segment_size == 20
    # Position should be within valid grid bounds
    assert 0 <= food.position[0] < 800
    assert 0 <= food.position[1] < 600
    assert food.position[0] % 20 == 0  # Aligned to grid
    assert food.position[1] % 20 == 0  # Aligned to grid


def test_collision_detection_with_self():
    """Test collision detection with snake's own body."""
    # Create a snake with a self-collision scenario
    snake = Snake(initial_position=(100, 100), segment_size=20, initial_length=3)
    # Manually place body segments to create a collision
    snake.segments = [(100, 100), (80, 100), (60, 100), (100, 100)]  # Head collides with tail
    
    head = snake.get_head()
    body = snake.get_body()[1:]
    
    # Check collision with self
    result = Collision.check_collision_with_self(head, body)
    assert result is True


def test_collision_detection_with_boundary():
    """Test collision detection with game boundaries."""
    # Test boundary collision (outside top-left corner)
    head = (-10, 100)
    result = Collision.check_collision_with_boundary(head, 800, 600, 20)
    assert result is True
    
    # Test boundary collision (outside bottom-right corner)
    head = (810, 610)
    result = Collision.check_collision_with_boundary(head, 800, 600, 20)
    assert result is True
    
    # Test valid position inside boundary
    head = (100, 100)
    result = Collision.check_collision_with_boundary(head, 800, 600, 20)
    assert result is False


def test_food_eating_scenario():
    """Test that food eating is properly detected."""
    # Set up snake head at food position
    head = (100, 100)
    food_pos = (100, 100)
    
    result = Collision.check_eating_food(head, food_pos)
    assert result is True
    
    # Set up snake head at different position
    head = (120, 100)
    result = Collision.check_eating_food(head, food_pos)
    assert result is False


def test_snake_movement():
    """Test that snake moves correctly in all directions."""
    snake = Snake(initial_position=(100, 100), segment_size=20, initial_length=3)
    
    # Move right
    snake.change_direction((1, 0))
    snake.move()
    expected_head = (120, 100)
    assert snake.get_head() == expected_head
    
    # Move down
    snake.change_direction((0, 1))
    snake.move()
    expected_head = (120, 120)
    assert snake.get_head() == expected_head
    
    # Move left
    snake.change_direction((-1, 0))
    snake.move()
    expected_head = (100, 120)
    assert snake.get_head() == expected_head
    
    # Move up
    snake.change_direction((0, -1))
    snake.move()
    expected_head = (100, 100)
    assert snake.get_head() == expected_head


def test_snake_growth():
    """Test that snake grows when instructed."""
    snake = Snake(initial_position=(100, 100), segment_size=20, initial_length=3)
    initial_length = len(snake.segments)
    
    snake.grow()
    
    # Check that snake grew by one segment
    assert len(snake.segments) == initial_length + 1
    # Check that new segment is at the tail position
    assert snake.segments[-1] == snake.segments[-2]


def test_game_reset():
    """Test that game resets properly."""
    game = Game(screen_width=800, screen_height=600, segment_size=20)
    
    # Modify game state
    game.score = 10
    game.game_over = True
    original_snake_segments = game.snake.segments[:]
    original_food_pos = game.food.position
    
    # Reset game
    game._reset_game()
    
    # Check that game state was reset
    assert game.score == 0
    assert game.game_over is False
    # Check that snake was reset
    assert game.snake.segments != original_snake_segments
    # Check that food position changed
    assert game.food.position != original_food_pos
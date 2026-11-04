"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch, MagicMock
import pygame

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the game can be instantiated and run without errors."""
    # Test that we can create a game instance
    game = Game()
    
    # Verify that the game has the expected components
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_score')
    assert hasattr(game, '_game_over')
    
    # Verify the components are of correct types
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_core_rule_snake_movement():
    """Test the basic snake movement functionality."""
    # Create a snake at a known position
    initial_position = (100, 100)
    snake = Snake(initial_position=initial_position, segment_size=20)
    
    # Verify initial state
    assert snake.get_length() == 1
    assert snake.get_position() == initial_position
    
    # Move the snake
    snake.move()
    
    # After moving, head should be at new position (right by 20 pixels)
    expected_position = (120, 100)
    assert snake.get_position() == expected_position
    
    # Verify segments list
    segments = snake.get_segments()
    assert len(segments) == 1
    assert segments[0] == expected_position


def test_core_rule_food_generation():
    """Test the basic food generation functionality."""
    # Create food with a simple grid
    grid_size = (400, 400)
    food = Food(grid_size=grid_size, segment_size=20)
    
    # Verify initial position is set
    position = food.get_position()
    assert isinstance(position, tuple)
    assert len(position) == 2
    
    # Verify position is within grid bounds
    x, y = position
    assert 0 <= x < grid_size[0]
    assert 0 <= y < grid_size[1]
    assert x % 20 == 0  # Should be aligned to segment size
    assert y % 20 == 0


def test_core_rule_collision_detection():
    """Test basic collision detection functionality."""
    # Create a simple collision detector
    grid_size = (400, 400)
    collision = Collision(grid_size=grid_size, segment_size=20)
    
    # Test wall collision - head outside grid
    assert collision.check_wall_collision((-10, 100)) == True
    assert collision.check_wall_collision((410, 100)) == True
    assert collision.check_wall_collision((100, -10)) == True
    assert collision.check_wall_collision((100, 410)) == True
    
    # Test wall collision - head inside grid
    assert collision.check_wall_collision((100, 100)) == False
    assert collision.check_wall_collision((0, 0)) == False
    assert collision.check_wall_collision((380, 380)) == False
    
    # Test food collision - same position
    head_pos = (100, 100)
    food_pos = (100, 100)
    assert collision.check_food_collision(head_pos, food_pos) == True
    
    # Test food collision - different positions
    head_pos = (100, 100)
    food_pos = (120, 100)
    assert collision.check_food_collision(head_pos, food_pos) == False


def test_game_over_conditions():
    """Test that game over conditions work correctly."""
    # Create a game instance
    game = Game(screen_size=(400, 400), segment_size=20)
    
    # Verify initial state
    assert game.is_game_over() == False
    assert game.get_score() == 0
    
    # Test wall collision triggers game over
    # We'll directly manipulate the snake to put it outside bounds
    game._snake = Snake(initial_position=(-20, 100), segment_size=20)
    
    # Simulate update game state
    game._update_game_state()
    
    # Game should be over now
    assert game.is_game_over() == True


def test_snake_growth():
    """Test that snake grows when eating food."""
    # Create a snake
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Verify initial length
    assert snake.get_length() == 1
    
    # Grow the snake
    snake.grow()
    
    # Length should increase
    assert snake.get_length() == 2
    
    # Verify segments
    segments = snake.get_segments()
    assert len(segments) == 2
    assert segments[0] == (100, 100)  # Head
    assert segments[1] == (100, 100)  # Tail (same position initially)


def test_direction_change():
    """Test that snake direction changes properly."""
    # Create a snake
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Verify initial direction
    original_direction = snake._direction
    assert original_direction == (1, 0)  # Right
    
    # Change direction to up
    snake.change_direction((0, -1))
    assert snake._direction == (0, -1)
    
    # Try to reverse direction (should not change)
    snake.change_direction((0, 1))  # Down - opposite of up
    assert snake._direction == (0, -1)  # Should remain up
    
    # Change to left direction
    snake.change_direction((-1, 0))
    assert snake._direction == (-1, 0)
    
    # Change to down direction
    snake.change_direction((0, 1))
    assert snake._direction == (0, 1)
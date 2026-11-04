"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the main entry point
works correctly and that core game logic functions as expected.
"""

import sys
from unittest.mock import patch, MagicMock
import pytest

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_main_runtime_wiring():
    """
    Test the basic runtime wiring by ensuring the main entry point
    can be imported and executed without errors.
    """
    # This test mainly ensures that imports work correctly
    # and the basic structure is intact
    
    # Verify that Game class can be instantiated
    game = Game(window_width=800, window_height=600)
    
    # Verify that the game components were created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Verify initial game state
    assert game.score == 0
    assert game.game_over is False
    assert game.running is True


def test_snake_movement_and_growth():
    """
    Test the core rule of snake movement and growth.
    This is a small core rule test focusing on snake behavior.
    """
    # Create a snake at a known position
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Verify initial state
    assert snake.get_head_position() == (100, 100)
    assert len(snake.get_segments()) == 1
    
    # Move the snake
    snake.move()
    # After moving right (default direction), head should be at (120, 100)
    assert snake.get_head_position() == (120, 100)
    
    # Grow the snake
    snake.grow()
    # After growing, snake should have 2 segments
    assert len(snake.get_segments()) == 2
    
    # Move again
    snake.move()
    # Head should now be at (140, 100)
    assert snake.get_head_position() == (140, 100)


def test_food_generation():
    """
    Test that food can be generated at random positions.
    """
    # Create food object
    food = Food(grid_width=20, grid_height=15, segment_size=20)
    
    # Verify initial food position
    pos = food.get_position()
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    
    # Generate new food position
    old_pos = food.get_position()
    food.generate_food()
    new_pos = food.get_position()
    
    # Positions should be different (though not guaranteed, it's highly probable)
    # We're mainly testing that the method runs without error
    assert isinstance(new_pos, tuple)
    assert len(new_pos) == 2


def test_collision_detection():
    """
    Test basic collision detection functionality.
    """
    # Create collision detector
    collision = Collision(grid_width=20, grid_height=15, segment_size=20)
    
    # Test food collision (no collision initially)
    snake_segments = [(100, 100)]
    food_position = (200, 200)
    
    result = collision.check_food_collision(snake_segments, food_position)
    assert result is False
    
    # Test food collision (with collision)
    food_position = (100, 100)
    result = collision.check_food_collision(snake_segments, food_position)
    assert result is True
    
    # Test boundary collision (no collision)
    window_width = 800
    window_height = 600
    snake_segments = [(100, 100)]
    result = collision.check_boundary_collision(snake_segments, window_width, window_height)
    assert result is False
    
    # Test boundary collision (with collision)
    snake_segments = [(-10, 100)]
    result = collision.check_boundary_collision(snake_segments, window_width, window_height)
    assert result is True
    
    # Test self collision (no collision)
    snake_segments = [(100, 100), (120, 100), (140, 100)]
    result = collision.check_self_collision(snake_segments)
    assert result is False
    
    # Test self collision (with collision)
    snake_segments = [(100, 100), (120, 100), (100, 100)]  # Head collides with segment
    result = collision.check_self_collision(snake_segments)
    assert result is True


def test_game_initialization():
    """
    Test that Game class initializes properly with default parameters.
    """
    # Test with default parameters
    game = Game()
    
    # Verify game components
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Verify window dimensions
    assert game.window_width == 800
    assert game.window_height == 600
    
    # Verify grid dimensions
    assert game.grid_width == 20
    assert game.grid_height == 15
    
    # Verify segment size
    assert game.segment_size == 20


def test_snake_direction_change():
    """
    Test that snake can change direction properly and prevent 180-degree turns.
    """
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Initial direction should be right
    assert snake.direction == (1, 0)
    
    # Change direction to up
    snake.change_direction((0, -1))
    assert snake.direction == (0, -1)
    
    # Try to reverse direction (should not change)
    snake.change_direction((0, 1))  # Trying to go down
    assert snake.direction == (0, -1)  # Should remain up
    
    # Change to left
    snake.change_direction((-1, 0))
    assert snake.direction == (-1, 0)
    
    # Change to down
    snake.change_direction((0, 1))
    assert snake.direction == (0, 1)
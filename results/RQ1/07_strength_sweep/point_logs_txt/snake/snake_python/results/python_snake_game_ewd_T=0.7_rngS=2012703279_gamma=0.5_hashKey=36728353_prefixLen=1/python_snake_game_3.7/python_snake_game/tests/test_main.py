"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring the protocol compliance.
"""

import pygame
from unittest.mock import patch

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
    assert hasattr(game, '_running')
    assert hasattr(game, '_score')
    
    # Verify the types of the components
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake at a known position
    snake = Snake((100, 100))
    
    # Verify initial state
    assert snake.head == (100, 100)
    assert len(snake.segments) == 1
    
    # Move the snake
    snake.move()
    
    # After moving, head should have changed
    assert snake.head == (120, 100)  # Moving right by 20 pixels


def test_food_generation():
    """Test that food can be generated at valid positions."""
    # Create food with a simple grid
    food = Food((10, 10))
    
    # Verify food has a position
    assert hasattr(food, 'position')
    
    # Verify position is a tuple
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Test boundary collision
    head_pos = (0, 0)
    bounds = (800, 600)
    result = collision.check_snake_boundary_collision(head_pos, bounds)
    assert result is False  # Should not collide at (0,0) with 800x600 bounds
    
    # Test boundary collision at edge
    head_pos = (-1, 0)
    result = collision.check_snake_boundary_collision(head_pos, bounds)
    assert result is True  # Should collide at -1
    
    # Test self collision
    segments = [(100, 100), (120, 100), (100, 100)]  # Head collides with segment
    result = collision.check_snake_self_collision(segments)
    assert result is True  # Should detect self collision


def test_food_eaten_detection():
    """Test that food eaten detection works correctly."""
    food = Food()
    snake_segments = [(100, 100)]  # Snake head at food position
    
    # Test when snake eats food
    result = food.check_eaten(snake_segments)
    assert result is True
    
    # Test when snake doesn't eat food
    snake_segments = [(120, 100)]  # Snake head at different position
    result = food.check_eaten(snake_segments)
    assert result is False


def test_game_initialization():
    """Test that the game initializes properly with default settings."""
    game = Game()
    
    # Test screen dimensions
    assert game._screen_width == 800
    assert game._screen_height == 600
    
    # Test grid dimensions
    assert game._grid_width == 40  # 800 / 20
    assert game._grid_height == 30  # 600 / 20
    
    # Test game state
    assert game._running is True
    assert game._score == 0
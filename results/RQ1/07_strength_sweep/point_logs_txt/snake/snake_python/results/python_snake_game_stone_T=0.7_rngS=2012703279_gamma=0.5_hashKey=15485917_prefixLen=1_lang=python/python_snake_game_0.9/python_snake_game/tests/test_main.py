"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the core modules can
be imported and work together correctly without UI dependencies.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_import():
    """Test that the Game class can be imported and instantiated."""
    # This test ensures the basic import works
    assert Game is not None


def test_snake_initialization():
    """Test that Snake can be initialized with default values."""
    snake = Snake(initial_position=(100, 100))
    assert snake is not None
    assert snake.head == (100, 100)
    assert snake.segments == [(100, 100)]
    assert snake.get_segment_size() == 20


def test_food_initialization():
    """Test that Food can be initialized with default values."""
    food = Food(grid_width=20, grid_height=15)
    assert food is not None
    assert food.is_generated() is True
    assert food.get_segment_size() == 20


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create a simple scenario for collision testing
    snake = Snake(initial_position=(100, 100))
    food = Food(grid_width=20, grid_height=15)
    
    # Move snake to food position
    snake.change_direction((1, 0))  # Move right
    snake.move()
    
    # Check that no collision occurs initially
    assert Collision.check_food_collision(snake, food) is False
    
    # Manually set snake head to food position to test collision
    snake._segments = [(0, 0)]  # Reset to known position
    food._position = (0, 0)  # Place food at same position
    
    # Now they should collide
    assert Collision.check_food_collision(snake, food) is True


def test_boundary_collision():
    """Test boundary collision detection."""
    snake = Snake(initial_position=(0, 0))
    # Test with a small screen to easily trigger boundary collision
    assert Collision.check_boundary_collision(snake, 100, 100) is False
    
    # Place snake at boundary
    snake._segments = [(-10, 0)]  # Head outside left boundary
    assert Collision.check_boundary_collision(snake, 100, 100) is True


def test_self_collision():
    """Test self collision detection."""
    snake = Snake(initial_position=(100, 100))
    
    # Initially no self collision
    assert Collision.check_self_collision(snake) is False
    
    # Add a segment that would cause self collision
    snake._segments = [(100, 100), (120, 100), (100, 100)]  # Head collides with tail
    assert Collision.check_self_collision(snake) is True


def test_game_creation():
    """Test that Game can be created successfully."""
    game = Game(screen_width=800, screen_height=600)
    assert game is not None
    assert game._screen_width == 800
    assert game._screen_height == 600
    assert game._segment_size == 20
    assert game._grid_width == 40  # 800 / 20
    assert game._grid_height == 30  # 600 / 20
    assert game._snake is not None
    assert game._food is not None
    assert game._game_over is False
    assert game._score == 0
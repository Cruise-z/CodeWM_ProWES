"""
Automated tests for the Python Snake Game.

This module contains tests that verify the basic runtime wiring
and one small core rule of the game.
"""

import pytest
from unittest.mock import patch, MagicMock
from typing import Any

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert game.score == 0
    assert game.game_over is False
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._grid_width == 20
    assert game._grid_height == 15
    assert game._cell_size == 30
    assert game._initial_speed == 100


def test_snake_movement():
    """Test that the Snake class can move in all directions."""
    snake = Snake((10, 10))
    
    # Test moving right
    snake.change_direction("RIGHT")
    snake.move()
    assert snake.head == (11, 10)
    
    # Test moving down
    snake.change_direction("DOWN")
    snake.move()
    assert snake.head == (11, 11)
    
    # Test moving left
    snake.change_direction("LEFT")
    snake.move()
    assert snake.head == (10, 11)
    
    # Test moving up
    snake.change_direction("UP")
    snake.move()
    assert snake.head == (10, 10)


def test_snake_growth():
    """Test that the Snake class grows when instructed."""
    snake = Snake((10, 10))
    
    # Initially snake has 1 segment
    assert len(snake.body) == 1
    
    # Grow the snake
    snake.grow()
    snake.move()
    
    # Snake should now have 2 segments
    assert len(snake.body) == 2
    
    # Grow again
    snake.grow()
    snake.move()
    
    # Snake should now have 3 segments
    assert len(snake.body) == 3


def test_food_generation():
    """Test that the Food class generates food at valid positions."""
    food = Food(20, 15)
    
    # Food position should be within bounds
    x, y = food.position
    assert 0 <= x < 20
    assert 0 <= y < 15
    
    # Generate new food
    old_position = food.position
    food.generate_food()
    new_position = food.position
    
    # New position should be different from old one (very unlikely to be the same)
    assert new_position != old_position


def test_food_eaten_detection():
    """Test that the Food class correctly detects when it's eaten."""
    snake_body = [(10, 10), (9, 10), (8, 10)]
    food = Food(20, 15)
    
    # Set food position to where snake is
    food._position = (10, 10)
    
    # Food should be eaten
    assert food.is_eaten(snake_body) is True
    
    # Set food position elsewhere
    food._position = (5, 5)
    
    # Food should not be eaten
    assert food.is_eaten(snake_body) is False


def test_collision_detection():
    """Test that the Collision class correctly detects collisions."""
    snake = Snake((10, 10))
    food = Food(20, 15)
    
    # Create collision detector
    collision = Collision()
    
    # No collision initially
    assert collision.check_snake_self_collision(snake) is False
    assert collision.check_boundary_collision(snake, 20, 15) is False
    assert collision.check_food_collision(snake, food) is False
    
    # Make snake collide with itself (by making it grow and move back on itself)
    snake.grow()
    snake.change_direction("UP")
    snake.move()
    snake.change_direction("DOWN")
    snake.move()
    
    # Now snake should collide with itself
    assert collision.check_snake_self_collision(snake) is True


def test_boundary_collision():
    """Test boundary collision detection."""
    snake = Snake((0, 0))
    collision = Collision()
    
    # Snake at boundary should collide
    assert collision.check_boundary_collision(snake, 20, 15) is True
    
    # Move snake inside bounds
    snake = Snake((10, 10))
    
    # Snake inside bounds should not collide
    assert collision.check_boundary_collision(snake, 20, 15) is False


def test_game_over_conditions():
    """Test that game over conditions are properly detected."""
    snake = Snake((0, 0))
    collision = Collision()
    
    # Game should be over due to boundary collision
    assert collision.check_game_over(snake, 20, 15) is True
    
    # Reset snake to center
    snake = Snake((10, 10))
    
    # Game should not be over
    assert collision.check_game_over(snake, 20, 15) is False


def test_runtime_wiring():
    """Test basic runtime wiring by creating game and checking imports."""
    # This test ensures that all modules can be imported correctly
    # and that the basic structure works
    
    # Import and create game instance
    game = Game()
    
    # Verify game properties
    assert hasattr(game, 'score')
    assert hasattr(game, 'game_over')
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    
    # Verify that snake, food, and collision objects were created
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
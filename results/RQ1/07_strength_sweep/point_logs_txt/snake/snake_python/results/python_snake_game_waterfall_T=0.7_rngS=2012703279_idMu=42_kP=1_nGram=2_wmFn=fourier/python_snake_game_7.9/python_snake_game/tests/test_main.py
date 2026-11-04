"""
Automated test suite for the Snake Game protocol compliance.

This module contains tests that verify the basic runtime wiring and one small core rule
of the Snake Game implementation, ensuring protocol compliance.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring() -> None:
    """
    Test that the main components can be imported and instantiated correctly.
    
    This test ensures that the basic runtime wiring works as expected,
    verifying that all core components can be imported and created without error.
    """
    # Test that we can import and instantiate the main components
    game = Game()
    snake = Snake()
    food = Food(20, 15)
    collision = Collision()
    
    # Verify basic instantiation
    assert game is not None
    assert snake is not None
    assert food is not None
    assert collision is not None


def test_collision_with_food() -> None:
    """
    Test the collision detection with food.
    
    This test verifies the core rule that when the snake's head is at the same
    position as the food, a collision occurs.
    """
    # Create snake at position (5, 5)
    snake = Snake((5, 5))
    
    # Create food at the same position
    food = Food(20, 15)
    food._position = (5, 5)  # Directly set position for testing
    
    # Check collision - should return True
    result = Collision.check_collision_with_food(snake, food)
    assert result is True
    
    # Create food at different position
    food._position = (10, 10)  # Different position
    
    # Check collision - should return False
    result = Collision.check_collision_with_food(snake, food)
    assert result is False


def test_collision_with_self() -> None:
    """
    Test the collision detection with snake's own body.
    
    This test verifies the core rule that when the snake's head collides with
    any of its body segments, a collision occurs.
    """
    # Create snake with head at (5, 5) and body at (5, 6) and (5, 7)
    snake = Snake((5, 5))
    snake._segments = [(5, 5), (5, 6), (5, 7)]
    
    # Check collision with self - should return True
    result = Collision.check_collision_with_self(snake)
    assert result is True
    
    # Create snake with no self collision
    snake2 = Snake((1, 1))
    snake2._segments = [(1, 1), (2, 1), (3, 1)]
    
    # Check collision with self - should return False
    result = Collision.check_collision_with_self(snake2)
    assert result is False


def test_collision_with_walls() -> None:
    """
    Test the collision detection with game boundaries.
    
    This test verifies the core rule that when the snake's head moves outside
    the game grid boundaries, a collision occurs.
    """
    # Create snake at position inside grid
    snake = Snake((5, 5))
    
    # Check collision with walls - should return False
    result = Collision.check_collision_with_walls(snake, 10, 10)
    assert result is False
    
    # Create snake at boundary edge
    snake2 = Snake((0, 5))
    
    # Check collision with walls - should return True
    result = Collision.check_collision_with_walls(snake2, 10, 10)
    assert result is True
    
    # Create snake outside grid
    snake3 = Snake((-1, 5))
    
    # Check collision with walls - should return True
    result = Collision.check_collision_with_walls(snake3, 10, 10)
    assert result is True
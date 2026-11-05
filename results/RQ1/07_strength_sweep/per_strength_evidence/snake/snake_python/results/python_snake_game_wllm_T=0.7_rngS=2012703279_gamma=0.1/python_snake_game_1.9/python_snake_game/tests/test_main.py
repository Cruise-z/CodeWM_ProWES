"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring works correctly
and verifies one small core rule of the game.
"""

import sys
import os
import pytest
from unittest.mock import patch, MagicMock

# Add the project root to the path to allow imports
sys.path.insert(0, os.path.dirname(os.path.dirname(os.path.abspath(__file__))))

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    # Arrange & Act
    game = Game()
    
    # Assert
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.grid_width == 40
    assert game.grid_height == 30
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert game.score == 0
    assert game.game_over is False


def test_snake_movement():
    """Test that the Snake class can move correctly."""
    # Arrange
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Act
    snake.move()
    
    # Assert
    expected_head = (120, 100)  # Moving right by segment_size
    assert snake.head == expected_head


def test_food_generation():
    """Test that the Food class generates food at valid positions."""
    # Arrange
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Act
    original_position = food.get_position()
    food.generate_food()
    new_position = food.get_position()
    
    # Assert
    # Position should change after generation
    assert original_position != new_position
    # Position should be within grid bounds
    assert 0 <= new_position[0] < 800  # screen_width
    assert 0 <= new_position[1] < 600  # screen_height


def test_collision_detection():
    """Test that the Collision class correctly detects collisions."""
    # Arrange
    collision = Collision(screen_width=800, screen_height=600, segment_size=20)
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Test food collision
    food_position = (100, 100)
    assert collision.check_food_collision(snake.head, food_position) is True
    
    # Test boundary collision - inside
    assert collision.check_boundary_collision((100, 100)) is False
    
    # Test boundary collision - outside left
    assert collision.check_boundary_collision((-10, 100)) is True
    
    # Test boundary collision - outside right
    assert collision.check_boundary_collision((810, 100)) is True
    
    # Test boundary collision - outside top
    assert collision.check_boundary_collision((100, -10)) is True
    
    # Test boundary collision - outside bottom
    assert collision.check_boundary_collision((100, 610)) is True
    
    # Test self collision - no collision
    snake_segments = [(100, 100), (80, 100), (60, 100)]
    assert collision.check_self_collision((100, 100), snake_segments) is False
    
    # Test self collision - collision occurs
    snake_segments_with_collision = [(100, 100), (80, 100), (100, 100)]
    assert collision.check_self_collision((100, 100), snake_segments_with_collision) is True


def test_game_over_conditions():
    """Test that the game properly detects game over conditions."""
    # Arrange
    game = Game()
    
    # Test boundary collision
    game.snake = Snake(initial_position=(-20, 100), segment_size=20)  # Head outside left boundary
    game.update()
    assert game.game_over is True
    
    # Reset game state
    game = Game()
    
    # Test self collision
    game.snake = Snake(initial_position=(100, 100), segment_size=20)
    # Create a snake that will collide with itself
    game.snake._segments = [(100, 100), (80, 100), (60, 100), (40, 100), (20, 100), (100, 100)]
    game.update()
    assert game.game_over is True


def test_runtime_wiring():
    """Test that the main runtime wiring works correctly."""
    # This test ensures that the basic imports and instantiation work as expected
    # Arrange & Act & Assert
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
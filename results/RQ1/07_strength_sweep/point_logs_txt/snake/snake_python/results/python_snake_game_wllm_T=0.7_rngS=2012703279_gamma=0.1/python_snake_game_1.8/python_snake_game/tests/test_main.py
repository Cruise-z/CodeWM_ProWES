"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring works correctly
and validates one small core rule of the game.
"""

import sys
import os
import pytest
from unittest.mock import patch, MagicMock

# Add the project root to the Python path to enable imports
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
    # Position should have changed
    assert original_position != new_position
    # Position should be within grid bounds
    assert 0 <= new_position[0] < 800  # screen_width
    assert 0 <= new_position[1] < 600  # screen_height


def test_collision_detection():
    """Test that the Collision class correctly detects collisions."""
    # Arrange
    collision = Collision(screen_width=800, screen_height=600, segment_size=20)
    snake_segments = [(20, 20), (40, 20), (60, 20)]
    
    # Act & Assert - Food collision
    assert collision.check_food_collision((20, 20), (20, 20)) is True
    assert collision.check_food_collision((20, 20), (40, 20)) is False
    
    # Act & Assert - Boundary collision
    assert collision.check_boundary_collision((0, 0)) is False
    assert collision.check_boundary_collision((-10, 0)) is True
    assert collision.check_boundary_collision((800, 0)) is True
    assert collision.check_boundary_collision((0, 600)) is True
    
    # Act & Assert - Self collision
    assert collision.check_self_collision((20, 20), snake_segments) is True
    assert collision.check_self_collision((100, 100), snake_segments) is False


def test_game_over_conditions():
    """Test that the game properly detects game over conditions."""
    # Arrange
    game = Game()
    
    # Mock the snake and food to control their behavior
    with patch.object(game.snake, 'head', (0, 0)):
        with patch.object(game.snake, 'get_positions', return_value=[(0, 0)]):
            with patch.object(game.food, 'get_position', return_value=(100, 100)):
                # Act
                game.update()
                
                # Assert - Boundary collision should end game
                assert game.game_over is True


def test_runtime_wiring():
    """Test that the main runtime components can be imported and instantiated."""
    # Act & Assert - All required classes can be imported and created
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
    
    # Test instantiation
    game = Game()
    snake = Snake((100, 100))
    food = Food(40, 30)
    collision = Collision(800, 600)
    
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It focuses on testing the integration between the main components without UI dependencies.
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
    # Arrange
    grid_width = 20
    grid_height = 15
    initial_snake_length = 3
    cell_size = 30
    
    # Act
    game = Game(grid_width, grid_height, initial_snake_length, cell_size)
    
    # Assert
    assert game.grid_width == grid_width
    assert game.grid_height == grid_height
    assert game.cell_size == cell_size
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert game.score == 0
    assert game.game_over is False
    assert game.paused is False


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    # Arrange
    initial_position = [(5, 5), (4, 5), (3, 5)]
    
    # Act
    snake = Snake(initial_position)
    
    # Assert
    assert snake.get_body() == initial_position
    assert snake.get_head() == (5, 5)
    assert snake.get_length() == 3


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    # Arrange
    grid_width = 20
    grid_height = 15
    
    # Act
    food = Food(grid_width, grid_height)
    
    # Assert
    assert food.get_position()[0] >= 0
    assert food.get_position()[0] < grid_width
    assert food.get_position()[1] >= 0
    assert food.get_position()[1] < grid_height


def test_collision_detection_wall():
    """Test wall collision detection."""
    # Arrange
    snake = Snake([(0, 0)])
    food = Food(10, 10)
    
    # Act
    result = Collision.check_collision(snake, food, 10, 10)
    
    # Assert
    assert result["collided"] is True
    assert result["type"] == "wall"


def test_collision_detection_self():
    """Test self collision detection."""
    # Arrange
    snake = Snake([(5, 5), (4, 5), (3, 5), (2, 5), (1, 5)])
    snake.change_direction((1, 0))  # Move right
    snake.move()  # Move to collide with itself
    
    food = Food(10, 10)
    
    # Act
    result = Collision.check_collision(snake, food, 10, 10)
    
    # Assert
    assert result["collided"] is True
    assert result["type"] == "self"


def test_collision_detection_food():
    """Test food collision detection."""
    # Arrange
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    food._position = (5, 5)  # Place food where snake is
    
    # Act
    result = Collision.check_collision(snake, food, 10, 10)
    
    # Assert
    assert result["collided"] is True
    assert result["type"] == "food"


def test_collision_detection_none():
    """Test no collision detection."""
    # Arrange
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    food._position = (0, 0)  # Place food away from snake
    
    # Act
    result = Collision.check_collision(snake, food, 10, 10)
    
    # Assert
    assert result["collided"] is False
    assert result["type"] == "none"


def test_snake_movement():
    """Test snake movement logic."""
    # Arrange
    initial_position = [(5, 5), (4, 5), (3, 5)]
    snake = Snake(initial_position)
    
    # Act
    snake.move()
    
    # Assert
    expected_position = [(6, 5), (5, 5), (4, 5)]
    assert snake.get_body() == expected_position
    assert snake.get_head() == (6, 5)


def test_snake_growth():
    """Test snake growth logic."""
    # Arrange
    initial_position = [(5, 5), (4, 5), (3, 5)]
    snake = Snake(initial_position)
    
    # Act
    snake.grow()
    
    # Assert
    expected_position = [(5, 5), (4, 5), (3, 5), (3, 5)]
    assert snake.get_body() == expected_position
    assert snake.get_length() == 4


def test_game_run_method():
    """Test that the game can be initialized and run without errors."""
    # Arrange
    with patch('pygame.init') as mock_init:
        with patch('pygame.display.set_mode') as mock_set_mode:
            with patch('pygame.time.Clock') as mock_clock:
                with patch('pygame.quit') as mock_quit:
                    # Mock the pygame objects to avoid actual display creation
                    mock_set_mode.return_value = MagicMock()
                    mock_clock.return_value = MagicMock()
                    mock_init.return_value = None
                    
                    # Act
                    game = Game()
                    # We don't actually run the full game loop here since it would require
                    # real pygame window handling, but we verify the constructor works
                    result = game.__dict__
                    
                    # Assert
                    assert 'grid_width' in result
                    assert 'grid_height' in result
                    assert 'cell_size' in result
                    assert 'snake' in result
                    assert 'food' in result
                    assert 'collision' in result
                    assert 'score' in result
                    assert 'game_over' in result
                    assert 'paused' in result
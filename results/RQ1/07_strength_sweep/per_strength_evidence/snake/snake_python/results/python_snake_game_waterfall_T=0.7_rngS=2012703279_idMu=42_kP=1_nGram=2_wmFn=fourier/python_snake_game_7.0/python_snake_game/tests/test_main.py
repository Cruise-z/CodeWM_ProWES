"""
Protocol-level test for the Snake Game.

This test ensures basic runtime wiring and validates one small core rule
as required by the project specification.
"""

import sys
from unittest.mock import patch, MagicMock

import pytest

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    # Arrange & Act
    game = Game()
    
    # Assert
    assert game is not None
    assert hasattr(game, '_grid_size')
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_screen')
    assert hasattr(game, '_clock')
    assert hasattr(game, '_font')


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    # Arrange & Act
    snake = Snake()
    
    # Assert
    assert snake is not None
    assert hasattr(snake, '_segments')
    assert hasattr(snake, '_direction')
    assert hasattr(snake, '_growth_pending')
    assert len(snake.segments) == 3  # Default initial length


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    # Arrange & Act
    food = Food()
    
    # Assert
    assert food is not None
    assert hasattr(food, '_grid_size')
    assert hasattr(food, '_position')


def test_collision_detection():
    """Test that collision detection works correctly."""
    # Arrange
    snake_head = (5, 5)
    food_position = (5, 5)
    grid_size = (20, 20)
    
    # Act
    collision_result = Collision.check_collision(snake_head, food_position)
    boundary_collision_result = Collision.check_boundary_collision(snake_head, grid_size)
    
    # Assert
    assert collision_result is True
    assert boundary_collision_result is False
    
    # Test boundary collision
    boundary_snake_head = (-1, 5)
    boundary_collision_result = Collision.check_boundary_collision(boundary_snake_head, grid_size)
    assert boundary_collision_result is True


def test_snake_movement():
    """Test that the snake moves correctly."""
    # Arrange
    initial_position = (10, 10)
    snake = Snake(initial_position, 3, (1, 0))  # Moving right
    
    # Act
    original_segments = snake.segments[:]
    snake.move()
    new_segments = snake.segments[:]
    
    # Assert
    assert len(new_segments) == 3  # Length should remain the same without growth
    assert new_segments[0] == (11, 10)  # Head should have moved right
    assert new_segments[1] == (10, 10)  # Middle segment should have moved to previous head position
    assert new_segments[2] == (9, 10)   # Tail should have moved to previous middle position


def test_snake_growth():
    """Test that the snake grows correctly."""
    # Arrange
    initial_position = (10, 10)
    snake = Snake(initial_position, 3, (1, 0))  # Moving right
    
    # Act
    snake.grow()
    original_segments = snake.segments[:]
    snake.move()
    new_segments = snake.segments[:]
    
    # Assert
    assert len(new_segments) == 4  # Length should increase after growth
    assert new_segments[0] == (11, 10)  # Head should have moved right
    # Previous segments should shift accordingly
    assert new_segments[1] == (10, 10)
    assert new_segments[2] == (9, 10)
    assert new_segments[3] == (8, 10)


def test_food_generation_not_on_snake():
    """Test that food is generated at positions not occupied by snake."""
    # Arrange
    snake_segments = [(5, 5), (6, 5), (7, 5)]
    food = Food((20, 20))
    
    # Act
    food.generate_food(snake_segments)
    food_position = food.position
    
    # Assert
    assert food_position not in snake_segments


def test_game_over_conditions():
    """Test that game over conditions are detected correctly."""
    # Arrange
    game = Game((20, 20), (10, 10), 3)
    
    # Act
    # Test boundary collision - move snake outside boundaries
    game._snake.change_direction((0, 1))  # Make it go down
    game._snake.move()
    game._snake.move()
    game._snake.move()
    game._snake.move()
    game._snake.move()
    game._snake.move()
    game._snake.move()
    game._snake.move()
    game._snake.move()
    game._snake.move()
    game._snake.move()
    game._snake.move()
    game._snake.move()
    game._snake.move()
    game._snake.move()
    game._snake.move()
    game._snake.move()
    game._snake.move()
    game._snake.move()
    game._snake.move()
    game._snake.move()
    
    # Check if game over flag is set due to boundary collision
    game._check_collisions()
    
    # Assert
    assert game._game_over is True


def test_runtime_wiring():
    """Test that runtime entry point can be imported and executed without errors."""
    # Arrange & Act
    try:
        from Main import main
        result = main()
    except ImportError as e:
        pytest.fail(f"Failed to import main: {e}")
    except SystemExit:
        # We expect system exit from main() which is fine
        pass
    
    # If we reach here without exception, test passes
    assert True
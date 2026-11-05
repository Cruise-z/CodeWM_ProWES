"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
as specified in the task requirements. It tests that the game can be
instantiated and runs without errors, and validates a simple core rule
related to snake movement.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    # Arrange & Act
    game = Game()
    
    # Assert
    assert game is not None
    assert game.score == 0
    assert game.game_over is False


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Arrange
    snake = Snake((10, 10))
    
    # Act
    initial_segments = snake.segments
    snake.move()
    moved_segments = snake.segments
    
    # Assert
    assert len(moved_segments) == 2  # Head + 1 segment
    assert moved_segments[0] == (11, 10)  # Head moved right
    assert moved_segments[1] == (10, 10)  # Original head becomes segment


def test_snake_growth():
    """Test that snake grows when instructed."""
    # Arrange
    snake = Snake((10, 10))
    
    # Act
    snake.grow()
    snake.move()  # This should now add a new segment
    segments_after_growth = snake.segments
    
    # Assert
    assert len(segments_after_growth) == 3  # Head + 2 segments
    assert segments_after_growth[0] == (11, 10)  # Head moved right
    assert segments_after_growth[1] == (10, 10)  # Previous head
    assert segments_after_growth[2] == (9, 10)  # New segment added


def test_food_generation():
    """Test that food can be generated at valid positions."""
    # Arrange
    food = Food((20, 20))
    
    # Act
    original_position = food.position
    # Generate new food avoiding snake segments (empty list means no collisions)
    food.generate_food([])
    new_position = food.position
    
    # Assert
    assert new_position != original_position or (new_position[0] == 0 and new_position[1] == 0)


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Arrange
    snake = Snake((10, 10))
    food = Food((20, 20))
    
    # Act & Assert
    # Check self collision (should be false initially)
    assert Collision.check_self_collision(snake) is False
    
    # Check food collision (should be false initially)
    assert Collision.check_food_collision(snake, food) is False
    
    # Check boundary collision (should be false initially)
    assert Collision.check_boundary_collision(snake, (20, 20)) is False


def test_game_runtime_wiring():
    """Test that the main game components can be wired together correctly."""
    # Arrange
    game = Game()
    
    # Act
    # Verify that all required components are accessible
    snake = game._snake
    food = game._food
    collision = game._collision
    
    # Assert
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    assert game.score == 0
    assert game.game_over is False


def test_basic_game_loop_elements():
    """Test that basic game loop elements work as expected."""
    # Arrange
    snake = Snake((5, 5))
    food = Food((10, 10))
    
    # Act
    # Simulate one move
    snake.move()
    head_position = snake.head
    
    # Assert
    assert head_position == (6, 5)  # Should have moved right by 1
    assert len(snake.segments) == 2  # Should have grown by 1 segment
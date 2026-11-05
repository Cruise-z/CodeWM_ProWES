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
    segments_after_grow = snake.segments
    
    # Assert
    assert len(segments_after_grow) == 3  # Original head + 1 segment + growth
    assert segments_after_grow[0] == (11, 10)  # New head position


def test_food_generation():
    """Test that food can be generated at random positions."""
    # Arrange
    food = Food((20, 20))
    
    # Act
    initial_position = food.position
    # Generate new food avoiding snake segments (empty list means no collision)
    food.generate_food([])
    new_position = food.position
    
    # Assert
    assert isinstance(initial_position, tuple)
    assert isinstance(new_position, tuple)
    assert len(initial_position) == 2
    assert len(new_position) == 2


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Arrange
    snake = Snake((10, 10))
    food = Food((20, 20))
    collision = Collision()
    
    # Act & Assert
    # Test self collision (snake collides with itself)
    assert not collision.check_self_collision(snake)
    
    # Test boundary collision (snake outside grid)
    snake_outside = Snake((-1, 10))
    assert collision.check_boundary_collision(snake_outside, (20, 20))
    
    # Test food collision (snake head at food position)
    snake_at_food = Snake(food.position)
    assert collision.check_food_collision(snake_at_food, food)


def test_game_integration():
    """Test that the main game components integrate correctly."""
    # Arrange
    game = Game()
    
    # Act
    # Verify game components are properly initialized
    snake = game._snake
    food = game._food
    collision = game._collision
    
    # Assert
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    assert game.score == 0
    assert game.game_over is False
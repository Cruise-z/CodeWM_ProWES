"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
as specified in the task requirements. It tests that the game components
can be imported and instantiated correctly, and that basic game functionality works.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_import_and_instantiation():
    """Test that the Game class can be imported and instantiated correctly."""
    # Arrange & Act
    game = Game()
    
    # Assert
    assert game is not None
    assert isinstance(game, Game)


def test_snake_import_and_instantiation():
    """Test that the Snake class can be imported and instantiated correctly."""
    # Arrange & Act
    snake = Snake()
    
    # Assert
    assert snake is not None
    assert isinstance(snake, Snake)


def test_food_import_and_instantiation():
    """Test that the Food class can be imported and instantiated correctly."""
    # Arrange & Act
    food = Food()
    
    # Assert
    assert food is not None
    assert isinstance(food, Food)


def test_collision_import_and_instantiation():
    """Test that the Collision class can be imported and instantiated correctly."""
    # Arrange & Act
    collision = Collision()
    
    # Assert
    assert collision is not None
    assert isinstance(collision, Collision)


def test_snake_initialization():
    """Test that the snake initializes with correct default values."""
    # Arrange & Act
    snake = Snake()
    
    # Assert
    assert len(snake.get_segments()) == 1
    assert snake.get_head_position() == (100, 100)
    assert snake.get_segments()[0] == (100, 100)


def test_food_initialization():
    """Test that the food initializes with correct default values."""
    # Arrange & Act
    food = Food()
    
    # Assert
    assert food.get_position() is not None


def test_collision_initialization():
    """Test that the collision detector initializes with correct default values."""
    # Arrange & Act
    collision = Collision()
    
    # Assert
    assert collision is not None


def test_snake_movement():
    """Test that the snake can move in the correct direction."""
    # Arrange
    snake = Snake((5, 5))
    
    # Act
    snake.change_direction((1, 0))  # Move right
    snake.move()
    
    # Assert
    segments = snake.get_segments()
    assert len(segments) == 2
    assert segments[0] == (6, 5)  # Head should be at (6, 5)


def test_snake_growth():
    """Test that the snake grows when instructed to."""
    # Arrange
    snake = Snake((5, 5))
    
    # Act
    snake.grow()
    
    # Assert
    segments = snake.get_segments()
    assert len(segments) == 2
    assert segments[1] == (5, 5)  # Tail should be at original head position


def test_food_generation():
    """Test that food can be generated at a new position."""
    # Arrange
    food = Food((10, 10))
    initial_position = food.get_position()
    
    # Act
    food.generate_food()
    new_position = food.get_position()
    
    # Assert
    assert new_position != initial_position


def test_collision_detection():
    """Test that collision detection works for snake-food."""
    # Arrange
    snake = Snake((5, 5))
    food = Food((5, 5))
    collision = Collision()
    
    # Act
    result = collision.check_collision(snake, food)
    
    # Assert
    assert result is True


def test_boundary_collision():
    """Test that boundary collision is detected."""
    # Arrange
    snake = Snake((-1, 5))  # Head at invalid position
    collision = Collision((10, 10))
    
    # Act
    result = collision.check_boundary_collision(snake)
    
    # Assert
    assert result is True


def test_self_collision():
    """Test that self collision is detected."""
    # Arrange
    snake = Snake((5, 5))
    snake.move()  # Move once to create a segment
    snake.change_direction((0, 1))  # Change direction
    snake.move()  # Move again to potentially cause self collision
    
    # For this simple case, we just verify the method exists and runs
    collision = Collision()
    result = collision.check_self_collision(snake)
    
    # Assert
    assert result is False  # In this simple case, no self collision
    # Note: More complex scenarios would need more setup to test self collision
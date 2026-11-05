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
    """Test that the Game class can be imported and instantiated without errors."""
    # Arrange & Act
    game = Game()
    
    # Assert
    assert game is not None
    assert isinstance(game, Game)


def test_snake_import_and_instantiation():
    """Test that the Snake class can be imported and instantiated without errors."""
    # Arrange & Act
    snake = Snake()
    
    # Assert
    assert snake is not None
    assert isinstance(snake, Snake)


def test_food_import_and_instantiation():
    """Test that the Food class can be imported and instantiated without errors."""
    # Arrange & Act
    food = Food()
    
    # Assert
    assert food is not None
    assert isinstance(food, Food)


def test_collision_import_and_instantiation():
    """Test that the Collision class can be imported and instantiated without errors."""
    # Arrange & Act
    collision = Collision()
    
    # Assert
    assert collision is not None
    assert isinstance(collision, Collision)


def test_snake_initialization():
    """Test that Snake initializes with correct default values."""
    # Arrange & Act
    snake = Snake()
    
    # Assert
    assert len(snake.get_segments()) == 1
    assert snake.get_head_position() == (100, 100)
    assert snake.get_segments()[0] == (100, 100)


def test_food_initialization():
    """Test that Food initializes with correct default values."""
    # Arrange & Act
    food = Food()
    
    # Assert
    assert food.get_position() is not None


def test_collision_food_detection():
    """Test that Collision can detect food collision correctly."""
    # Arrange
    snake = Snake((5, 5))
    food = Food()
    # Position food at snake's head position to create a collision
    food._position = (5, 5)
    
    # Act
    result = Collision.check_food_collision(snake, food)
    
    # Assert
    assert result is True


def test_collision_self_detection():
    """Test that Collision can detect self collision correctly."""
    # Arrange
    snake = Snake((10, 10))
    # Create a scenario where snake head collides with its body
    snake._segments = [(10, 10), (9, 10), (10, 10)]  # Head at (10, 10) and body at same position
    
    # Act
    result = Collision.check_self_collision(snake)
    
    # Assert
    assert result is True


def test_snake_movement():
    """Test that Snake can move in the correct direction."""
    # Arrange
    snake = Snake((5, 5))
    
    # Act
    initial_position = snake.get_head_position()
    snake.change_direction((1, 0))  # Move right
    snake.move()
    new_position = snake.get_head_position()
    
    # Assert
    assert new_position == (6, 5)
    assert initial_position != new_position


def test_snake_growth():
    """Test that Snake can grow when instructed."""
    # Arrange
    snake = Snake((5, 5))
    initial_length = len(snake.get_segments())
    
    # Act
    snake.grow()
    new_length = len(snake.get_segments())
    
    # Assert
    assert new_length == initial_length + 1


def test_food_generation():
    """Test that Food can generate new positions."""
    # Arrange
    food = Food((10, 10))
    initial_position = food.get_position()
    
    # Act
    food.generate_food()
    new_position = food.get_position()
    
    # Assert
    assert new_position != initial_position
    # Check that generated position is within bounds
    assert 0 <= new_position[0] < 10
    assert 0 <= new_position[1] < 10
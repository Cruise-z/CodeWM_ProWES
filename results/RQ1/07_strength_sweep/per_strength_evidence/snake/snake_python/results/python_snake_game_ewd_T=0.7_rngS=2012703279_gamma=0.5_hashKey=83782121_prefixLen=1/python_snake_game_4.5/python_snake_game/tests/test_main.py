"""
Protocol-level test for the Python Snake Game.

This test ensures basic runtime wiring and validates one small core rule
as specified in the project requirements.
"""

import pygame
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
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_screen')
    assert hasattr(game, '_clock')


def test_snake_initialization():
    """Test that the Snake class can be initialized with default values."""
    # Arrange & Act
    snake = Snake()
    
    # Assert
    assert snake is not None
    assert len(snake.segments) == 1
    assert snake.head == (100, 100)
    assert snake._direction == "RIGHT"


def test_food_initialization():
    """Test that the Food class can be initialized with default values."""
    # Arrange & Act
    food = Food()
    
    # Assert
    assert food is not None
    assert food._grid_width == 50
    assert food._grid_height == 50
    assert food._is_eaten is True


def test_collision_initialization():
    """Test that the Collision class can be initialized with default values."""
    # Arrange & Act
    collision = Collision()
    
    # Assert
    assert collision is not None
    assert collision._grid_width == 50
    assert collision._grid_height == 50


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Arrange
    snake = Snake()
    
    # Act
    initial_head = snake.head
    snake.move()
    new_head = snake.head
    
    # Assert
    assert initial_head != new_head
    assert new_head == (110, 100)  # Moving right by 10 units


def test_snake_growth():
    """Test snake growth functionality."""
    # Arrange
    snake = Snake()
    initial_length = len(snake.segments)
    
    # Act
    snake.grow()
    snake.move()
    new_length = len(snake.segments)
    
    # Assert
    assert new_length == initial_length + 1


def test_food_generation():
    """Test food generation functionality."""
    # Arrange
    snake = Snake()
    food = Food()
    
    # Act
    food.generate_food(snake.segments)
    new_position = food.position
    
    # Assert
    assert new_position is not None
    assert not food.is_eaten


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Arrange
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Act
    collision_result = collision.check_collision(snake, food)
    
    # Assert
    assert collision_result == "NONE"


def test_game_over_condition():
    """Test that game properly detects boundary collision."""
    # Arrange
    snake = Snake()
    # Move snake outside boundary to trigger collision
    snake.change_direction("UP")
    for _ in range(20):  # Move enough steps to go out of bounds
        snake.move()
    
    food = Food()
    collision = Collision()
    
    # Act
    collision_result = collision.check_collision(snake, food)
    
    # Assert
    assert collision_result == "BOUNDARY"


def test_basic_runtime_wiring():
    """Test that all core modules can be imported and used together."""
    # Arrange & Act & Assert
    # These imports should not raise ImportError
    from python_snake_game.game import Game
    from python_snake_game.snake import Snake
    from python_snake_game.food import Food
    from python_snake_game.collision import Collision
    
    # Verify we can instantiate and use them
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Basic functionality check
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
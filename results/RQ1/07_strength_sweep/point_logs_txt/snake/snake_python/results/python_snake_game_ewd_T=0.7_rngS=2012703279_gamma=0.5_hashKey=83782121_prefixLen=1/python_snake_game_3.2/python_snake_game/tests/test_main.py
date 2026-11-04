"""
Protocol-level test for the Python Snake Game.

This test ensures basic runtime wiring and validates one small core rule
of the snake game implementation.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    # Arrange & Act
    game = Game()
    
    # Assert
    assert game is not None
    assert isinstance(game, Game)


def test_snake_initialization():
    """Test that the Snake class can be initialized correctly."""
    # Arrange & Act
    snake = Snake()
    
    # Assert
    assert snake is not None
    assert isinstance(snake, Snake)
    assert snake.head == (100, 100)
    assert len(snake.segments) == 1


def test_food_initialization():
    """Test that the Food class can be initialized correctly."""
    # Arrange & Act
    food = Food()
    
    # Assert
    assert food is not None
    assert isinstance(food, Food)
    assert food.is_eaten is True


def test_collision_initialization():
    """Test that the Collision class can be initialized correctly."""
    # Arrange & Act
    collision = Collision()
    
    # Assert
    assert collision is not None
    assert isinstance(collision, Collision)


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
    """Test food generation does not overlap with snake."""
    # Arrange
    snake = Snake()
    food = Food()
    
    # Act
    food.generate_food(snake.segments)
    food_position = food.position
    
    # Assert
    assert food_position not in snake.segments
    assert food.is_eaten is False


def test_collision_detection_no_collision():
    """Test collision detection returns NONE when no collision occurs."""
    # Arrange
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Act
    result = collision.check_collision(snake, food)
    
    # Assert
    assert result == "NONE"


def test_collision_with_wall():
    """Test collision detection identifies wall collisions."""
    # Arrange
    snake = Snake()
    # Move snake outside bounds
    snake.change_direction("LEFT")
    for _ in range(20):  # Move left enough to hit wall
        snake.move()
    
    food = Food()
    collision = Collision()
    
    # Act
    result = collision.check_collision(snake, food)
    
    # Assert
    assert result == "WALL"


def test_game_reset():
    """Test that the game can be reset properly."""
    # Arrange
    game = Game()
    # Simulate some game state changes
    game._score = 10
    game._game_over = True
    
    # Act
    game.reset_game()
    
    # Assert
    assert game._score == 0
    assert game._game_over is False
    assert len(game._snake.segments) == 1
    assert game._food.is_eaten is True


def test_import_structure():
    """Test that all required modules can be imported correctly."""
    # Act & Assert
    from python_snake_game import Game, Snake, Food, Collision
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
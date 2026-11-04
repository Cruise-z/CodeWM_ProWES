"""
Protocol test for the Python Snake Game.

This test ensures basic runtime wiring and validates one small core rule
as required by the project specification.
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
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_score')
    assert hasattr(game, '_game_over')


def test_snake_initialization():
    """Test that the Snake class can be initialized correctly."""
    # Arrange & Act
    snake = Snake()
    
    # Assert
    assert snake is not None
    assert len(snake.segments) == 1
    assert snake.head == (100, 100)
    assert snake._direction == "RIGHT"


def test_food_initialization():
    """Test that the Food class can be initialized correctly."""
    # Arrange & Act
    food = Food()
    
    # Assert
    assert food is not None
    assert hasattr(food, '_position')
    assert hasattr(food, '_is_eaten')
    assert food.is_eaten is True


def test_collision_initialization():
    """Test that the Collision class can be initialized correctly."""
    # Arrange & Act
    collision = Collision()
    
    # Assert
    assert collision is not None
    assert hasattr(collision, '_grid_width')
    assert hasattr(collision, '_grid_height')


def test_snake_movement():
    """Test that the snake can move in different directions."""
    # Arrange
    snake = Snake((100, 100))
    
    # Act
    snake.change_direction("UP")
    snake.move()
    
    # Assert
    expected_head = (100, 90)
    assert snake.head == expected_head


def test_food_generation():
    """Test that food can be generated at valid positions."""
    # Arrange
    snake = Snake()
    food = Food(50, 50)
    
    # Act
    food.generate_food(snake.segments)
    
    # Assert
    assert not food.is_eaten
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    assert 0 <= food.position[0] < 50
    assert 0 <= food.position[1] < 50


def test_collision_detection():
    """Test that collision detection works for boundary conditions."""
    # Arrange
    snake = Snake((0, 0))
    collision = Collision(10, 10)
    
    # Act
    boundary_collision = collision.check_boundary_collision(snake)
    
    # Assert
    assert boundary_collision is True


def test_game_integration():
    """Test basic integration between core game components."""
    # Arrange
    game = Game(10, 10, 10)
    
    # Act
    # Try to run one iteration of the game loop without full UI
    # Just test the state changes and method calls
    
    # Check initial state
    initial_score = game._score
    initial_game_over = game._game_over
    
    # Simulate one game tick (partial)
    # Note: This test doesn't fully execute the game loop due to UI dependencies
    # But we verify the objects exist and basic methods work
    
    # Assert
    assert initial_score == 0
    assert initial_game_over is False
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
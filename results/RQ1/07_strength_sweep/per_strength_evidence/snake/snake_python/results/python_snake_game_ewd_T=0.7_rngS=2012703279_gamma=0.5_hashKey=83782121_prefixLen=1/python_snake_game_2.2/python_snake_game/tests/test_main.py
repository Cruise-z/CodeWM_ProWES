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


def test_game_imports():
    """Test that all required modules can be imported successfully."""
    # These imports are already tested by the pytest framework,
    # but we verify they work as expected
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None


def test_snake_initialization():
    """Test that Snake can be initialized with default values."""
    snake = Snake()
    assert snake is not None
    assert len(snake.get_segments()) == 1
    assert snake.get_head() == (100, 100)


def test_food_initialization():
    """Test that Food can be initialized with default values."""
    food = Food()
    assert food is not None
    # Food position should be set initially
    assert food.get_position() is not None


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create test objects
    snake = Snake((100, 100))
    food = Food()
    
    # Set food to same position as snake head (simulate collision)
    food._position = (100, 100)
    
    # Check food collision
    assert Collision.check_food_collision(snake, food) is True
    
    # Change food position to different location
    food._position = (200, 200)
    assert Collision.check_food_collision(snake, food) is False


def test_game_lifecycle():
    """Test basic game lifecycle components."""
    # Test that we can create a game instance
    game = Game()
    assert game is not None
    
    # Test that game components are properly initialized
    assert game._snake is not None
    assert game._food is not None
    assert game._score == 0
    assert game._game_over is False
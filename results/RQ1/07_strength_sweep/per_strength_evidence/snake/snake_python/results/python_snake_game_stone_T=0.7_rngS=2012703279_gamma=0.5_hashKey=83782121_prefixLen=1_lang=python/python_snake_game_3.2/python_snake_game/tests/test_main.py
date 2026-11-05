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
    game = Game()
    
    # Verify game components are properly initialized
    assert isinstance(game, Game)
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_score')
    assert hasattr(game, '_game_over')


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake()
    
    # Verify initial state
    assert snake.head == (100, 100)
    assert len(snake.segments) == 1
    
    # Test moving right
    snake.change_direction("RIGHT")
    snake.move()
    
    # Verify movement
    assert snake.head == (110, 100)
    assert len(snake.segments) == 1
    
    # Test growing
    snake.grow()
    snake.move()
    
    # Verify growth
    assert len(snake.segments) == 2
    assert snake.head == (120, 100)


def test_food_generation():
    """Test food generation logic."""
    food = Food()
    
    # Verify initial state
    assert food.is_eaten is True
    assert food.position == (0, 0)
    
    # Generate food for a simple snake
    snake_segments = [(100, 100)]
    food.generate_food(snake_segments)
    
    # Verify food was generated
    assert food.is_eaten is False
    assert food.position != (0, 0)


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Test self collision
    snake = Snake()
    snake.change_direction("RIGHT")
    snake.move()
    snake.change_direction("DOWN")
    snake.move()
    snake.change_direction("LEFT")
    snake.move()
    
    # Check for self collision (should be false initially)
    collision = Collision()
    assert collision.check_self_collision(snake) is False
    
    # Test food collision
    food = Food()
    snake = Snake()
    snake.change_direction("RIGHT")
    snake.move()
    
    # Position food at snake head
    food._position = snake.head
    food._is_eaten = False
    
    # Check for food collision
    assert collision.check_food_collision(snake, food) is True


def test_game_run_with_minimal_logic():
    """Test that the game can be instantiated and basic methods called."""
    # This test validates that all imported modules work together
    # and basic game components can be accessed
    
    # Import and test the main classes
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify we can create instances
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    
    # Verify basic method calls work
    assert hasattr(game, 'run_game')
    assert hasattr(snake, 'move')
    assert hasattr(food, 'generate_food')
    assert hasattr(collision, 'check_self_collision')
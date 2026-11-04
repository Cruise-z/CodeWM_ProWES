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
    assert game is not None
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')


def test_snake_initialization():
    """Test that the Snake class can be initialized correctly."""
    snake = Snake()
    assert snake is not None
    assert len(snake.segments) == 1
    assert snake.head == (100, 100)
    assert snake._direction == "RIGHT"


def test_food_initialization():
    """Test that the Food class can be initialized correctly."""
    food = Food()
    assert food is not None
    assert hasattr(food, '_board_width')
    assert hasattr(food, '_board_height')
    assert hasattr(food, '_position')
    assert hasattr(food, '_is_eaten')


def test_collision_initialization():
    """Test that the Collision class can be initialized correctly."""
    collision = Collision()
    assert collision is not None
    assert hasattr(collision, '_board_width')
    assert hasattr(collision, '_board_height')


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake()
    initial_segments = snake.segments
    initial_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Check that head moved correctly
    assert len(snake.segments) == 1
    assert snake.head != initial_head
    
    # Check that direction is maintained
    assert snake._direction == "RIGHT"


def test_snake_growth():
    """Test snake growth functionality."""
    snake = Snake()
    initial_length = len(snake.segments)
    
    # Grow the snake
    snake.grow()
    
    # Move to see growth effect
    snake.move()
    
    # Length should increase by 1 due to pending growth
    assert len(snake.segments) == initial_length + 1


def test_food_generation():
    """Test food generation functionality."""
    snake = Snake()
    food = Food()
    
    # Generate food
    food.generate_food(snake.segments)
    
    # Check that food was generated
    assert not food.is_eaten
    assert food.position != (0, 0)


def test_collision_detection():
    """Test basic collision detection functionality."""
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Check wall collision (should be false initially)
    assert not collision.check_wall_collision(snake)
    
    # Check self collision (should be false initially)
    assert not collision.check_self_collision(snake)
    
    # Check food collision (should be false initially)
    assert not collision.check_food_collision(snake, food)


def test_game_run_method_signature():
    """Test that run_game method exists and has correct signature."""
    game = Game()
    assert hasattr(game, 'run_game')
    # Note: We don't actually run the game in this test as it involves pygame
    # and would require a graphical environment


def test_imports_work_correctly():
    """Test that all required imports work correctly."""
    # These imports should not raise ImportError
    from python_snake_game import Game, Snake, Food, Collision
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
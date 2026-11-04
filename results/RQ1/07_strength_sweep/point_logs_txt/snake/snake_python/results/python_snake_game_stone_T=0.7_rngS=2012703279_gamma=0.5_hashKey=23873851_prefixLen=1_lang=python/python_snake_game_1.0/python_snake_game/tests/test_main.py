"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and one small core rule
are working correctly according to the project design.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game object can be initialized properly."""
    game = Game()
    assert game is not None
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_game_over')


def test_snake_initialization():
    """Test that the Snake object can be initialized properly."""
    snake = Snake()
    assert snake is not None
    assert len(snake.segments) > 0
    assert hasattr(snake, '_segments')
    assert hasattr(snake, '_direction')


def test_food_initialization():
    """Test that the Food object can be initialized properly."""
    food = Food()
    assert food is not None
    assert hasattr(food, '_position')
    assert hasattr(food, '_grid_width')
    assert hasattr(food, '_grid_height')


def test_collision_initialization():
    """Test that the Collision class can be used properly."""
    # Just verify the class exists and can be instantiated
    collision = Collision()
    assert collision is not None


def test_game_run():
    """Test the basic game run functionality."""
    game = Game()
    result = game.run_game()
    assert result in ["success", "game_over"]


def test_snake_movement():
    """Test that the snake can move properly."""
    snake = Snake()
    initial_segments = snake.segments[:]
    result = snake.move()
    assert result == "success"
    assert snake.segments != initial_segments


def test_snake_growth():
    """Test that the snake can grow properly."""
    snake = Snake()
    initial_length = len(snake.segments)
    result = snake.grow()
    assert result == "success"
    assert len(snake.segments) == initial_length + 1


def test_food_generation():
    """Test that food can be generated properly."""
    food = Food()
    initial_position = food.position
    result = food.generate_food()
    assert result == "success"
    assert food.position != initial_position


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create a simple scenario for testing
    snake = Snake([(5, 5)])  # Snake at position (5,5)
    food = Food()
    food._position = (5, 5)  # Place food at same position
    
    # This should detect a collision
    collision_result = Collision.check_collision(snake, food)
    assert collision_result is True


def test_game_state():
    """Test getting the game state."""
    game = Game()
    state = game.get_game_state()
    assert isinstance(state, dict)
    assert "snake_segments" in state
    assert "food_position" in state
    assert "game_over" in state


def test_snake_direction_change():
    """Test changing the snake's direction."""
    snake = Snake()
    initial_direction = snake._direction
    result = snake.change_direction((-1, 0))  # Change to left
    assert result == "success"
    # Direction should have changed
    assert snake._direction != initial_direction


def test_game_over_check():
    """Test checking if game is over."""
    game = Game()
    result = game._check_game_over()
    assert isinstance(result, bool)
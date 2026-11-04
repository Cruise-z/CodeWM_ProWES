"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    game = Game()
    assert game is not None
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')


def test_snake_initialization():
    """Test that the Snake object initializes correctly."""
    snake = Snake()
    assert snake is not None
    assert len(snake.segments) == 1
    assert snake.head == (10, 10)
    assert snake._direction == (1, 0)


def test_food_initialization():
    """Test that the Food object initializes correctly."""
    food = Food()
    assert food is not None
    assert hasattr(food, '_position')
    assert hasattr(food, '_grid_width')
    assert hasattr(food, '_grid_height')


def test_collision_initialization():
    """Test that the Collision object initializes correctly."""
    collision = Collision()
    assert collision is not None
    assert hasattr(collision, '_grid_width')
    assert hasattr(collision, '_grid_height')


def test_game_run_method():
    """Test the basic run_game method functionality."""
    game = Game()
    result = game.run_game()
    assert result in ["success", "game_over", "error"]


def test_score_getter():
    """Test the get_score method."""
    game = Game()
    score = game.get_score()
    assert isinstance(score, int)
    assert score >= 0


def test_game_over_status():
    """Test the get_game_over_status method."""
    game = Game()
    status = game.get_game_over_status()
    assert isinstance(status, bool)


def test_move_snake():
    """Test the move_snake method."""
    game = Game()
    initial_segments = game.get_snake_segments()
    game.move_snake((0, 1))  # Move down
    new_segments = game.get_snake_segments()
    assert len(new_segments) == len(initial_segments)


def test_get_food_position():
    """Test the get_food_position method."""
    game = Game()
    position = game.get_food_position()
    assert isinstance(position, tuple)
    assert len(position) == 2
    assert all(isinstance(coord, int) for coord in position)


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create a simple test case
    snake = Snake((5, 5))
    food = Food()
    collision = Collision()
    
    # Check boundary collision with a snake at edge
    snake._segments = [(0, 5)]  # Head at boundary
    boundary_collision = collision.check_boundary_collision(snake)
    assert boundary_collision is True
    
    # Check self collision with snake that collides with itself
    snake._segments = [(5, 5), (6, 5), (5, 5)]  # Head collides with body
    self_collision = collision.check_self_collision(snake)
    assert self_collision is True
    
    # Check food collision with snake at food position
    food._position = (5, 5)
    food_collision = collision.check_food_collision(snake, food)
    assert food_collision is True
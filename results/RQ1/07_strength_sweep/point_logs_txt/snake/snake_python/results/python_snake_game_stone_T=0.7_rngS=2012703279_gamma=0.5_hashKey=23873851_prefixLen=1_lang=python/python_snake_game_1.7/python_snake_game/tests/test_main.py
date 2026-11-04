"""
Test suite for the Python Snake Game.

This module contains tests for the core game components and their integration.
It focuses on basic runtime wiring and one small core rule.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    game = Game()
    assert game is not None
    assert game.score == 0
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)


def test_snake_initialization():
    """Test that the Snake object initializes with correct default segments."""
    snake = Snake()
    expected_segments = [(5, 10), (4, 10), (3, 10)]
    assert snake.segments == expected_segments
    assert snake.head == (5, 10)


def test_snake_move():
    """Test that the Snake moves correctly."""
    snake = Snake([(5, 10), (4, 10), (3, 10)])
    result = snake.move()
    assert result == "success"
    expected_segments = [(6, 10), (5, 10), (4, 10)]
    assert snake.segments == expected_segments


def test_snake_grow():
    """Test that the Snake grows correctly."""
    snake = Snake([(5, 10), (4, 10), (3, 10)])
    result = snake.grow()
    assert result == "success"
    expected_segments = [(5, 10), (4, 10), (3, 10), (3, 10)]
    assert snake.segments == expected_segments


def test_food_initialization():
    """Test that the Food object initializes with a valid position."""
    food = Food()
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    assert 0 <= food.position[0] < 20
    assert 0 <= food.position[1] < 15


def test_food_generation():
    """Test that the Food generates a new position."""
    food = Food()
    old_position = food.position
    result = food.generate_food()
    assert result == "success"
    assert food.position != old_position


def test_collision_detection_with_food():
    """Test that collision is detected when snake head meets food."""
    snake = Snake([(5, 10)])
    food = Food()
    # Place food at snake head position
    food._position = (5, 10)
    
    collision = Collision.check_collision(snake, food)
    assert collision is True


def test_collision_detection_with_self():
    """Test that collision is detected when snake hits itself."""
    snake = Snake([(5, 10), (4, 10), (5, 10)])  # Head collides with body
    food = Food()
    
    collision = Collision.check_collision(snake, food)
    assert collision is True


def test_collision_detection_with_boundary():
    """Test that collision is detected when snake hits boundary."""
    snake = Snake([(-1, 10)])  # Head out of left boundary
    food = Food()
    
    collision = Collision.check_collision(snake, food)
    assert collision is True


def test_game_run():
    """Test that the game runs without errors."""
    game = Game()
    result = game.run_game()
    assert result == "success"
    assert game.score == 0


def test_game_run_with_eating():
    """Test that the game correctly handles eating food."""
    game = Game()
    # Manually set up a scenario where snake eats food
    game.snake._segments = [(5, 10)]
    game.food._position = (5, 10)
    
    result = game.run_game()
    assert result == "success"
    assert game.score == 1
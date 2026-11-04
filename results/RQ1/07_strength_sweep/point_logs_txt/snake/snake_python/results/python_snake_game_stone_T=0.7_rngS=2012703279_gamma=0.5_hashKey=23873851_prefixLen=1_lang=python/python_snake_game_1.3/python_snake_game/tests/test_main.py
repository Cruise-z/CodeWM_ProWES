"""
Test suite for the Python Snake Game.

This module contains tests for the core game components and their interactions.
It focuses on protocol compliance and core game logic without UI dependencies.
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
    assert isinstance(game, Game)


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
    assert food.position is not None
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_food_generation():
    """Test that the Food generates a new position."""
    food = Food(10, 10)
    old_position = food.position
    result = food.generate_food()
    assert result == "success"
    assert food.position != old_position
    # Verify the new position is within bounds
    x, y = food.position
    assert 0 <= x < 10
    assert 0 <= y < 10


def test_collision_detection_with_food():
    """Test that collision detection works when snake eats food."""
    snake = Snake([(5, 10)])
    food = Food()
    # Place food where snake head is
    food._position = (5, 10)
    
    collision_result = Collision.check_collision(snake, food)
    assert collision_result is True


def test_collision_detection_with_boundary():
    """Test that collision detection works when snake hits boundary."""
    snake = Snake([(0, 10)])  # Head at left boundary
    food = Food()
    
    collision_result = Collision.check_collision(snake, food)
    assert collision_result is True


def test_collision_detection_with_self():
    """Test that collision detection works when snake collides with itself."""
    snake = Snake([(5, 10), (4, 10), (5, 10)])  # Head collides with body
    food = Food()
    
    collision_result = Collision.check_collision(snake, food)
    assert collision_result is True


def test_game_run():
    """Test that the game can run successfully."""
    game = Game()
    result = game.run_game()
    assert result == "success"


def test_game_state():
    """Test that the game state returns correct information."""
    game = Game()
    state = game.get_game_state()
    assert "snake_segments" in state
    assert "food_position" in state
    assert "game_over" in state
    assert isinstance(state["snake_segments"], list)
    assert isinstance(state["food_position"], tuple)
    assert isinstance(state["game_over"], bool)


def test_snake_direction_change():
    """Test that snake can change direction."""
    snake = Snake()
    result = snake.change_direction((-1, 0))  # Change to left
    assert result == "success"
    # Verify direction changed
    assert snake._direction == (-1, 0)


def test_game_over_condition():
    """Test that game over condition is properly checked."""
    game = Game()
    assert game._check_game_over() is False
    game._game_over = True
    assert game._check_game_over() is True


def test_snake_no_movement_when_empty():
    """Test that snake doesn't move when no segments exist."""
    snake = Snake([])
    result = snake.move()
    assert result == "error"


def test_snake_no_growth_when_empty():
    """Test that snake doesn't grow when no segments exist."""
    snake = Snake([])
    result = snake.grow()
    assert result == "error"
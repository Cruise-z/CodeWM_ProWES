"""
Automated tests for the Python Snake Game.

This file contains protocol-compliant tests that verify the basic
runtime wiring and one small core rule of the snake game.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert game._grid_width == 20
    assert game._grid_height == 15
    assert game._cell_size == 30
    assert game._screen_width == 600
    assert game._screen_height == 450
    assert game._score == 0
    assert game._game_over is False
    assert game._running is False


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    initial_pos = (5, 5)
    initial_dir = (1, 0)
    snake = Snake(initial_pos, initial_dir)
    
    assert snake.head == initial_pos
    assert snake.body == [initial_pos]
    assert snake._direction == initial_dir
    assert snake._growing is False


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    grid_width = 10
    grid_height = 10
    food = Food(grid_width, grid_height)
    
    assert food._grid_width == grid_width
    assert food._grid_height == grid_height
    assert food._generated is False


def test_collision_initialization():
    """Test that the Collision class initializes correctly."""
    grid_width = 10
    grid_height = 10
    collision = Collision(grid_width, grid_height)
    
    assert collision._grid_width == grid_width
    assert collision._grid_height == grid_height


def test_snake_move():
    """Test that the Snake moves correctly."""
    initial_pos = (5, 5)
    snake = Snake(initial_pos)
    
    # Move the snake
    snake.move()
    
    # Head should have moved one step right (default direction)
    assert snake.head == (6, 5)
    assert len(snake.body) == 1


def test_snake_grow():
    """Test that the Snake grows correctly."""
    initial_pos = (5, 5)
    snake = Snake(initial_pos)
    
    # Grow the snake
    snake.grow()
    
    # Snake should be growing
    assert snake._growing is True
    
    # Move the snake (should not remove tail because growing)
    snake.move()
    
    # Body should now have two segments
    assert len(snake.body) == 2
    assert snake.head == (6, 5)


def test_snake_change_direction():
    """Test that the Snake changes direction correctly."""
    initial_pos = (5, 5)
    snake = Snake(initial_pos, (1, 0))  # Facing right
    
    # Change direction to up
    snake.change_direction((0, -1))
    
    # Direction should be updated
    assert snake._direction == (0, -1)
    
    # Move the snake
    snake.move()
    
    # Head should be above previous position
    assert snake.head == (5, 4)


def test_snake_invalid_direction_change():
    """Test that the Snake cannot reverse into itself."""
    initial_pos = (5, 5)
    snake = Snake(initial_pos, (1, 0))  # Facing right
    
    # Try to reverse direction (should not work)
    snake.change_direction((-1, 0))
    
    # Direction should remain unchanged
    assert snake._direction == (1, 0)


def test_food_generation():
    """Test that Food generates at valid positions."""
    grid_width = 10
    grid_height = 10
    food = Food(grid_width, grid_height)
    
    # Create a mock snake body
    snake_body = [(0, 0), (1, 0), (2, 0)]
    
    # Generate food
    food.generate_food(snake_body)
    
    # Food should be generated
    assert food.generated is True
    
    # Food position should not overlap with snake body
    assert food.position not in snake_body
    
    # Food position should be within grid bounds
    x, y = food.position
    assert 0 <= x < grid_width
    assert 0 <= y < grid_height


def test_collision_detection_wall():
    """Test collision detection with walls."""
    grid_width = 10
    grid_height = 10
    collision = Collision(grid_width, grid_height)
    
    # Test collision with left wall
    result = collision.check_collision((-1, 5), (0, 0), [])
    assert result["head_wall_collision"] is True
    
    # Test collision with right wall
    result = collision.check_collision((10, 5), (0, 0), [])
    assert result["head_wall_collision"] is True
    
    # Test collision with top wall
    result = collision.check_collision((5, -1), (0, 0), [])
    assert result["head_wall_collision"] is True
    
    # Test collision with bottom wall
    result = collision.check_collision((5, 10), (0, 0), [])
    assert result["head_wall_collision"] is True


def test_collision_detection_self():
    """Test collision detection with self."""
    grid_width = 10
    grid_height = 10
    collision = Collision(grid_width, grid_height)
    
    # Create a snake body with head overlapping with body
    snake_body = [(5, 5), (4, 5), (3, 5)]
    
    # Test collision with self
    result = collision.check_collision((5, 5), (0, 0), snake_body)
    assert result["head_self_collision"] is True


def test_collision_detection_food():
    """Test collision detection with food."""
    grid_width = 10
    grid_height = 10
    collision = Collision(grid_width, grid_height)
    
    # Test collision with food
    result = collision.check_collision((5, 5), (5, 5), [])
    assert result["food_collision"] is True


def test_game_run_without_pygame():
    """Test that Game can be instantiated without pygame being initialized."""
    # This should not raise an exception
    game = Game()
    
    # Verify that the internal state is set up correctly
    assert game._grid_width == 20
    assert game._grid_height == 15
    assert game._score == 0
    assert game._game_over is False
    assert game._running is False
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
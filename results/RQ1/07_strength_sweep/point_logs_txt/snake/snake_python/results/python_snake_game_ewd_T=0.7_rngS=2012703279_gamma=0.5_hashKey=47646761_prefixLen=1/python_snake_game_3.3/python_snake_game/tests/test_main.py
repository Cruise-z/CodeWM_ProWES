"""
Automated test file for the Python Snake Game.

This module contains tests for the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game(10, 10)
    
    assert game._grid_width == 10
    assert game._grid_height == 10
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._game_over is False
    assert game._score == 0


def test_snake_movement():
    """Test that the snake moves correctly."""
    snake = Snake((5, 5))
    
    # Store initial position
    initial_position = snake.get_position()
    
    # Move the snake
    snake.move()
    
    # Check that the snake moved one step to the right (default direction)
    expected_position = (6, 5)
    assert snake.get_position() == expected_position
    
    # Move again
    snake.move()
    expected_position = (7, 5)
    assert snake.get_position() == expected_position


def test_snake_growth():
    """Test that the snake grows when instructed."""
    snake = Snake((5, 5))
    
    # Get initial segments count
    initial_segments = len(snake.get_segments())
    
    # Grow the snake
    snake.grow()
    
    # Check that the snake now has one more segment
    assert len(snake.get_segments()) == initial_segments + 1
    
    # The new segment should be at the tail position (same as previous tail)
    tail_segment = snake.get_segments()[-1]
    previous_tail = snake.get_segments()[-2]
    assert tail_segment == previous_tail


def test_food_generation():
    """Test that food is generated correctly."""
    food = Food(10, 10)
    
    # Get initial food position
    initial_position = food.get_position()
    
    # Generate new food
    food._generate_food()
    
    # Position should have changed
    assert food.get_position() != initial_position
    
    # Position should be within grid bounds
    pos = food.get_position()
    assert 0 <= pos[0] < 10
    assert 0 <= pos[1] < 10


def test_collision_with_wall():
    """Test that collision detection works with walls."""
    collision = Collision(10, 10)
    snake = Snake((0, 5))  # At the left edge
    
    # Should collide with left wall
    assert collision.check_collision_with_wall(snake) is True
    
    # Move snake to center
    snake = Snake((5, 5))
    assert collision.check_collision_with_wall(snake) is False
    
    # Move snake outside top boundary
    snake = Snake((-1, 5))
    assert collision.check_collision_with_wall(snake) is True
    
    # Move snake outside bottom boundary
    snake = Snake((5, 10))
    assert collision.check_collision_with_wall(snake) is True


def test_collision_with_self():
    """Test that collision detection works with self."""
    snake = Snake((5, 5))
    snake.grow()  # Add a segment
    snake.grow()  # Add another segment
    
    # Move snake so it will collide with itself
    snake.change_direction((1, 0))  # Move right
    snake.move()
    snake.change_direction((0, 1))  # Move down
    snake.move()
    snake.change_direction((-1, 0))  # Move left
    snake.move()
    
    # It should collide with itself now
    collision = Collision(10, 10)
    assert collision.check_collision_with_self(snake) is True


def test_collision_with_food():
    """Test that collision detection works with food."""
    snake = Snake((5, 5))
    food = Food(10, 10)
    
    # Place food at snake head position
    food._position = (5, 5)
    
    collision = Collision(10, 10)
    
    # Should detect collision
    assert collision.check_collision_with_food(snake, food) is True
    
    # Place food elsewhere
    food._position = (10, 10)
    
    # Should not detect collision
    assert collision.check_collision_with_food(snake, food) is False


def test_game_over_conditions():
    """Test that game over conditions are handled properly."""
    # Test wall collision
    game = Game(10, 10)
    game._snake = Snake((0, 5))  # Position at wall
    game._collision = Collision(10, 10)
    
    game._update_game_state()
    
    assert game._game_over is True
    
    # Reset game
    game = Game(10, 10)
    
    # Test self collision
    game._snake = Snake((5, 5))
    game._snake.grow()
    game._snake.grow()
    
    # Move snake so it collides with itself
    game._snake.change_direction((1, 0))
    game._snake.move()
    game._snake.change_direction((0, 1))
    game._snake.move()
    game._snake.change_direction((-1, 0))
    game._snake.move()
    
    game._collision = Collision(10, 10)
    
    game._update_game_state()
    
    assert game._game_over is True
"""
Test suite for the Python Snake Game.

This module contains tests for the core game logic, focusing on
runtime wiring and basic collision rules.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    game = Game(10, 10)
    
    assert game._grid_width == 10
    assert game._grid_height == 10
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert game._game_over is False


def test_snake_movement():
    """Test that the snake moves correctly."""
    snake = Snake((5, 5))
    
    # Store initial position
    initial_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Check that head has moved one step right (default direction)
    expected_head = (6, 5)
    assert snake.head == expected_head
    
    # Check that body has shifted
    assert len(snake.body) == 1
    assert snake.body[0] == expected_head


def test_snake_growth():
    """Test that the snake grows when instructed."""
    snake = Snake((5, 5))
    
    # Store initial body length
    initial_length = len(snake.body)
    
    # Grow the snake
    snake.grow()
    
    # Check that body has grown
    assert len(snake.body) == initial_length + 1
    assert snake.body[-1] == snake.body[-2]  # Last segment should match second-to-last


def test_food_generation():
    """Test that food is generated at a valid position."""
    food = Food(10, 10)
    
    # Check that food has a valid position within the grid
    x, y = food.position
    assert 0 <= x < 10
    assert 0 <= y < 10


def test_collision_with_food():
    """Test collision detection with food."""
    snake = Snake((5, 5))
    food = Food(10, 10)
    
    # Position food at snake head
    food._position = (5, 5)
    
    # Check collision
    assert Collision.check_collision_with_food(snake, food) is True


def test_collision_with_boundaries():
    """Test collision detection with game boundaries."""
    # Snake at boundary
    snake = Snake((0, 5))
    assert Collision.check_collision_with_boundaries(snake, 10, 10) is True
    
    # Snake inside boundary
    snake = Snake((5, 5))
    assert Collision.check_collision_with_boundaries(snake, 10, 10) is False


def test_collision_with_self():
    """Test collision detection with self."""
    # Create a snake that will collide with itself
    snake = Snake((5, 5))
    snake.grow()  # Add a segment
    
    # Manually set body positions to create self-collision
    snake._body = [(5, 5), (6, 5), (5, 5)]  # Head collides with itself
    
    assert Collision.check_collision_with_self(snake) is True
    
    # Snake without self-collision
    snake._body = [(5, 5), (6, 5), (7, 5)]
    assert Collision.check_collision_with_self(snake) is False


def test_game_run():
    """Test basic game execution."""
    game = Game(10, 10)
    
    # Run game once
    result = game.run_game()
    
    # Should return success status
    assert result == "success"
    
    # Game should not be over initially
    assert game._game_over is False


def test_game_over_conditions():
    """Test that game properly sets game_over flag."""
    # Test boundary collision
    game = Game(10, 10)
    game._snake = Snake((0, 5))  # Snake at left boundary
    
    # Simulate updating game state
    game._update_game_state()
    
    assert game._game_over is True
    
    # Reset game
    game = Game(10, 10)
    
    # Test self collision
    game._snake = Snake((5, 5))
    game._snake.grow()
    game._snake._body = [(5, 5), (6, 5), (5, 5)]  # Self collision
    
    # Simulate updating game state
    game._update_game_state()
    
    assert game._game_over is True
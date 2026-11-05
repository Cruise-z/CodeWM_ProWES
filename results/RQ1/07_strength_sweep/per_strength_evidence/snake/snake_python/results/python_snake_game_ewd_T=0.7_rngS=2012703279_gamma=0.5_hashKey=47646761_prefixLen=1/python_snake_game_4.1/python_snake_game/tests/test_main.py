"""
Automated test suite for the Python Snake Game.

This module contains tests for the core game functionality,
focusing on runtime wiring and basic core rules.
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
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._score == 0
    assert game._game_over is False


def test_snake_movement():
    """Test that the snake moves correctly."""
    snake = Snake((5, 5))
    
    # Initial position should be at (5, 5)
    assert snake.get_position() == (5, 5)
    
    # Move right
    snake.change_direction((1, 0))
    snake.move()
    
    # Should be at (6, 5)
    assert snake.get_position() == (6, 5)
    
    # Move down
    snake.change_direction((0, 1))
    snake.move()
    
    # Should be at (6, 6)
    assert snake.get_position() == (6, 6)


def test_snake_growth():
    """Test that the snake grows when eating food."""
    snake = Snake((5, 5))
    
    # Initial segments count
    initial_segments = len(snake.get_segments())
    assert initial_segments == 1
    
    # Grow the snake
    snake.grow()
    
    # Should have one more segment
    new_segments = len(snake.get_segments())
    assert new_segments == 2


def test_food_generation():
    """Test that food is generated at valid positions."""
    food = Food(10, 10)
    
    position = food.get_position()
    
    # Position should be within grid bounds
    assert 0 <= position[0] < 10
    assert 0 <= position[1] < 10


def test_collision_detection():
    """Test collision detection between snake and food."""
    snake = Snake((5, 5))
    food = Food(10, 10)
    
    # Set food position to match snake head
    food._position = (5, 5)
    
    collision = Collision(10, 10)
    
    # Should detect collision
    assert collision.check_collision(snake, food) is True
    
    # Move food away
    food._position = (0, 0)
    
    # Should not detect collision
    assert collision.check_collision(snake, food) is False


def test_wall_collision():
    """Test wall collision detection."""
    collision = Collision(10, 10)
    snake = Snake((0, 5))  # At the left edge
    
    # Should detect collision when head goes out of bounds
    snake.change_direction((-1, 0))  # Moving left
    snake.move()
    
    assert collision.check_wall_collision(snake) is True
    
    # Reset and test upper boundary
    snake = Snake((5, 0))
    snake.change_direction((0, -1))  # Moving up
    snake.move()
    
    assert collision.check_wall_collision(snake) is True


def test_self_collision():
    """Test self-collision detection."""
    snake = Snake((5, 5))
    snake.change_direction((1, 0))
    snake.move()
    snake.change_direction((0, 1))
    snake.move()
    
    # This should create a situation where head intersects body
    snake.change_direction((-1, 0))
    snake.move()
    
    # Create self collision manually for testing
    snake._segments = [(5, 5), (4, 5), (4, 6), (5, 5)]  # Head collides with itself
    
    collision = Collision(10, 10)
    
    assert collision.check_self_collision(snake) is True


def test_game_over_conditions():
    """Test that game over conditions are properly detected."""
    snake = Snake((0, 5))  # At the left edge
    collision = Collision(10, 10)
    
    # Should trigger wall collision
    assert collision.check_game_over(snake) is True
    
    # Reset snake
    snake = Snake((5, 5))
    snake._segments = [(5, 5), (4, 5), (4, 6), (5, 5)]  # Self collision
    
    # Should trigger self collision
    assert collision.check_game_over(snake) is True


def test_score_increase():
    """Test that score increases when food is eaten."""
    game = Game()
    
    # Mock the food position to match snake head
    game._food._position = game._snake.get_position()
    
    # Mock collision to always return true
    game._collision.check_collision = MagicMock(return_value=True)
    
    # Mock regeneration to avoid actual food generation
    game._food.regenerate_food = MagicMock()
    
    # Update game state - this should increase score
    game._update_game_state()
    
    assert game._score == 10


def test_game_loop_integration():
    """Test basic integration of game components in the main loop."""
    game = Game()
    
    # Verify that all components are properly instantiated
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Verify initial state
    assert game._score == 0
    assert game._game_over is False
    
    # Verify snake starts at correct position
    assert game._snake.get_position() == (10, 10)
    
    # Verify food is generated
    food_pos = game._food.get_position()
    assert 0 <= food_pos[0] < game._grid_width
    assert 0 <= food_pos[1] < game._grid_height


def test_snake_direction_prevention():
    """Test that snake cannot reverse direction by 180 degrees."""
    snake = Snake((5, 5))
    
    # Initial direction is right (1, 0)
    original_direction = snake._direction
    
    # Try to reverse direction - should NOT change
    snake.change_direction((-1, 0))
    assert snake._direction == original_direction
    
    # Change to up direction - should work
    snake.change_direction((0, -1))
    assert snake._direction == (0, -1)
    
    # Try to reverse again - should NOT change
    snake.change_direction((0, 1))
    assert snake._direction == (0, -1)
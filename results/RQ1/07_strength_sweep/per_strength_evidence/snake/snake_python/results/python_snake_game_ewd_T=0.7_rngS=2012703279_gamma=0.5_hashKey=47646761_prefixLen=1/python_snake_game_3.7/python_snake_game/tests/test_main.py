"""
Automated tests for the Python Snake Game.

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
    snake = Snake((10, 10))
    
    # Initial position should be (10, 10)
    assert snake.get_position() == (10, 10)
    
    # Move the snake
    snake.move()
    
    # After one move, it should be at (11, 10) since default direction is right
    assert snake.get_position() == (11, 10)


def test_snake_growing():
    """Test that the snake grows when eating food."""
    snake = Snake((10, 10))
    
    # Initial segments count
    initial_segments = len(snake.get_segments())
    assert initial_segments == 1
    
    # Grow the snake
    snake.grow()
    
    # Segments should increase by one
    new_segments = len(snake.get_segments())
    assert new_segments == 2


def test_food_generation():
    """Test that food is generated at valid positions."""
    food = Food(20, 15)
    
    position = food.get_position()
    
    # Position should be within grid bounds
    assert 0 <= position[0] < 20
    assert 0 <= position[1] < 15


def test_collision_detection():
    """Test collision detection between snake and food."""
    snake = Snake((5, 5))
    food = Food(20, 15)
    food._position = (5, 5)  # Place food at same position as snake head
    
    collision = Collision(20, 15)
    
    # Should detect collision
    assert collision.check_collision(snake, food) is True


def test_wall_collision():
    """Test collision detection with game boundaries."""
    snake = Snake((0, 5))  # At left edge
    collision = Collision(20, 15)
    
    # Should detect collision when snake head goes out of bounds
    assert collision.check_wall_collision(snake) is False
    
    # Move snake to invalid position
    snake._segments = [(20, 5)]  # Past right edge
    assert collision.check_wall_collision(snake) is True


def test_self_collision():
    """Test collision detection with snake's own body."""
    snake = Snake((5, 5))
    snake._segments = [(5, 5), (4, 5), (3, 5), (2, 5)]  # Create some body segments
    
    # Change direction to make head collide with body
    snake.change_direction((-1, 0))  # Move left
    snake.move()  # This should cause self collision
    
    collision = Collision(20, 15)
    assert collision.check_self_collision(snake) is True


def test_game_over_conditions():
    """Test that game over conditions are properly detected."""
    # Test wall collision
    snake = Snake((0, 5))
    snake._segments = [(0, 5)]  # At boundary
    collision = Collision(20, 15)
    
    assert collision.check_game_over(snake) is True
    
    # Test self collision
    snake2 = Snake((5, 5))
    snake2._segments = [(5, 5), (4, 5), (3, 5), (2, 5)]
    snake2.change_direction((-1, 0))
    snake2.move()
    
    assert collision.check_game_over(snake2) is True


def test_runtime_wiring():
    """Test that all components work together in the game."""
    # This test simulates basic runtime behavior without full pygame setup
    game = Game()
    
    # Verify that all components are properly instantiated
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Verify initial state
    assert game._score == 0
    assert game._game_over is False
    
    # Verify snake starts at correct position
    initial_head = game._snake.get_position()
    assert initial_head == (10, 10)
    
    # Verify food is generated
    food_pos = game._food.get_position()
    assert 0 <= food_pos[0] < game._grid_width
    assert 0 <= food_pos[1] < game._grid_height


def test_headless_game_functionality():
    """Test core game logic without GUI dependencies."""
    game = Game()
    
    # Simulate a few moves
    game._snake.change_direction((1, 0))  # Move right
    game._update_game_state()
    
    # Verify snake moved
    head_pos = game._snake.get_position()
    assert head_pos == (11, 10)
    
    # Verify score hasn't changed yet
    assert game._score == 0
    
    # Verify game isn't over
    assert game._game_over is False
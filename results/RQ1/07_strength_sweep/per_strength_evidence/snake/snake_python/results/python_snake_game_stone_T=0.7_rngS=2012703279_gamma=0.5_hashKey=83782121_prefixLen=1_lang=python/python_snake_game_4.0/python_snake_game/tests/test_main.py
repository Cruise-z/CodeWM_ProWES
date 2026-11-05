"""
Test suite for the Python Snake Game.

This file contains tests for the core game functionality,
ensuring proper runtime wiring and basic rule implementation.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game(window_width=800, window_height=600, grid_size=10)
    
    assert game is not None
    assert game._window_width == 800
    assert game._window_height == 600
    assert game._grid_size == 10
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._score == 0
    assert game._game_over is False


def test_snake_movement():
    """Test that the snake moves correctly in different directions."""
    snake = Snake(initial_position=(100, 100))
    
    # Test initial state
    assert snake.head == (100, 100)
    assert len(snake.segments) == 1
    
    # Move right
    snake.change_direction("RIGHT")
    snake.move()
    assert snake.head == (110, 100)
    
    # Move down
    snake.change_direction("DOWN")
    snake.move()
    assert snake.head == (110, 110)
    
    # Move left
    snake.change_direction("LEFT")
    snake.move()
    assert snake.head == (100, 110)
    
    # Move up
    snake.change_direction("UP")
    snake.move()
    assert snake.head == (100, 100)


def test_snake_growth():
    """Test that the snake grows when instructed."""
    snake = Snake(initial_position=(100, 100))
    
    # Initial state
    assert len(snake.segments) == 1
    
    # Grow the snake
    snake.grow()
    snake.move()  # This should add a segment without removing the tail
    
    assert len(snake.segments) == 2
    assert snake.head == (110, 100)  # New head position


def test_food_generation():
    """Test that food is generated at valid positions."""
    snake = Snake(initial_position=(100, 100))
    food = Food(grid_size=10, window_width=800, window_height=600)
    
    # Generate food
    food.generate_food(snake.segments)
    
    assert food.is_eaten is False
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    assert food.position[0] % 10 == 0  # Multiple of grid size
    assert food.position[1] % 10 == 0  # Multiple of grid size


def test_food_collision_detection():
    """Test that food collision is detected properly."""
    snake = Snake(initial_position=(100, 100))
    food = Food(grid_size=10, window_width=800, window_height=600)
    
    # Place food at snake head position
    food._position = (100, 100)
    food._is_eaten = False
    
    # Check collision
    collision_result = Collision.check_food_collision(snake, food)
    assert collision_result is True


def test_self_collision_detection():
    """Test that self collision is detected properly."""
    snake = Snake(initial_position=(100, 100))
    
    # Move snake to create a self collision
    snake.change_direction("RIGHT")
    snake.move()
    snake.change_direction("DOWN")
    snake.move()
    snake.change_direction("LEFT")
    snake.move()  # This should cause self collision
    
    # Check collision
    collision_result = Collision.check_self_collision(snake)
    assert collision_result is True


def test_boundary_collision_detection():
    """Test that boundary collision is detected properly."""
    snake = Snake(initial_position=(0, 0))
    
    # Move snake outside boundaries
    snake.change_direction("LEFT")
    snake.move()
    
    # Check collision
    collision_result = Collision.check_boundary_collision(
        snake, 
        window_width=800, 
        window_height=600, 
        grid_size=10
    )
    assert collision_result is True


def test_game_over_condition():
    """Test that game over is triggered under correct conditions."""
    # Test with self collision
    snake = Snake(initial_position=(100, 100))
    snake.change_direction("RIGHT")
    snake.move()
    snake.change_direction("DOWN")
    snake.move()
    snake.change_direction("LEFT")
    snake.move()  # Creates self collision
    
    # Test with boundary collision
    snake2 = Snake(initial_position=(0, 0))
    snake2.change_direction("LEFT")
    snake2.move()
    
    # Check collision results
    collision = Collision()
    assert collision.check_self_collision(snake) is True
    assert collision.check_boundary_collision(
        snake2, 
        window_width=800, 
        window_height=600, 
        grid_size=10
    ) is True


def test_game_reset():
    """Test that the game resets correctly."""
    game = Game(window_width=800, window_height=600, grid_size=10)
    
    # Modify game state
    game._score = 50
    game._game_over = True
    game._snake.grow()
    
    # Reset game
    game.reset_game()
    
    # Check reset conditions
    assert game._score == 0
    assert game._game_over is False
    assert len(game._snake.segments) == 1
    assert game._snake.head == (100, 100)
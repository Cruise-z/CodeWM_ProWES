"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the core modules can
be imported and used correctly without requiring a graphical environment.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized with default parameters."""
    game = Game()
    
    # Check that game components were created
    assert game is not None
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Check default values
    assert game._screen_width == 800
    assert game._screen_height == 600
    assert game._grid_width == 40
    assert game._grid_height == 30
    assert game._segment_size == 20


def test_snake_movement():
    """Test basic snake movement functionality."""
    initial_position = (200, 200)
    snake = Snake(initial_position)
    
    # Test initial state
    assert snake.head == initial_position
    assert len(snake.body) == 1
    
    # Test movement
    snake.move()
    expected_head = (220, 200)  # Moving right by segment size
    assert snake.head == expected_head
    
    # Test growth
    snake.grow()
    assert len(snake.body) == 2
    assert snake.body[-1] == expected_head  # New segment at tail position


def test_food_generation():
    """Test food generation logic."""
    grid_width = 10
    grid_height = 10
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    
    # Test initial position
    assert food.position is not None
    
    # Test generation with snake body
    snake_body = [(20, 20), (40, 20)]
    food.generate_food(snake_body)
    
    # Food position should not overlap with snake body
    assert food.position not in snake_body


def test_collision_detection():
    """Test collision detection logic."""
    grid_width = 10
    grid_height = 10
    segment_size = 20
    collision = Collision(grid_width, grid_height, segment_size)
    
    # Test food collision
    snake_head = (40, 40)
    food_position = (40, 40)
    assert collision.check_food_collision(snake_head, food_position) == True
    
    # Test wall collision - inside bounds
    assert collision.check_wall_collision((40, 40)) == False
    
    # Test wall collision - outside bounds
    assert collision.check_wall_collision((-10, 40)) == True
    assert collision.check_wall_collision((200, 40)) == True
    assert collision.check_wall_collision((40, -10)) == True
    assert collision.check_wall_collision((40, 200)) == True
    
    # Test self collision
    snake_body = [(40, 40), (20, 40), (20, 60)]
    assert collision.check_self_collision((40, 40), snake_body) == False
    assert collision.check_self_collision((20, 40), snake_body) == True


def test_direction_change():
    """Test snake direction change logic."""
    initial_position = (200, 200)
    snake = Snake(initial_position)
    
    # Test initial direction
    assert snake.direction == (1, 0)  # Right
    
    # Test changing direction
    snake.change_direction((0, -1))  # Up
    assert snake.direction == (0, -1)
    
    # Test preventing reverse direction
    snake.change_direction((1, 0))  # Should not reverse to left
    assert snake.direction == (0, -1)


def test_game_over_conditions():
    """Test that game over conditions are properly detected."""
    game = Game(screen_width=100, screen_height=100, grid_width=5, grid_height=5)
    
    # Test wall collision
    game._snake = Snake((0, 0))  # Position at boundary
    game._snake.change_direction((-1, 0))  # Move left to hit wall
    game._update()
    assert game._game_over == True
    
    # Reset game state for next test
    game._game_over = False
    game._snake = Snake((50, 50))
    
    # Test self collision
    game._snake = Snake((50, 50))
    game._snake.grow()  # Grow to create body
    game._snake.change_direction((0, 1))
    game._snake.move()  # Move to create collision
    game._update()
    assert game._game_over == True
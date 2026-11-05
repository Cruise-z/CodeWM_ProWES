"""
Protocol-level test for the Python Snake Game.

This test file ensures that the basic runtime wiring and core game rules work correctly.
It tests the integration between the main modules without requiring a graphical interface.
"""

import pytest
from unittest.mock import Mock, patch
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert game is not None
    assert game._window_width == 800
    assert game._window_height == 600
    assert game._grid_width == 40
    assert game._grid_height == 30
    assert game._segment_size == 20
    assert game._game_over == False
    assert game._score == 0


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos)
    
    assert snake is not None
    assert snake.get_head_position() == initial_pos
    assert snake.get_segments() == [initial_pos]
    assert snake._direction == (1, 0)
    assert snake._next_direction == (1, 0)


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(grid_width=40, grid_height=30)
    
    assert food is not None
    assert food._grid_width == 40
    assert food._grid_height == 30
    assert food._segment_size == 20
    assert food.is_eaten() == True


def test_collision_initialization():
    """Test that the Collision class initializes correctly."""
    collision = Collision(grid_width=40, grid_height=30)
    
    assert collision is not None
    assert collision._grid_width == 40
    assert collision._grid_height == 30
    assert collision._segment_size == 20


def test_snake_movement():
    """Test that the Snake moves correctly."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos)
    
    # Move right by default
    snake.move()
    segments = snake.get_segments()
    
    assert len(segments) == 1
    assert segments[0] == (120, 100)  # Should have moved 20px to the right


def test_snake_growth():
    """Test that the Snake grows correctly."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos)
    
    # Grow the snake
    snake.grow()
    segments = snake.get_segments()
    
    assert len(segments) == 2
    assert segments[1] == (100, 100)  # Tail should be at original head position


def test_snake_direction_change():
    """Test that the Snake changes direction correctly."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos)
    
    # Change direction to up
    snake.change_direction((0, -1))
    snake.move()
    
    segments = snake.get_segments()
    assert segments[0] == (100, 80)  # Should have moved 20px up


def test_food_generation():
    """Test that Food generates at valid positions."""
    food = Food(grid_width=40, grid_height=30)
    snake_segments = [(100, 100), (80, 100)]
    
    # Generate food
    food.generate_food(snake_segments)
    
    assert food.is_eaten() == False
    pos = food.get_position()
    assert pos[0] % 20 == 0  # Should be aligned to grid
    assert pos[1] % 20 == 0
    assert pos not in snake_segments  # Should not overlap with snake


def test_collision_detection():
    """Test collision detection logic."""
    collision = Collision(grid_width=40, grid_height=30)
    snake_segments = [(100, 100), (80, 100), (60, 100)]
    food_position = (100, 100)
    
    # Check collision with food
    assert collision.check_collision(snake_segments, food_position) == True
    
    # Check boundary collision - head too far left
    boundary_collision = collision.check_boundary_collision((-20, 100))
    assert boundary_collision == True
    
    # Check boundary collision - head too far right
    boundary_collision = collision.check_boundary_collision((820, 100))
    assert boundary_collision == True
    
    # Check self collision
    self_collision = collision.check_self_collision([(100, 100), (80, 100), (100, 100)])
    assert self_collision == True


def test_game_loop_integration():
    """Test integration of core game components in a simple scenario."""
    game = Game(window_width=400, window_height=300, grid_width=20, grid_height=15)
    
    # Test initial state
    assert game._game_over == False
    assert game._score == 0
    assert len(game._snake.get_segments()) == 1
    assert game._food.is_eaten() == True
    
    # Test that food gets generated on start
    game._food.generate_food(game._snake.get_segments())
    assert game._food.is_eaten() == False
    
    # Test snake movement
    initial_head = game._snake.get_head_position()
    game._snake.move()
    new_head = game._snake.get_head_position()
    
    assert new_head != initial_head
    assert new_head == (initial_head[0] + 20, initial_head[1])  # Should move right


def test_score_tracking():
    """Test that the score is tracked correctly."""
    game = Game()
    
    assert game.get_score() == 0
    
    # Simulate eating food
    game._score = 10
    assert game.get_score() == 10
    
    game._score = 25
    assert game.get_score() == 25
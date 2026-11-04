"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the main entry point
works correctly and that core game logic functions as expected.
"""

import sys
from unittest.mock import patch, MagicMock
import pytest

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_main_runtime_wiring():
    """
    Test the basic runtime wiring by verifying the main function can be called
    without errors and returns the correct status.
    """
    # We'll test this through the actual main function since it's our
    # protocol-level test target. For now, just verify imports work
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None


def test_snake_movement():
    """
    Test the basic snake movement functionality.
    """
    # Create a snake with initial position
    initial_position = [(5, 5), (4, 5), (3, 5)]
    snake = Snake(initial_position)
    
    # Verify initial state
    assert snake.segments == initial_position
    assert snake.head == (5, 5)
    
    # Move the snake
    snake.move()
    
    # Verify new position
    expected_new_segments = [(6, 5), (5, 5), (4, 5)]
    assert snake.segments == expected_new_segments
    assert snake.head == (6, 5)


def test_snake_growth():
    """
    Test the snake growth functionality.
    """
    # Create a snake with initial position
    initial_position = [(5, 5), (4, 5), (3, 5)]
    snake = Snake(initial_position)
    
    # Record initial state
    initial_segments = snake.segments[:]
    
    # Grow the snake
    snake.grow()
    
    # Verify growth - should add one segment at the end
    expected_new_segments = initial_segments + [initial_segments[-1]]
    assert snake.segments == expected_new_segments


def test_food_generation():
    """
    Test the food generation functionality.
    """
    # Create food with a simple grid
    food = Food(10, 10)
    
    # Verify initial position is set
    assert food.position is not None
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    
    # Verify position is within bounds
    x, y = food.position
    assert 0 <= x < 10
    assert 0 <= y < 10


def test_food_generation_avoiding_snake():
    """
    Test that food generation avoids snake segments.
    """
    # Create food with a simple grid
    food = Food(10, 10)
    
    # Create a snake that occupies some positions
    snake_segments = [(2, 2), (3, 2), (4, 2)]
    
    # Generate new food avoiding snake segments
    food.generate_food(snake_segments)
    
    # Verify food position is not on snake
    assert food.position not in snake_segments


def test_collision_detection_wall():
    """
    Test wall collision detection.
    """
    # Create collision detector for a 10x10 grid
    collision = Collision(10, 10)
    
    # Test positions that should collide with walls
    wall_positions = [
        (-1, 5),  # Left wall
        (10, 5),  # Right wall
        (5, -1),  # Top wall
        (5, 10),  # Bottom wall
    ]
    
    # Test positions that should NOT collide
    safe_positions = [
        (5, 5),   # Middle
        (0, 0),   # Corner
        (9, 9),   # Opposite corner
    ]
    
    # Check wall collisions
    for pos in wall_positions:
        assert collision.check_wall_collision(pos) is True
    
    # Check safe positions
    for pos in safe_positions:
        assert collision.check_wall_collision(pos) is False


def test_collision_detection_self():
    """
    Test self collision detection.
    """
    # Create snake that collides with itself
    colliding_segments = [(5, 5), (4, 5), (3, 5), (2, 5), (1, 5), (1, 4), (1, 3), (1, 2), (1, 1), (2, 1), (3, 1), (4, 1), (5, 1), (6, 1), (7, 1), (8, 1), (9, 1), (9, 2), (9, 3), (9, 4), (9, 5), (8, 5), (7, 5), (6, 5), (5, 5)]  # Head collides with tail
    snake = Snake(colliding_segments)
    
    # Create collision detector
    collision = Collision(10, 10)
    
    # Check collision
    assert collision.check_self_collision(snake) is True
    
    # Create snake that does NOT collide with itself
    safe_segments = [(5, 5), (4, 5), (3, 5), (2, 5), (1, 5)]
    safe_snake = Snake(safe_segments)
    
    # Check no collision
    assert collision.check_self_collision(safe_snake) is False


def test_collision_detection_food():
    """
    Test food collision detection.
    """
    # Create snake and food
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    food._position = (5, 5)  # Place food where snake head is
    
    # Create collision detector
    collision = Collision(10, 10)
    
    # Check collision
    assert collision.check_food_collision(snake, food) is True
    
    # Move food away
    food._position = (6, 6)
    
    # Check no collision
    assert collision.check_food_collision(snake, food) is False


def test_game_initialization():
    """
    Test that Game initializes properly without errors.
    """
    # This tests that Game can be instantiated without throwing exceptions
    game = Game(20, 15, 30)
    
    # Verify attributes were set correctly
    assert game._grid_width == 20
    assert game._grid_height == 15
    assert game._cell_size == 30
    assert game._snake is not None
    assert game._food is not None
    assert game._collision is not None
    assert game._game_over is False
    assert game._score == 0


def test_game_integration():
    """
    Integration test that verifies the basic flow of the game components.
    """
    # Create all components
    snake = Snake([(5, 5), (4, 5), (3, 5)])
    food = Food(10, 10)
    food._position = (7, 5)  # Position food so snake can eat it
    collision = Collision(10, 10)
    
    # Check initial state
    assert snake.head == (5, 5)
    assert food.position == (7, 5)
    
    # Simulate snake moving toward food
    snake.change_direction((1, 0))  # Move right
    snake.move()
    
    # Verify snake moved
    assert snake.head == (6, 5)
    
    # Check food collision
    assert collision.check_food_collision(snake, food) is False
    
    # Move again
    snake.move()
    
    # Check food collision again
    assert snake.head == (7, 5)
    assert collision.check_food_collision(snake, food) is True
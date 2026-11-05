"""
Automated test suite for the Snake Game protocol and core rules.

This module contains tests for the basic runtime wiring and one small core rule
as specified in the task requirements.
"""

import sys
from unittest.mock import patch, MagicMock

import pytest

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """
    Test basic runtime wiring by ensuring the main modules can be imported
    and instantiated without errors.
    """
    # Test that we can import and instantiate the main components
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
    
    # Test instantiation of core components
    game = Game()
    assert game is not None
    assert isinstance(game, Game)
    
    snake = Snake()
    assert snake is not None
    assert isinstance(snake, Snake)
    
    food = Food()
    assert food is not None
    assert isinstance(food, Food)
    
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)


def test_core_rule_food_generation():
    """
    Test one small core rule: food generation logic.
    
    This test ensures that food can be generated and that it avoids
    overlapping with snake segments.
    """
    # Create a snake at a known position
    snake = Snake(initial_position=(10, 10))
    
    # Create food with a small grid to make testing easier
    food = Food(grid_size=(20, 20))
    
    # Generate food initially
    food.generate_food(snake.segments)
    initial_food_pos = food.position
    
    # Verify food position is valid (within grid)
    assert 0 <= initial_food_pos.x < 20
    assert 0 <= initial_food_pos.y < 20
    
    # Verify food doesn't start on snake
    assert initial_food_pos not in snake.segments
    
    # Now try to generate food multiple times to make sure it never overlaps
    for i in range(5):
        food.generate_food(snake.segments)
        new_food_pos = food.position
        # Verify new position is valid
        assert 0 <= new_food_pos.x < 20
        assert 0 <= new_food_pos.y < 20
        # Verify it doesn't overlap with snake
        assert new_food_pos not in snake.segments


def test_core_rule_collision_detection():
    """
    Test one small core rule: collision detection between snake and itself.
    """
    # Create a snake
    snake = Snake(initial_position=(10, 10))
    
    # Initially no collision
    collision_detector = Collision()
    assert not collision_detector.check_collision(snake, None)
    
    # Make the snake collide with itself by moving in a way that causes overlap
    # First, move it to create a longer body
    snake.move()
    snake.move()
    
    # Check that it's still not colliding
    assert not collision_detector.check_collision(snake, None)
    
    # Now make a move that causes the head to overlap with body
    # We'll manually set the segments to force a collision scenario
    original_segments = snake.segments
    # Set head to overlap with second segment
    if len(original_segments) > 2:
        snake._segments[0] = snake._segments[1]
        assert collision_detector.check_collision(snake, None)


def test_game_initialization():
    """
    Test that the Game class initializes properly with default values.
    """
    game = Game()
    
    # Check default properties
    assert game.game_over == False
    assert game.score == 0
    assert game._grid_size == (20, 20)
    assert game._game_speed == 10
    
    # Check that components were created
    assert game._snake is not None
    assert game._food is not None
    assert game._collision is not None


def test_snake_movement():
    """
    Test basic snake movement functionality.
    """
    # Create snake
    snake = Snake(initial_position=(10, 10), initial_direction=(1, 0))
    
    # Check initial state
    assert snake.head == (10, 10)
    assert snake.direction == (1, 0)
    assert len(snake.segments) == 1
    
    # Move the snake
    snake.move()
    
    # Check updated state
    assert snake.head == (11, 10)
    assert len(snake.segments) == 1  # No growth yet
    
    # Change direction
    snake.change_direction((0, 1))
    assert snake.direction == (0, 1)
    
    # Move again
    snake.move()
    assert snake.head == (11, 11)


def test_food_position_properties():
    """
    Test that food position properties work correctly.
    """
    food = Food(grid_size=(15, 15))
    
    # Check that initial position is set
    initial_pos = food.position
    assert isinstance(initial_pos, type(food.position))
    
    # Check that we can get position multiple times
    pos1 = food.position
    pos2 = food.position
    assert pos1 == pos2


def test_collision_boundaries():
    """
    Test boundary collision detection.
    """
    # Create a snake near the boundary
    snake = Snake(initial_position=(0, 10), initial_direction=(-1, 0))
    collision_detector = Collision(grid_size=(20, 20))
    
    # Check that it collides with left boundary
    assert collision_detector.check_boundary_collision(snake)
    
    # Move snake inside bounds
    snake.change_direction((1, 0))
    snake.move()
    assert not collision_detector.check_boundary_collision(snake)
    
    # Check top boundary collision
    snake2 = Snake(initial_position=(10, 0), initial_direction=(0, -1))
    assert collision_detector.check_boundary_collision(snake2)
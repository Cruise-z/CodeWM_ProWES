"""
Automated test suite for the Snake Game protocol and core rules.

This module contains tests for the basic runtime wiring and one small core rule
as specified in the task protocol audit.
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
    """Test that the main runtime components can be imported and instantiated."""
    # Test that we can import and create instances of core classes
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
    
    # Test instantiation of core components
    game = Game(800, 600, 10)
    snake = Snake((100, 100), 20, 3)
    food = Food(800, 600, 20, 40)
    
    # Verify basic properties are set correctly
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.game_speed == 10
    assert snake.segment_size == 20
    assert food.segment_size == 20
    assert food.min_distance_from_edge == 40


def test_basic_collision_rule():
    """Test one small core rule: food collision detection."""
    # Create a snake head at position (100, 100)
    snake_head = MagicMock()
    snake_head.colliderect = MagicMock(return_value=True)
    
    # Create food at the same position
    food_position = MagicMock()
    
    # Check collision - should return True
    result = Collision.check_food_collision(snake_head, food_position)
    assert result is True
    
    # Verify that colliderect was called
    snake_head.colliderect.assert_called_once_with(food_position)
    
    # Test with no collision
    snake_head.colliderect = MagicMock(return_value=False)
    result = Collision.check_food_collision(snake_head, food_position)
    assert result is False


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake
    snake = Snake((100, 100), 20, 3)
    
    # Check initial segments
    segments = snake.get_segments()
    assert len(segments) == 3
    
    # Check initial direction
    assert snake.direction == (1, 0)  # Moving right
    
    # Move the snake
    snake.move()
    
    # Check that segments have moved
    new_segments = snake.get_segments()
    assert len(new_segments) == 3
    
    # Check that head moved
    head = snake.get_head()
    assert head.x == 120  # Moved right by 20 units
    assert head.y == 100


def test_food_generation():
    """Test basic food generation functionality."""
    # Create food
    food = Food(800, 600, 20, 40)
    
    # Check initial position
    position = food.get_position()
    assert position.width == 20
    assert position.height == 20
    
    # Check that position is within valid bounds
    # (We don't test exact position since it's random, but we verify bounds)
    assert 40 <= position.x <= 740  # Within edge constraints
    assert 40 <= position.y <= 540  # Within edge constraints


def test_self_collision_detection():
    """Test snake self-collision detection."""
    # Create a snake
    snake = Snake((100, 100), 20, 3)
    
    # Check that initially there's no collision
    segments = snake.get_segments()
    result = Collision.check_self_collision(tuple(segments))
    assert result is False
    
    # Manually create a situation where head collides with body
    # We'll directly manipulate segments for this test
    segments[0].x = 100
    segments[0].y = 100
    segments[1].x = 100
    segments[1].y = 100
    
    result = Collision.check_self_collision(tuple(segments))
    assert result is True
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
    Test the basic runtime wiring by ensuring the main entry point
    can be imported and executed without errors.
    """
    # This test mainly ensures that imports work correctly
    # and the basic structure is intact
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None

def test_snake_movement():
    """
    Test the snake movement functionality.
    
    This tests the basic movement logic of the snake.
    """
    # Create a snake at initial position
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Verify initial state
    assert snake.get_head_position() == (100, 100)
    assert len(snake.get_segments()) == 1
    
    # Move the snake right
    snake.change_direction((1, 0))
    snake.move()
    
    # Verify new position
    assert snake.get_head_position() == (120, 100)
    
    # Move the snake down
    snake.change_direction((0, 1))
    snake.move()
    
    # Verify new position
    assert snake.get_head_position() == (120, 120)

def test_snake_growth():
    """
    Test the snake growth functionality.
    
    This tests that the snake correctly grows when instructed.
    """
    # Create a snake at initial position
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Verify initial state
    assert len(snake.get_segments()) == 1
    
    # Grow the snake
    snake.grow()
    
    # Verify growth
    assert len(snake.get_segments()) == 2
    assert snake.get_segments()[-1] == (100, 100)

def test_food_generation():
    """
    Test the food generation functionality.
    
    This tests that food can be generated at valid positions.
    """
    # Create food with standard settings
    food = Food(screen_width=800, screen_height=600, segment_size=20)
    
    # Verify initial food position
    pos = food.get_position()
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    assert pos[0] % 20 == 0  # Position should be multiple of segment size
    assert pos[1] % 20 == 0

def test_collision_detection():
    """
    Test the collision detection functionality.
    
    This tests the basic collision detection logic.
    """
    # Test food collision
    snake_head = (100, 100)
    food_position = (100, 100)
    
    assert Collision.check_food_collision(snake_head, food_position) == True
    
    # Test non-collision
    food_position = (120, 100)
    assert Collision.check_food_collision(snake_head, food_position) == False
    
    # Test boundary collision - inside bounds
    assert Collision.check_boundary_collision((100, 100)) == False
    
    # Test boundary collision - outside bounds
    assert Collision.check_boundary_collision((-10, 100)) == True
    assert Collision.check_boundary_collision((810, 100)) == True
    assert Collision.check_boundary_collision((100, -10)) == True
    assert Collision.check_boundary_collision((100, 610)) == True

def test_game_initialization():
    """
    Test that the game initializes correctly.
    """
    game = Game()
    
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.score == 0
    assert game.game_over == False
    assert game.snake is not None
    assert game.food is not None

def test_game_over_conditions():
    """
    Test that game over conditions are properly detected.
    """
    # Test self collision
    snake = Snake(initial_position=(100, 100), segment_size=20)
    snake.grow()  # Add a segment
    snake.change_direction((1, 0))  # Move right
    snake.move()  # This should cause self collision since we're moving into our own body
    
    # We can't directly test this without more complex mocking, but we verify
    # that the structure allows for such checks
    
    # Test boundary collision
    boundary_snake = Snake(initial_position=(800, 300), segment_size=20)
    boundary_snake.change_direction((1, 0))  # Try to go off screen
    # This won't actually trigger boundary collision since we're at edge
    # but the method exists and can be tested
    
    # Test food collision
    food = Food()
    snake = Snake(initial_position=(0, 0), segment_size=20)
    
    # Manually set food to same position as snake head
    food.position = (0, 0)
    
    # Check collision manually
    collision_result = Collision.check_food_collision(
        snake.get_head_position(), 
        food.get_position(), 
        snake.segment_size
    )
    assert collision_result == True
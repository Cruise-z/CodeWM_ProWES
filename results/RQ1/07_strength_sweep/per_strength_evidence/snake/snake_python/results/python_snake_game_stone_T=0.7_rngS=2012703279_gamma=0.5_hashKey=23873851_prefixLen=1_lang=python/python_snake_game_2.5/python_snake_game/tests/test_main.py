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
    # and that the basic structure is in place
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None


def test_snake_movement():
    """
    Test the snake movement functionality.
    
    This tests the basic movement logic of the snake entity.
    """
    # Create a snake at initial position (100, 100)
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Verify initial state
    assert snake.get_segments() == [(100, 100)]
    assert snake.direction == (1, 0)  # Moving right
    
    # Move the snake
    snake.move()
    
    # After one move, snake should be at (120, 100)
    assert snake.get_segments() == [(120, 100)]
    
    # Change direction to up
    snake.change_direction((0, -1))
    snake.move()
    
    # After moving up, snake should be at (120, 80)
    assert snake.get_segments() == [(120, 80)]


def test_food_generation():
    """
    Test the food generation functionality.
    
    This tests that food can be generated at random positions.
    """
    # Create food with a small grid for easier testing
    food = Food(grid_width=10, grid_height=10, segment_size=20)
    
    # Verify initial food position
    pos = food.get_position()
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    assert pos[0] % 20 == 0  # Position should be aligned to segment size
    assert pos[1] % 20 == 0


def test_collision_detection():
    """
    Test the collision detection logic.
    
    This tests the basic collision checking functionality.
    """
    # Create a collision detector with a small grid
    collision = Collision(grid_width=10, grid_height=10, segment_size=20)
    
    # Test food collision - when snake head is at food position
    snake_segments = [(40, 40)]  # Snake head at (40, 40)
    food_position = (40, 40)     # Food at same position
    
    assert collision.check_food_collision(snake_segments, food_position) == True
    
    # Test boundary collision - when snake head goes out of bounds
    snake_segments = [(-20, 40)]  # Head out of left boundary
    window_width = 200
    window_height = 200
    
    assert collision.check_boundary_collision(snake_segments, window_width, window_height) == True
    
    # Test self collision - when snake head collides with its body
    snake_segments = [(40, 40), (60, 40), (40, 40)]  # Head collides with tail
    assert collision.check_self_collision(snake_segments) == True


def test_game_initialization():
    """
    Test that the game can be initialized properly.
    """
    # Create a game instance
    game = Game(window_width=400, window_height=300, 
                grid_width=20, grid_height=15, segment_size=20)
    
    # Verify game state
    assert game.window_width == 400
    assert game.window_height == 300
    assert game.grid_width == 20
    assert game.grid_height == 15
    assert game.segment_size == 20
    assert game.score == 0
    assert game.game_over == False
    assert game.running == True
    
    # Verify game objects are created
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None


def test_game_loop_integration():
    """
    Test integration of core game components in a simplified way.
    """
    # Create a game instance
    game = Game(window_width=400, window_height=300, 
                grid_width=20, grid_height=15, segment_size=20)
    
    # Test snake movement and food collision
    # Manually set snake to have head at food position
    game.snake = Snake(initial_position=(40, 40), segment_size=20)
    game.food = Food(grid_width=20, grid_height=15, segment_size=20)
    
    # Manually set food to same position as snake head
    game.food.position = (40, 40)
    
    # Check initial state
    assert game.snake.get_segments()[0] == (40, 40)
    assert game.food.get_position() == (40, 40)
    
    # Update game state (this would normally be done in the main loop)
    game.update()
    
    # After update, snake should have grown and score increased
    assert len(game.snake.get_segments()) == 2  # Snake grew
    assert game.score == 10  # Score increased by 10
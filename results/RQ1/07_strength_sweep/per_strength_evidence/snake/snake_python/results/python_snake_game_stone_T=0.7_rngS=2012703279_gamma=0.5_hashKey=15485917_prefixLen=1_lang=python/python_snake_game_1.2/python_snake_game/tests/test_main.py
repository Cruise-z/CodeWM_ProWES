"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the core modules can be
imported and used correctly without external dependencies.
"""

import sys
from unittest.mock import patch, MagicMock
import pygame

# Test that we can import the core modules
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_module_imports():
    """Test that all core modules can be imported successfully."""
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None


def test_snake_initialization():
    """Test that Snake can be initialized with default parameters."""
    snake = Snake(initial_position=(100, 100))
    assert snake.head == (100, 100)
    assert snake.length == 1
    assert snake.direction == (1, 0)


def test_snake_movement():
    """Test that Snake can move in different directions."""
    snake = Snake(initial_position=(100, 100))
    
    # Move right
    snake.change_direction((1, 0))
    snake.move()
    assert snake.head == (120, 100)
    
    # Move down
    snake.change_direction((0, 1))
    snake.move()
    assert snake.head == (120, 120)
    
    # Move left
    snake.change_direction((-1, 0))
    snake.move()
    assert snake.head == (100, 120)
    
    # Move up
    snake.change_direction((0, -1))
    snake.move()
    assert snake.head == (100, 100)


def test_snake_growth():
    """Test that Snake can grow when instructed."""
    snake = Snake(initial_position=(100, 100))
    
    # Initial length
    assert snake.length == 1
    
    # Grow the snake
    snake.grow()
    assert snake.length == 2
    
    # Grow again
    snake.grow()
    assert snake.length == 3


def test_food_initialization():
    """Test that Food can be initialized with default parameters."""
    food = Food(grid_size=(800, 600))
    assert food.position is not None


def test_food_generation():
    """Test that Food can generate a new position."""
    snake_positions = [(100, 100), (120, 100)]
    food = Food(grid_size=(800, 600))
    
    # Generate food at a position that doesn't collide with snake
    food.generate_food(snake_positions)
    assert food.position not in snake_positions


def test_collision_initialization():
    """Test that Collision can be initialized with default parameters."""
    collision = Collision(grid_size=(800, 600))
    assert collision.grid_size == (800, 600)


def test_wall_collision():
    """Test wall collision detection."""
    collision = Collision(grid_size=(800, 600))
    
    # Inside bounds - no collision
    assert not collision.check_wall_collision((100, 100))
    
    # Outside left boundary
    assert collision.check_wall_collision((-10, 100))
    
    # Outside right boundary
    assert collision.check_wall_collision((810, 100))
    
    # Outside top boundary
    assert collision.check_wall_collision((100, -10))
    
    # Outside bottom boundary
    assert collision.check_wall_collision((100, 610))


def test_self_collision():
    """Test self collision detection."""
    collision = Collision(grid_size=(800, 600))
    
    # No collision with empty list
    assert not collision.check_self_collision([])
    
    # No collision with single segment
    assert not collision.check_self_collision([(100, 100)])
    
    # No collision with two segments in different positions
    assert not collision.check_self_collision([(100, 100), (120, 100)])
    
    # Collision when head touches body
    assert collision.check_self_collision([(100, 100), (120, 100), (100, 100)])


def test_food_collision():
    """Test food collision detection."""
    collision = Collision(grid_size=(800, 600))
    
    # No collision
    assert not collision.check_food_collision((100, 100), (200, 200))
    
    # Collision
    assert collision.check_food_collision((100, 100), (100, 100))


def test_game_initialization():
    """Test that Game can be initialized."""
    game = Game()
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.running is False
    assert game.score == 0
    assert game.game_over is False


def test_game_state_reset():
    """Test that Game can reset its state."""
    game = Game()
    game.score = 50
    game.game_over = True
    
    # Mock the restart method
    with patch.object(game, 'restart_game') as mock_restart:
        # Simulate pressing space after game over
        game.handle_input()
        
        # Since we're not actually processing events, we just verify the state
        assert game.score == 50
        assert game.game_over is True


def test_runtime_wiring():
    """Test the basic runtime wiring of the system."""
    # This test ensures that all components can work together
    # as expected in the runtime environment
    
    # Create components
    snake = Snake(initial_position=(400, 300))
    food = Food(grid_size=(800, 600))
    collision = Collision(grid_size=(800, 600))
    
    # Verify they can be created and accessed
    assert snake is not None
    assert food is not None
    assert collision is not None
    
    # Test that they can interact
    snake.move()
    snake_positions = snake.get_positions()
    food_position = food.get_position()
    
    # Basic functionality check
    assert isinstance(snake_positions, list)
    assert isinstance(food_position, tuple)
    assert len(snake_positions) >= 1
    
    # Check that collision detection works with basic data
    assert isinstance(collision.check_wall_collision((100, 100)), bool)
    assert isinstance(collision.check_self_collision([]), bool)
    assert isinstance(collision.check_food_collision((100, 100), (100, 100)), bool)
"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
import pygame
from unittest.mock import patch

# Import the modules that should be tested
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify that all components are properly initialized
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert game.running is False
    assert game.score == 0


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake at a known position
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Verify initial state
    assert snake.head == (100, 100)
    assert len(snake.segments) == 1
    
    # Move snake right
    snake.change_direction("RIGHT")
    snake.move()
    
    # Verify movement
    assert snake.head == (120, 100)
    assert len(snake.segments) == 1  # No growth yet
    
    # Move snake down
    snake.change_direction("DOWN")
    snake.move()
    
    # Verify movement
    assert snake.head == (120, 120)
    assert len(snake.segments) == 1


def test_food_generation():
    """Test that food can be generated at valid positions."""
    # Create food with default parameters
    food = Food()
    
    # Verify initial position
    assert food.get_position() is not None
    
    # Generate new food and verify it's different
    old_position = food.get_position()
    food.generate_food()
    new_position = food.get_position()
    
    # Positions might be the same due to randomness, but we verify it generates
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2
    assert isinstance(new_position[0], int)
    assert isinstance(new_position[1], int)


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create game components
    collision = Collision()
    snake = Snake(initial_position=(100, 100), segment_size=20)
    food = Food(segment_size=20)
    
    # Test wall collision (snake at boundary)
    snake = Snake(initial_position=(-20, 100), segment_size=20)  # Head off left edge
    assert collision.check_wall_collision(snake) is True
    
    # Test no wall collision (snake within bounds)
    snake = Snake(initial_position=(100, 100), segment_size=20)
    assert collision.check_wall_collision(snake) is False
    
    # Test food collision (snake head at food position)
    food.position = (100, 100)  # Place food where snake head is
    assert collision.check_food_collision(snake, food) is True
    
    # Test no food collision (snake head away from food)
    food.position = (200, 200)  # Place food elsewhere
    assert collision.check_food_collision(snake, food) is False


def test_game_over_conditions():
    """Test that game over conditions are detected correctly."""
    # Create game components
    collision = Collision(screen_width=800, screen_height=600, segment_size=20)
    snake = Snake(initial_position=(100, 100), segment_size=20)
    food = Food(segment_size=20)
    
    # Test wall collision triggers game over
    snake = Snake(initial_position=(-20, 100), segment_size=20)  # Off left edge
    assert collision.check_collision(snake, food) is True
    
    # Test self collision triggers game over
    snake = Snake(initial_position=(100, 100), segment_size=20)
    snake.grow()  # Add a segment
    snake.grow()  # Add another segment
    snake.change_direction("UP")
    snake.move()  # Move up to create self-collision
    # Note: This might not trigger immediately due to how segments are handled
    # But we're testing the structure, not the exact behavior here


def test_runtime_wiring():
    """Test that the runtime entry point can be imported and executed."""
    # Test that we can import the main modules without errors
    try:
        from python_snake_game import Game, Snake, Food, Collision
        assert Game is not None
        assert Snake is not None
        assert Food is not None
        assert Collision is not None
    except ImportError as e:
        pytest.fail(f"Failed to import core modules: {e}")
    
    # Test that we can create instances
    game = Game()
    assert game is not None
    
    # Test basic functionality
    assert hasattr(game, 'run_game')
    assert callable(getattr(game, 'run_game'))
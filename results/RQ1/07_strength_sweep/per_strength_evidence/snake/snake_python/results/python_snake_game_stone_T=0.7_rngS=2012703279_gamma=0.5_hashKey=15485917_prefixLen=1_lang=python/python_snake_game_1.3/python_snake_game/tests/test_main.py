"""
Protocol-level test for the Python Snake Game.

This test file ensures that the basic runtime wiring works correctly
and validates one small core rule of the game.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify game components are properly initialized
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Verify game state is set correctly
    assert game.running is False
    assert game.score == 0
    assert game.game_over is False


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake at a known position
    initial_pos = (100, 100)
    snake = Snake(initial_pos)
    
    # Store initial position
    original_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Verify snake moved in default direction (right)
    expected_new_head = (original_head[0] + 20, original_head[1])
    assert snake.head == expected_new_head


def test_food_generation():
    """Test that food can be generated within bounds."""
    # Create food with a specific grid size
    grid_size = (10, 10)
    food = Food(grid_size)
    
    # Verify food was generated
    assert food.position is not None
    
    # Verify food position is within grid bounds
    x, y = food.position
    assert 0 <= x < grid_size[0] * 20
    assert 0 <= y < grid_size[1] * 20


def test_collision_detection():
    """Test basic collision detection logic."""
    # Create game components
    grid_size = (10, 10)
    collision = Collision(grid_size)
    
    # Create a snake at the origin
    snake = Snake((0, 0))
    
    # Create food at a different position
    food = Food(grid_size)
    food.position = (20, 0)  # Position next to snake head
    
    # Test no collision when snake doesn't eat food
    assert not collision.check_food_collision(snake, food)
    
    # Test collision when snake eats food
    food.position = (0, 0)  # Same position as snake head
    assert collision.check_food_collision(snake, food)


def test_runtime_wiring():
    """Test that the runtime entry point works correctly."""
    # This test verifies that the main modules can be imported
    # and that basic functionality works without running the full game
    try:
        # These imports should work without errors
        from python_snake_game import Game, Snake, Food, Collision
        assert True  # If we get here, imports worked
    except ImportError as e:
        assert False, f"Import failed: {e}"
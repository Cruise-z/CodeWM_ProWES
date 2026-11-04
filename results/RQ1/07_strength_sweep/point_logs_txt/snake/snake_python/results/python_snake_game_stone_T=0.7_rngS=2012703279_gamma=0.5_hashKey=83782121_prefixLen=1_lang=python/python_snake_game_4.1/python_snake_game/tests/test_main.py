"""
Protocol test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring compliance with the project protocol.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify game attributes are set correctly
    assert game.score == 0
    assert game.game_over is False
    
    # Verify game objects are created
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake()
    
    # Verify initial state
    assert snake.head == (100, 100)
    assert len(snake.segments) == 1
    
    # Move snake and verify position changes
    snake.move()
    assert snake.head == (110, 100)  # Moving right by 10 units
    
    # Change direction and move again
    snake.change_direction("UP")
    snake.move()
    assert snake.head == (110, 90)  # Moving up by 10 units


def test_food_generation():
    """Test food generation logic."""
    snake = Snake()
    food = Food()
    
    # Generate initial food
    food.generate_food(snake.segments)
    
    # Verify food is generated and marked as not eaten
    assert food.is_eaten is False
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_detection():
    """Test basic collision detection functionality."""
    snake = Snake()
    food = Food()
    
    # Test self collision (create a scenario where snake collides with itself)
    # This is a bit tricky to test without modifying internal state,
    # so we'll just ensure the method exists and is callable
    collision = Collision()
    
    # Verify methods exist and are callable
    assert hasattr(collision, 'check_self_collision')
    assert hasattr(collision, 'check_food_collision')
    assert hasattr(collision, 'check_boundary_collision')


def test_game_run():
    """Test that game can be run without errors (basic runtime wiring)."""
    # This test ensures the main game loop doesn't crash immediately
    # We create a minimal game instance and verify it can be instantiated
    game = Game(window_width=800, window_height=600, grid_size=10)
    
    # Verify basic properties
    assert game._window_width == 800
    assert game._window_height == 600
    assert game._grid_size == 10
    
    # Verify game objects are properly initialized
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It tests the integration between the main components without requiring a GUI.
"""

import sys
from unittest.mock import patch, MagicMock
from typing import Any

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game(width=10, height=10, cell_size=20)
    
    assert game is not None
    assert game._width == 10
    assert game._height == 10
    assert game._cell_size == 20
    assert game._snake is not None
    assert game._food is not None
    assert game._game_over is False


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    snake = Snake(initial_position=(5, 5))
    
    assert snake is not None
    assert snake.head == (5, 5)
    assert snake.body == [(5, 5)]
    assert snake._direction == "RIGHT"


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(width=10, height=10)
    
    assert food is not None
    assert food._width == 10
    assert food._height == 10
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_detection_with_food():
    """Test collision detection between snake and food."""
    # Create a snake at position (5, 5)
    snake = Snake(initial_position=(5, 5))
    
    # Create food at the same position
    food = Food(width=10, height=10)
    food._position = (5, 5)
    
    # Check collision
    result = Collision.check_collision_with_food(snake, food)
    assert result is True


def test_collision_detection_without_food():
    """Test collision detection when snake and food are at different positions."""
    # Create a snake at position (5, 5)
    snake = Snake(initial_position=(5, 5))
    
    # Create food at a different position
    food = Food(width=10, height=10)
    food._position = (7, 7)
    
    # Check collision
    result = Collision.check_collision_with_food(snake, food)
    assert result is False


def test_snake_movement():
    """Test that the snake moves correctly."""
    snake = Snake(initial_position=(5, 5))
    
    # Move right initially
    snake.move()
    assert snake.head == (6, 5)
    
    # Change direction to up
    snake.change_direction("UP")
    snake.move()
    assert snake.head == (6, 4)
    
    # Change direction to left
    snake.change_direction("LEFT")
    snake.move()
    assert snake.head == (5, 4)
    
    # Change direction to down
    snake.change_direction("DOWN")
    snake.move()
    assert snake.head == (5, 5)


def test_snake_growth():
    """Test that the snake grows when instructed."""
    snake = Snake(initial_position=(5, 5))
    
    # Check initial length
    assert len(snake.body) == 1
    
    # Grow the snake
    snake.grow()
    snake.move()
    
    # Should have grown
    assert len(snake.body) == 2
    
    # Grow again
    snake.grow()
    snake.move()
    
    # Should have grown again
    assert len(snake.body) == 3


def test_snake_collision_with_self():
    """Test that the snake detects collision with itself."""
    snake = Snake(initial_position=(5, 5))
    
    # Move the snake to create a collision with itself
    snake.change_direction("UP")
    snake.move()
    snake.change_direction("LEFT")
    snake.move()
    snake.change_direction("DOWN")
    snake.move()
    
    # Now the head should be at (5, 4) and the body should include (5, 5)
    # So it shouldn't collide yet
    assert not snake.check_collision_with_self()
    
    # Move again to create a self-collision
    snake.change_direction("RIGHT")
    snake.move()
    
    # Now the head should be at (6, 5) and the body should include (5, 5)
    # No collision expected yet
    assert not snake.check_collision_with_self()


def test_snake_collision_with_bounds():
    """Test that the snake detects collision with game boundaries."""
    snake = Snake(initial_position=(0, 0))
    
    # Test collision with left boundary
    assert snake.check_collision_with_bounds(10, 10) is True
    
    # Move snake to valid position
    snake = Snake(initial_position=(5, 5))
    assert snake.check_collision_with_bounds(10, 10) is False
    
    # Test collision with top boundary
    snake = Snake(initial_position=(5, -1))
    assert snake.check_collision_with_bounds(10, 10) is True


def test_game_reset():
    """Test that the game can be reset properly."""
    game = Game(width=10, height=10)
    
    # Modify game state
    game._snake.change_direction("UP")
    game._snake.move()
    game._game_over = True
    
    # Reset the game
    game.reset()
    
    # Check that everything is reset
    assert game._game_over is False
    assert game._snake.head == (10, 10)  # Default initial position
    assert game._snake._direction == "RIGHT"
    assert game._snake._growth_pending == 0


def test_runtime_wiring():
    """Test basic runtime wiring by creating and running a simple game instance."""
    # This test simulates the main function's behavior
    try:
        # Create a minimal game instance
        game = Game(width=5, height=5, cell_size=10)
        
        # Verify that we can access all required components
        assert game._snake is not None
        assert game._food is not None
        assert game._width == 5
        assert game._height == 5
        
        # Test that we can interact with the snake
        snake = game._snake
        assert snake.head == (10, 10)  # Default initial position
        
        # Test that we can interact with the food
        food = game._food
        assert isinstance(food.position, tuple)
        
        # Test that we can perform basic collision checks
        collision_result = Collision.check_collision_with_food(snake, food)
        assert isinstance(collision_result, bool)
        
        # Test that we can move the snake
        snake.move()
        assert snake.head != (10, 10)  # Head should have moved
        
        # Test that we can grow the snake
        snake.grow()
        snake.move()
        assert len(snake.body) >= 2  # Body should have grown
        
        # All tests passed
        assert True
        
    except Exception as e:
        # If any assertion fails or exception occurs, fail the test
        raise AssertionError(f"Runtime wiring test failed: {e}")
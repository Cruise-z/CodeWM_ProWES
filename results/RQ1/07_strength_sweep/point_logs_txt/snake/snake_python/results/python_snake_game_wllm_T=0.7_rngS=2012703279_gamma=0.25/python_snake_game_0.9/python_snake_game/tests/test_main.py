"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring works correctly
and validates one small core rule of the game.
"""

import sys
from unittest.mock import patch

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main modules can be imported and instantiated."""
    # Test that all modules can be imported without errors
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
    
    # Test that Game can be instantiated
    game = Game()
    assert game is not None
    
    # Test that Snake can be instantiated
    snake = Snake()
    assert snake is not None
    
    # Test that Food can be instantiated
    food = Food()
    assert food is not None
    
    # Test that Collision can be instantiated (it's a static class)
    collision = Collision()
    assert collision is not None


def test_core_rule_snake_movement():
    """Test the core rule: snake moves in the correct direction."""
    # Create a snake at a known position
    initial_position = [(5, 5), (4, 5), (3, 5)]
    snake = Snake(initial_position)
    
    # Verify initial position
    assert snake.segments == initial_position
    assert snake.head == (5, 5)
    
    # Move the snake right
    result = snake.move()
    assert result == "success"
    
    # Check that snake moved right
    expected_position = [(6, 5), (5, 5), (4, 5)]
    assert snake.segments == expected_position
    assert snake.head == (6, 5)
    
    # Move the snake down
    result = snake.change_direction((0, 1))
    assert result == "success"
    result = snake.move()
    assert result == "success"
    
    # Check that snake moved down
    expected_position = [(6, 6), (6, 5), (5, 5)]
    assert snake.segments == expected_position
    assert snake.head == (6, 6)


def test_core_rule_food_generation():
    """Test the core rule: food is generated at random positions."""
    # Create food with a small grid for easier testing
    food = Food(grid_width=5, grid_height=5)
    
    # Generate food multiple times and ensure it's within bounds
    for _ in range(100):
        old_position = food.position
        result = food.generate_food()
        assert result == "success"
        
        # Check that new position is within grid bounds
        x, y = food.position
        assert 0 <= x < 5
        assert 0 <= y < 5
        # Position should have changed (very unlikely to be the same)
        # Note: This test might fail with very low probability due to randomness


def test_core_rule_collision_detection():
    """Test the core rule: collision detection works correctly."""
    # Create a snake and food
    snake = Snake([(5, 5)])
    food = Food(grid_width=10, grid_height=10)
    
    # Place food at the same position as snake head (collision)
    food._position = (5, 5)
    
    # Check collision when snake eats food
    collision_result = Collision.check_collision(snake, food)
    assert collision_result is True
    
    # Move snake away from food
    snake.move()
    
    # Check no collision when snake doesn't eat food
    collision_result = Collision.check_collision(snake, food)
    assert collision_result is False
    
    # Check collision when snake hits itself (head at position 1)
    snake = Snake([(5, 5), (4, 5), (5, 5)])  # Head at same position as segment 2
    collision_result = Collision.check_collision(snake, food)
    assert collision_result is True
    
    # Check collision when snake hits wall
    snake = Snake([(-1, 5)])  # Head outside left wall
    collision_result = Collision.check_collision(snake, food)
    assert collision_result is True
    
    snake = Snake([(10, 5)])  # Head outside right wall
    collision_result = Collision.check_collision(snake, food)
    assert collision_result is True
    
    snake = Snake([(5, -1)])  # Head outside top wall
    collision_result = Collision.check_collision(snake, food)
    assert collision_result is True
    
    snake = Snake([(5, 10)])  # Head outside bottom wall
    collision_result = Collision.check_collision(snake, food)
    assert collision_result is True


def test_game_integration():
    """Test integration of game components."""
    # Create a game instance
    game = Game(grid_width=10, grid_height=10)
    
    # Check initial state
    assert game.score == 0
    assert game.game_over is False
    
    # Test that game can run without errors
    result = game.run_game()
    assert result == "success"
    
    # Test that we can change snake direction
    result = game.change_snake_direction((0, 1))
    assert result == "success"
    
    # Test that we can reset the game
    result = game.reset_game()
    assert result == "success"
    assert game.score == 0
    assert game.game_over is False
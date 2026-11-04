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
    
    # Test that Game properties are accessible
    assert hasattr(game, 'score')
    assert hasattr(game, 'game_over')
    

def test_core_rule_snake_movement():
    """Test the basic snake movement functionality."""
    # Create a snake at a known position
    initial_segments = [(5, 5), (4, 5), (3, 5)]  # Horizontal line
    snake = Snake(initial_segments)
    
    # Verify initial state
    assert snake.segments == initial_segments
    assert snake.head == (5, 5)
    
    # Move the snake right
    result = snake.move()
    assert result == "success"
    
    # Check that the snake moved correctly
    expected_segments = [(6, 5), (5, 5), (4, 5)]
    assert snake.segments == expected_segments
    assert snake.head == (6, 5)
    
    # Move the snake up
    result = snake.change_direction((-1, 0))  # Change to left direction
    assert result == "success"
    
    result = snake.move()
    assert result == "success"
    
    # Check that the snake moved correctly again
    expected_segments = [(5, 5), (6, 5), (5, 5)]
    assert snake.segments == expected_segments
    assert snake.head == (5, 5)


def test_core_rule_food_generation():
    """Test that food can be generated at random positions."""
    # Create food with a small grid for easier testing
    food = Food(grid_width=10, grid_height=10)
    
    # Verify initial position is set
    assert food.position is not None
    
    # Generate new food and verify it's different
    old_position = food.position
    result = food.generate_food()
    assert result == "success"
    
    # The new position should be different (though possible to be the same)
    # We just want to ensure it doesn't crash and returns success
    assert food.position is not None


def test_core_rule_collision_detection():
    """Test basic collision detection functionality."""
    # Create a snake and food at known positions
    snake = Snake([(5, 5)])
    food = Food(grid_width=10, grid_height=10)
    food._position = (5, 5)  # Place food at snake head
    
    # Check collision when snake eats food
    collision_result = Collision.check_collision(snake, food, 10, 10)
    assert collision_result is True
    
    # Create a snake that hits itself
    snake_self_collision = Snake([(5, 5), (4, 5), (3, 5), (5, 5)])  # Head collides with body
    food_no_collision = Food(grid_width=10, grid_height=10)
    food_no_collision._position = (9, 9)
    
    # Check collision when snake hits itself
    collision_result = Collision.check_collision(snake_self_collision, food_no_collision, 10, 10)
    assert collision_result is True
    
    # Create a snake that hits wall
    snake_wall_collision = Snake([(10, 5)])  # Head outside grid
    food_no_collision = Food(grid_width=10, grid_height=10)
    food_no_collision._position = (9, 9)
    
    # Check collision when snake hits wall
    collision_result = Collision.check_collision(snake_wall_collision, food_no_collision, 10, 10)
    assert collision_result is True


def test_game_integration():
    """Test integration of core components in the game."""
    # Create a game instance
    game = Game(grid_width=10, grid_height=10)
    
    # Verify initial game state
    assert game.score == 0
    assert game.game_over is False
    
    # Test that snake and food are initialized
    assert game._snake is not None
    assert game._food is not None
    
    # Test changing snake direction
    result = game.change_snake_direction((0, -1))
    assert result == "success"
    
    # Test game run (should not crash)
    result = game.run_game()
    assert result == "success"
    
    # Test game reset
    result = game.reset_game()
    assert result == "success"
    assert game.score == 0
    assert game.game_over is False
"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the core modules can be
imported and used correctly without external dependencies.
"""

import sys
import os

# Add the project root to the path to allow importing from python_snake_game
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)) + "/..")

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """
    Test that the basic runtime wiring works correctly.
    
    This test ensures that all core modules can be imported and instantiated
    without errors, verifying the basic runtime setup.
    """
    # Test that we can create instances of all core classes
    game = Game(800, 600)
    snake = Snake((400, 300), 20)
    food = Food((800, 600), 20)
    collision = Collision((800, 600), 20)
    
    # Verify that instances were created successfully
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    
    # Verify initial state
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert snake.length == 1
    assert snake.head == (400, 300)


def test_core_rule_food_generation():
    """
    Test one small core rule: food generation.
    
    This test verifies that the food generation logic works correctly
    by checking that generated food positions are within the grid bounds.
    """
    # Create a food instance
    food = Food((800, 600), 20)
    
    # Generate food multiple times and check bounds
    for _ in range(100):
        old_position = food.position
        food.generate_food()
        
        # Check that food position is within grid bounds
        x, y = food.position
        assert 0 <= x < 800, f"Food X position {x} is outside grid bounds"
        assert 0 <= y < 600, f"Food Y position {y} is outside grid bounds"
        
        # Ensure position changed (this is a probabilistic test)
        # We don't strictly require it to change every time, but it should be valid
        assert x % 20 == 0, f"Food X position {x} is not aligned to segment size"
        assert y % 20 == 0, f"Food Y position {y} is not aligned to segment size"


def test_core_rule_collision_detection():
    """
    Test one small core rule: collision detection.
    
    This test verifies that the collision detection logic works correctly
    for detecting when snake head collides with food.
    """
    # Create game components
    snake = Snake((200, 200), 20)
    food = Food((800, 600), 20)
    collision = Collision((800, 600), 20)
    
    # Set food to same position as snake head (should collide)
    food.position = (200, 200)
    
    # Check collision result
    result = collision.check_collision(snake, food)
    assert result == "food", f"Expected 'food' collision, got '{result}'"
    
    # Set food to different position (should not collide)
    food.position = (300, 300)
    result = collision.check_collision(snake, food)
    assert result == "none", f"Expected 'none' collision, got '{result}'"
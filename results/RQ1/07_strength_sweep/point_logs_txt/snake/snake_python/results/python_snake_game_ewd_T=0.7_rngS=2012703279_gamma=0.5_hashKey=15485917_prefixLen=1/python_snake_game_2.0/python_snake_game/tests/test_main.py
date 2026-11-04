"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring compliance with the protocol.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """
    Test that the basic runtime wiring works correctly.
    
    This test ensures that the core modules can be imported and instantiated
    without errors, verifying the basic runtime setup.
    """
    # Test that all modules can be imported
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
    
    # Test instantiation of core components
    game = Game()
    assert game is not None
    
    snake = Snake(initial_position=(100, 100))
    assert snake is not None
    
    food = Food(screen_width=800, screen_height=600)
    assert food is not None


def test_collision_detection_rule():
    """
    Test one small core rule: collision detection between snake and food.
    
    This test verifies that the collision detection logic properly identifies
    when the snake head collides with food.
    """
    # Create a snake at position (100, 100)
    snake = Snake(initial_position=(100, 100))
    
    # Create food at the same position as snake head
    food = Food(screen_width=800, screen_height=600)
    food_position = (100, 100)
    food._position = food_position  # Directly set for this test
    
    # Check if collision occurs
    collision_result = Collision.check_food_collision(
        snake.get_body(), 
        food_position
    )
    
    # Should detect collision since both are at (100, 100)
    assert collision_result is True
    
    # Create food at different position
    food._position = (200, 200)  # Different position
    
    # Check if collision occurs
    collision_result = Collision.check_food_collision(
        snake.get_body(), 
        food._position
    )
    
    # Should not detect collision since they're at different positions
    assert collision_result is False
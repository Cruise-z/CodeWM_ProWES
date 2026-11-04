"""
Protocol-level test for the Snake Game.

This test ensures that the basic runtime wiring works correctly
and validates one small core rule of the game.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring() -> None:
    """
    Test that the basic runtime wiring works correctly.
    
    This test verifies that the main components can be instantiated
    and that the game can be initialized without errors.
    """
    # Initialize Pygame (required for some components)
    pygame.init()
    
    # Test that we can create a Game instance
    game = Game()
    
    # Verify that game components were created properly
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Verify initial game state
    assert not game.running
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    
    # Clean up
    pygame.quit()


def test_basic_collision_rule() -> None:
    """
    Test one small core rule: snake collision with itself.
    
    This test verifies that the collision detection logic works correctly
    for the case when the snake collides with itself.
    """
    # Initialize Pygame
    pygame.init()
    
    # Create a snake that will collide with itself
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Manually set up a situation where the snake will collide with itself
    # Move the snake so its head and body overlap
    snake.segments = [(100, 100), (80, 100), (60, 100), (100, 100)]
    
    # Check if collision with self is detected
    result = snake.check_collision_with_self()
    
    # Verify that collision was detected
    assert result is True
    
    # Create a snake that doesn't collide with itself
    safe_snake = Snake(initial_position=(100, 100), segment_size=20)
    safe_snake.segments = [(100, 100), (80, 100), (60, 100), (40, 100)]
    
    # Check if collision with self is detected (should be false)
    result_safe = safe_snake.check_collision_with_self()
    
    # Verify that no collision was detected
    assert result_safe is False
    
    # Clean up
    pygame.quit()
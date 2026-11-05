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
    Test that the game can be instantiated and run without errors.
    
    This test ensures that the basic runtime wiring works correctly,
    verifying that all components can be imported and instantiated
    as expected by the protocol.
    """
    # Initialize Pygame
    pygame.init()
    
    try:
        # Test instantiation of core components
        game = Game()
        snake = Snake(initial_position=(100, 100))
        food = Food()
        collision = Collision()
        
        # Verify that components were created successfully
        assert game is not None
        assert snake is not None
        assert food is not None
        assert collision is not None
        
        # Verify that the game can be run without exceptions
        # Note: We don't actually run the full game loop here
        # since that would require a display, but we verify
        # the structure is sound
        assert hasattr(game, '_snake')
        assert hasattr(game, '_food')
        assert hasattr(game, '_collision')
        assert hasattr(game, '_screen_width')
        assert hasattr(game, '_screen_height')
        
    finally:
        # Clean up Pygame
        pygame.quit()


def test_core_rule_collision_detection():
    """
    Test one small core rule: collision detection between snake and food.
    
    This test verifies that the collision detection logic works correctly
    for the fundamental game mechanic of snake eating food.
    """
    # Initialize Pygame
    pygame.init()
    
    try:
        # Create a simple game scenario
        game = Game(screen_width=400, screen_height=400, segment_size=20)
        
        # Manually place snake at position (20, 20) and food at (20, 20)
        # This should trigger a collision
        game._snake = Snake(initial_position=(20, 20), segment_size=20)
        game._food = Food(segment_size=20)
        game._food._position = (20, 20)
        game._food._is_eaten = False
        
        # Check collision
        boundaries = (400, 400)
        collision_result = Collision.check_food_collision(game._snake, game._food)
        
        # Verify that collision is detected
        assert collision_result is True
        
        # Now place food at different position (40, 40)
        game._food._position = (40, 40)
        game._food._is_eaten = False
        
        # Check collision again
        collision_result = Collision.check_food_collision(game._snake, game._food)
        
        # Verify that no collision occurs
        assert collision_result is False
        
    finally:
        # Clean up Pygame
        pygame.quit()
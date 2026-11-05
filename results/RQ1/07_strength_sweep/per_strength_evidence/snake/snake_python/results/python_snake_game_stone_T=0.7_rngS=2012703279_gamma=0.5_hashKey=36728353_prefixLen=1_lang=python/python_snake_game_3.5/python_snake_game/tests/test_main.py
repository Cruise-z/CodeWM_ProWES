"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring compliance with the project protocol.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring() -> None:
    """
    Test that the game can be instantiated and run without errors.
    
    This ensures the basic runtime wiring is functional.
    """
    # Initialize pygame (required for some components)
    pygame.init()
    
    try:
        # Create a game instance
        game = Game()
        
        # Verify that the game has the expected components
        assert hasattr(game, '_snake')
        assert hasattr(game, '_food')
        assert hasattr(game, '_clock')
        assert hasattr(game, '_running')
        assert hasattr(game, '_score')
        
        # Verify component types
        assert isinstance(game._snake, Snake)
        assert isinstance(game._food, Food)
        
        # Verify that the game can be created with custom screen size
        game_custom = Game((1000, 800))
        assert game_custom._screen_width == 1000
        assert game_custom._screen_height == 800
        
    finally:
        pygame.quit()


def test_core_rule_collision_detection() -> None:
    """
    Test one small core rule: collision detection between snake and food.
    
    This tests the fundamental collision logic that drives game mechanics.
    """
    # Initialize pygame
    pygame.init()
    
    try:
        # Create test snake and food
        snake = Snake((20, 20))  # Start at position (20, 20)
        food = Food()
        
        # Position food at the same location as snake head
        food._position = (20, 20)
        
        # Test collision detection
        result = Collision.check_food_collision(snake, food)
        assert result is True
        
        # Test when they don't collide
        food._position = (40, 40)
        result = Collision.check_food_collision(snake, food)
        assert result is False
        
        # Test boundary collision (snake at boundary)
        snake_boundary = Snake((0, 0))
        result = Collision.check_boundaries(snake_boundary, (800, 600))
        assert result is True
        
        # Test self collision (snake with itself)
        snake_self = Snake((20, 20))
        snake_self._segments = [(20, 20), (40, 20), (20, 20)]  # Head collides with body
        result = Collision.check_self_collision(snake_self)
        assert result is True
        
    finally:
        pygame.quit()
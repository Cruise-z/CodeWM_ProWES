"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the game can be instantiated and run without errors."""
    # Initialize pygame
    pygame.init()
    
    try:
        # Create game instance
        game = Game()
        
        # Verify that game components are properly initialized
        assert game is not None
        assert isinstance(game, Game)
        
        # Verify that game entities are properly created
        assert hasattr(game, '_snake')
        assert isinstance(game._snake, Snake)
        
        assert hasattr(game, '_food')
        assert isinstance(game._food, Food)
        
        assert hasattr(game, '_collision')
        assert isinstance(game._collision, Collision)
        
        # Verify that game state is initialized correctly
        assert hasattr(game, '_score')
        assert game._score == 0
        
        assert hasattr(game, '_game_over')
        assert game._game_over is False
        
        assert hasattr(game, '_paused')
        assert game._paused is False
        
        # Test that we can access game methods
        assert hasattr(game, 'get_score')
        assert hasattr(game, 'is_game_over')
        assert hasattr(game, 'is_paused')
        
    finally:
        # Clean up pygame
        pygame.quit()


def test_core_rule_collision_detection():
    """Test one small core rule: food collision detection."""
    # Initialize pygame
    pygame.init()
    
    try:
        # Create game instance
        game = Game()
        
        # Test normal food collision
        snake = game._snake
        food = game._food
        collision = game._collision
        
        # Reset snake to known position
        snake.reset((5, 5))
        
        # Place food at snake head position
        food_position = (5, 5)
        # We need to manually set the food position for this test
        # Since the Food class doesn't expose direct position setting,
        # we'll directly manipulate the internal attribute for testing purposes
        food._position = food_position
        
        # Get snake head position
        snake_head = snake.get_head()
        
        # Test collision detection
        result = collision.check_food_collision(snake_head, food_position)
        assert result is True
        
        # Test non-collision
        food_position = (10, 10)
        food._position = food_position
        snake_head = snake.get_head()
        result = collision.check_food_collision(snake_head, food_position)
        assert result is False
        
    finally:
        # Clean up pygame
        pygame.quit()
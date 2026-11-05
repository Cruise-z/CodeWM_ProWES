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


def test_runtime_wiring() -> None:
    """
    Test that the game can be instantiated and run without errors.
    
    This ensures the basic runtime wiring is correct and the game
    can be initialized properly.
    """
    # Initialize pygame (required for the game to work)
    pygame.init()
    
    try:
        # Create a game instance with default settings
        game = Game()
        
        # Verify that the game components were created correctly
        assert game is not None
        assert hasattr(game, '_snake')
        assert hasattr(game, '_food')
        assert hasattr(game, '_score')
        assert hasattr(game, '_game_over')
        
        # Verify that the snake and food were initialized correctly
        assert isinstance(game._snake, Snake)
        assert isinstance(game._food, Food)
        
        # Verify initial game state
        assert game._score == 0
        assert game._game_over is False
        
        # Verify snake initial state
        snake_segments = game._snake.get_segments()
        assert len(snake_segments) == 1  # Snake starts with one segment
        expected_initial_position = (
            game._grid_width // 2 * game._segment_size,
            game._grid_height // 2 * game._segment_size
        )
        assert snake_segments[0] == expected_initial_position
        
        # Verify food initial state
        food_position = game._food.get_position()
        # Food position should be within grid bounds
        assert 0 <= food_position[0] < game._grid_width * game._segment_size
        assert 0 <= food_position[1] < game._grid_height * game._segment_size
        
    finally:
        # Clean up pygame
        pygame.quit()


def test_collision_detection_rule() -> None:
    """
    Test a small core rule: collision detection between snake and food.
    
    This validates the collision checking logic works correctly.
    """
    # Initialize pygame (required for the collision module)
    pygame.init()
    
    try:
        # Create a simple snake and food for testing
        snake = Snake(initial_position=(100, 100), segment_size=20)
        food = Food(grid_size=(40, 30), segment_size=20)
        
        # Test case 1: Snake head at same position as food - should collide
        snake._segments = [(100, 100)]  # Head at food position
        food._position = (100, 100)     # Food at same position
        
        result = Collision.check_collision(
            snake_segments=snake.get_segments(),
            food_position=food.get_position(),
            segment_size=20
        )
        assert result is True, "Snake should collide with food when at same position"
        
        # Test case 2: Snake head at different position than food - should not collide
        snake._segments = [(80, 80)]   # Head at different position
        food._position = (100, 100)    # Food at different position
        
        result = Collision.check_collision(
            snake_segments=snake.get_segments(),
            food_position=food.get_position(),
            segment_size=20
        )
        assert result is False, "Snake should not collide with food when at different positions"
        
        # Test case 3: Snake head at food position with different segment size
        snake._segments = [(150, 150)]  # Head at food position (with different segment size)
        food._position = (150, 150)     # Food at same position
        
        result = Collision.check_collision(
            snake_segments=snake.get_segments(),
            food_position=food.get_position(),
            segment_size=30
        )
        assert result is True, "Snake should collide with food regardless of segment size"
        
    finally:
        # Clean up pygame
        pygame.quit()
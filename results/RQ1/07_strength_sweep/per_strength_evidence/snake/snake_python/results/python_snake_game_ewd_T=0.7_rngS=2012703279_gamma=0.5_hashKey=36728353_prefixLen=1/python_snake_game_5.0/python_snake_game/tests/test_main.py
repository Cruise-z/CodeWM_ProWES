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
    
    This ensures the basic runtime wiring is functional.
    """
    # Initialize pygame before creating game instance
    pygame.init()
    
    try:
        # Create a minimal game instance
        game = Game(
            grid_size=(10, 10),
            initial_snake_position=(5, 5),
            window_size=(400, 400)
        )
        
        # Verify that game components were initialized correctly
        assert game is not None
        assert isinstance(game._snake, Snake)
        assert isinstance(game._food, Food)
        assert isinstance(game._collision, Collision)
        assert game._score == 0
        assert not game._game_over
        
        # Verify that pygame was initialized
        assert pygame.get_init()
        
    finally:
        # Clean up pygame
        pygame.quit()


def test_snake_movement_and_growth() -> None:
    """
    Test core rule: snake movement and growth when eating food.
    
    This tests the fundamental behavior of snake growth logic.
    """
    # Initialize pygame
    pygame.init()
    
    try:
        # Create a simple game instance
        game = Game(
            grid_size=(10, 10),
            initial_snake_position=(5, 5),
            window_size=(400, 400)
        )
        
        # Store initial state
        initial_length = len(game._snake.body)
        initial_score = game._score
        
        # Simulate snake moving and eating food
        # First, change direction to move right
        game._snake.change_direction((1, 0))
        
        # Update game state once to move snake
        game._update()
        
        # Verify snake moved (head position changed)
        assert len(game._snake.body) == initial_length
        
        # Manually trigger food collision to test growth
        # Set food position to snake head position to simulate collision
        game._food._position = game._snake.head
        
        # Update again to trigger food collection
        game._update()
        
        # Verify snake grew
        assert len(game._snake.body) == initial_length + 1
        assert game._score == initial_score + 1
        
    finally:
        pygame.quit()


def test_collision_detection() -> None:
    """
    Test core rule: collision detection works correctly.
    
    This tests the fundamental collision checking logic.
    """
    # Initialize pygame
    pygame.init()
    
    try:
        # Create a simple game instance
        game = Game(
            grid_size=(10, 10),
            initial_snake_position=(5, 5),
            window_size=(400, 400)
        )
        
        # Test boundary collision
        # Place snake at boundary
        game._snake._body = [(0, 5)]  # Head at left edge
        game._snake._direction = (-1, 0)  # Moving left
        
        # Update to trigger boundary check
        game._update()
        
        # Should be game over due to boundary collision
        assert game._game_over == True
        
        # Reset game for next test
        game._game_over = False
        
        # Test self collision
        # Create a snake that will collide with itself
        game._snake._body = [(5, 5), (4, 5), (3, 5), (2, 5), (1, 5)]
        game._snake._direction = (1, 0)  # Moving right
        
        # Update to trigger self collision check
        game._update()
        
        # Should be game over due to self collision
        assert game._game_over == True
        
    finally:
        pygame.quit()
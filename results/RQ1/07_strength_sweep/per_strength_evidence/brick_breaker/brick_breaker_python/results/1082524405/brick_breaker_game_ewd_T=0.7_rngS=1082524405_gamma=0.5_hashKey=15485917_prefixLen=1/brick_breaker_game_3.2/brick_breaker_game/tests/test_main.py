"""
Unit tests for the brick breaker game.

This module contains tests for the core game functionality,
ensuring proper initialization, runtime wiring, and basic game rules.
"""

import pygame
from unittest.mock import Mock, patch

from brick_breaker.game import Game
from brick_breaker.collision import check_collision


def test_game_initialization():
    """Test that the game initializes correctly."""
    # Initialize pygame before creating the game
    pygame.init()
    
    try:
        game = Game()
        
        # Verify game components are initialized
        assert game.ball is not None
        assert game.paddle is not None
        assert game.bricks is not None
        assert game.score is not None
        
        # Verify initial game state
        assert game.running is False
        assert len(game.bricks) > 0
    finally:
        pygame.quit()


def test_collision_detection():
    """Test basic collision detection logic."""
    # Create mock objects for testing
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect.return_value = True
    
    brick = Mock()
    brick.rect = Mock()
    brick.rect.colliderect.return_value = True
    
    # Test collision detection
    result = check_collision(ball.rect, brick.rect)
    assert result is True


def test_game_run_method():
    """Test that the game run method can be called without errors."""
    # Initialize pygame before creating the game
    pygame.init()
    
    try:
        game = Game()
        
        # Mock the game loop methods to avoid actual rendering
        with patch.object(game, 'handle_events') as mock_handle_events, \
             patch.object(game, 'update') as mock_update, \
             patch.object(game, 'draw') as mock_draw, \
             patch.object(game, 'clock') as mock_clock:
            
            # Set running flag to True to enter the loop
            game.running = True
            
            # Mock the clock.tick to avoid actual timing delays
            mock_clock.tick.return_value = 60
            
            # Call run method - this should not raise an exception
            # We don't test the full loop here, just that it doesn't crash on startup
            try:
                game.run()
            except SystemExit:
                # Expected when game ends normally
                pass
                
            # Verify that the core methods were called
            mock_handle_events.assert_called()
            mock_update.assert_called()
            mock_draw.assert_called()
    finally:
        pygame.quit()


def test_basic_runtime_wiring():
    """Test that all core modules can be imported and connected properly."""
    # This test ensures that all modules can be imported and that the
    # basic wiring between components works without runtime errors
    
    from brick_breaker.ball import Ball
    from brick_breaker.paddle import Paddle
    from brick_breaker.brick import Brick
    from brick_breaker.score import Score
    from brick_breaker.collision import check_collision
    
    # Create instances to ensure classes work
    ball = Ball(100, 100)
    paddle = Paddle(200, 400)
    brick = Brick(150, 150, 50, 20)
    score = Score()
    
    # Test basic operations
    assert ball.x == 100
    assert ball.y == 100
    assert paddle.x == 200
    assert paddle.y == 400
    assert brick.x == 150
    assert brick.y == 150
    assert brick.width == 50
    assert brick.height == 20
    assert score.points == 0
    
    # Test collision function exists and can be called
    assert callable(check_collision)
    
    # Ensure the game can be instantiated with these components
    game = Game()
    assert game.ball is not None
    assert game.paddle is not None
    assert game.bricks is not None
    assert game.score is not None
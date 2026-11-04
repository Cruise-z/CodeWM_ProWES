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
    # Create mock objects for testing collision
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=True)
    
    brick = Mock()
    brick.rect = Mock()
    brick.rect.colliderect = Mock(return_value=True)
    
    # Test collision detection
    result = check_collision(ball, brick)
    assert result is True
    
    # Test no collision
    ball.rect.colliderect.return_value = False
    result = check_collision(ball, brick)
    assert result is False


def test_game_run_method():
    """Test that the game run method can be called without errors."""
    pygame.init()
    
    try:
        game = Game()
        
        # Mock the game loop methods to avoid actual rendering
        with patch.object(game, 'handle_events') as mock_handle_events, \
             patch.object(game, 'update') as mock_update, \
             patch.object(game, 'render') as mock_render, \
             patch.object(game, 'clock') as mock_clock:
            
            # Set running to True to enter the loop
            game.running = True
            
            # Mock the clock.tick to prevent actual delays
            mock_clock.tick.return_value = 0
            
            # Call run method - this should not raise an exception
            # We're not actually testing the full game loop here,
            # just ensuring the method can be called
            game.run()
            
            # Verify that the expected methods were called
            mock_handle_events.assert_called()
            mock_update.assert_called()
            mock_render.assert_called()
    finally:
        pygame.quit()


def test_basic_runtime_wiring():
    """Test basic runtime wiring and imports work correctly."""
    # This test ensures all modules can be imported and basic functionality works
    from brick_breaker.ball import Ball
    from brick_breaker.paddle import Paddle
    from brick_breaker.brick import Brick
    from brick_breaker.score import Score
    
    # Test instantiation of core entities
    ball = Ball(100, 100)
    paddle = Paddle(200, 300)
    brick = Brick(150, 200, 50, 20)
    score = Score()
    
    # Basic assertions to ensure objects are created properly
    assert ball.x == 100
    assert ball.y == 100
    assert paddle.x == 200
    assert paddle.y == 300
    assert brick.x == 150
    assert brick.y == 200
    assert brick.width == 50
    assert brick.height == 20
    assert score.points == 0
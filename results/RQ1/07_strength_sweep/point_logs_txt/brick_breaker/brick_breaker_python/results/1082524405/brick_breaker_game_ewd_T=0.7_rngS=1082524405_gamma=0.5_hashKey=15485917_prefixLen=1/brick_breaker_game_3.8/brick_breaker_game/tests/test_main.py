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
        
        # Verify that game components are properly initialized
        assert game.ball is not None
        assert game.paddle is not None
        assert game.bricks is not None
        assert game.score is not None
        
        # Verify initial game state
        assert game.running is False
        assert len(game.bricks) > 0
    finally:
        pygame.quit()


def test_basic_runtime_wiring():
    """Test basic runtime wiring and execution path."""
    # Mock the pygame modules to avoid display initialization
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_events, \
         patch('pygame.key.get_pressed') as mock_keys:
        
        # Setup mocks
        mock_clock.return_value.tick.return_value = 60
        mock_events.return_value = []
        mock_keys.return_value = [False] * 256
        
        # Create game instance
        game = Game()
        
        # Mock game components to avoid actual rendering
        game.ball = Mock()
        game.paddle = Mock()
        game.score = Mock()
        
        # Mock bricks to avoid actual brick creation
        game.bricks = [Mock()]
        
        # Mock game loop conditions to exit after one iteration
        original_running = game.running
        game.running = True
        
        # Mock game methods to prevent actual execution
        game._handle_events = Mock()
        game._update = Mock()
        game._draw = Mock()
        
        # Try to run the game briefly
        try:
            game.run()
        except SystemExit:
            pass  # Expected when game exits
        
        # Verify that the core methods were called
        game._handle_events.assert_called_once()
        game._update.assert_called_once()
        game._draw.assert_called_once()
        
        # Restore original state
        game.running = original_running


def test_collision_detection():
    """Test basic collision detection logic."""
    # Test collision between ball and brick
    ball_rect = pygame.Rect(100, 100, 10, 10)
    brick_rect = pygame.Rect(105, 105, 50, 20)
    
    collision = check_collision(ball_rect, brick_rect)
    assert collision is True
    
    # Test no collision
    ball_rect = pygame.Rect(100, 100, 10, 10)
    brick_rect = pygame.Rect(150, 150, 50, 20)
    
    collision = check_collision(ball_rect, brick_rect)
    assert collision is False
"""
Automated tests for the Brick Breaker game.

This module contains protocol-level tests that verify the basic
runtime wiring and core game rules work correctly.
"""

import pytest
from unittest.mock import Mock, patch

from brick_breaker.game import Game
from brick_breaker.collision import check_collision


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    game = Game()
    
    # Verify game components are initialized
    assert game.ball is not None
    assert game.paddle is not None
    assert game.bricks is not None
    assert game.score is not None


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    
    # Should have a run method
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    # Create mock objects for testing collision
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=True)
    
    brick = Mock()
    brick.rect = Mock()
    brick.rect.colliderect = Mock(return_value=True)
    
    # Test that collision is detected
    result = check_collision(ball, brick)
    assert result is True


def test_collision_detection_no_collision():
    """Test collision detection when no collision occurs."""
    # Create mock objects for testing collision
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=False)
    
    brick = Mock()
    brick.rect = Mock()
    brick.rect.colliderect = Mock(return_value=False)
    
    # Test that no collision is detected
    result = check_collision(ball, brick)
    assert result is False


def test_game_integration():
    """Integration test to ensure basic game components work together."""
    # Mock pygame to avoid display initialization
    with patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'), \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.key.get_pressed') as mock_key_pressed:
        
        # Setup mocks
        mock_event_get.return_value = []
        mock_key_pressed.return_value = []
        
        # Initialize game
        game = Game()
        
        # Verify game components are properly set up
        assert game.ball is not None
        assert game.paddle is not None
        assert len(game.bricks) > 0
        assert game.score is not None
        
        # Verify basic methods exist
        assert hasattr(game, 'run')
        assert hasattr(game, 'update')
        assert hasattr(game, 'draw')
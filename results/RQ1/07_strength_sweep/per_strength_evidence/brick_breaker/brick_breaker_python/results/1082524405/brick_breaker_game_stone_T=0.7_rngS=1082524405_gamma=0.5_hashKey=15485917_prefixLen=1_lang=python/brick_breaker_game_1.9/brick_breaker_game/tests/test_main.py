"""
Automated tests for the brick breaker game.

This module contains tests for the core game functionality,
focusing on runtime wiring and basic game rules.
"""

import pytest
from unittest.mock import Mock, patch

from brick_breaker.game import Game
from brick_breaker.collision import check_collision


def test_game_initialization():
    """Test that the game initializes correctly."""
    game = Game()
    
    # Check that game components are properly initialized
    assert game.ball is not None
    assert game.paddle is not None
    assert game.bricks is not None
    assert game.score is not None


def test_game_run_method_exists():
    """Test that the game has a run method."""
    game = Game()
    
    # Should have a run method
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    # Create mock objects for testing
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=True)
    
    brick = Mock()
    brick.rect = Mock()
    
    # Test collision detection
    result = check_collision(ball, brick)
    assert result is True


def test_collision_detection_no_collision():
    """Test collision detection when no collision occurs."""
    # Create mock objects for testing
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=False)
    
    brick = Mock()
    brick.rect = Mock()
    
    # Test collision detection
    result = check_collision(ball, brick)
    assert result is False


def test_game_runtime_wiring():
    """Test basic runtime wiring of game components."""
    # Mock pygame to avoid display initialization
    with patch('pygame.init'), patch('pygame.display.set_mode'):
        game = Game()
        
        # Verify all components are present
        assert game.ball is not None
        assert game.paddle is not None
        assert len(game.bricks) > 0
        assert game.score is not None
        
        # Verify methods exist
        assert hasattr(game, 'run')
        assert hasattr(game.ball, 'move')
        assert hasattr(game.paddle, 'move')
        assert hasattr(game, 'update')
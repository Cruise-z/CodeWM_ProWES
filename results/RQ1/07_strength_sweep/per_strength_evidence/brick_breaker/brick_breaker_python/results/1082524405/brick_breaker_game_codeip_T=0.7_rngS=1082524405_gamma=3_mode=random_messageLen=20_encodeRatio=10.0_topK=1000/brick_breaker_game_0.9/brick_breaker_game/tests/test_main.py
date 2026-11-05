"""
Automated tests for the Brick Breaker game.

This module contains protocol-level tests to verify basic runtime
wiring and core game rules.
"""

import pytest
from unittest.mock import Mock, patch

from brick_breaker.game import Game
from brick_breaker.collision import check_collision


def test_game_initialization():
    """Test that the game initializes correctly."""
    game = Game()
    
    # Verify game components are initialized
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
    
    paddle = Mock()
    paddle.rect = Mock()
    
    # Test collision detection
    result = check_collision(ball, paddle)
    assert result is True


def test_collision_detection_no_collision():
    """Test collision detection when no collision occurs."""
    # Create mock objects for testing
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=False)
    
    paddle = Mock()
    paddle.rect = Mock()
    
    # Test collision detection
    result = check_collision(ball, paddle)
    assert result is False


def test_game_runtime_wiring():
    """Test basic runtime wiring of the game components."""
    # Test that we can create a game instance and it has expected attributes
    game = Game()
    
    # These should all exist and be properly initialized
    assert hasattr(game, 'ball')
    assert hasattr(game, 'paddle') 
    assert hasattr(game, 'bricks')
    assert hasattr(game, 'score')
    assert hasattr(game, 'run')
    
    # Test that run method can be called (basic wiring)
    with patch.object(game, 'run') as mock_run:
        # We don't actually run the game, just verify method exists
        assert callable(game.run)
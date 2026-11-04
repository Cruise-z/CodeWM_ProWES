"""Automated tests for the brick breaker game protocol compliance."""

import pytest
from unittest.mock import Mock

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
    
    # Should be callable
    assert callable(getattr(game, 'run', None))


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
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


def test_collision_detection_no_collision():
    """Test collision detection when no collision occurs."""
    # Create mock objects for testing collision
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=False)
    
    brick = Mock()
    brick.rect = Mock()
    brick.rect.colliderect = Mock(return_value=False)
    
    # Test collision detection
    result = check_collision(ball, brick)
    assert result is False
"""
Automated tests for the brick breaker game.

This module contains protocol-level tests to ensure the basic runtime
wiring and core game rules work correctly.
"""

import pytest
from unittest.mock import MagicMock

from brick_breaker.game import Game
from brick_breaker.collision import check_collision


def test_game_initialization():
    """Test that the game can be initialized successfully."""
    game = Game()
    
    # Verify game components are initialized
    assert game.ball is not None
    assert game.paddle is not None
    assert game.bricks is not None
    assert game.score is not None


def test_game_run_method_exists():
    """Test that the game has a run method."""
    game = Game()
    
    # Should be callable without raising an exception
    assert callable(getattr(game, 'run', None))


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    # Create mock objects for testing
    ball = MagicMock()
    ball.rect = MagicMock()
    ball.rect.colliderect = MagicMock(return_value=True)
    
    brick = MagicMock()
    brick.rect = MagicMock()
    
    # Test that collision detection works
    result = check_collision(ball.rect, brick.rect)
    assert result is True


def test_collision_detection_no_collision():
    """Test collision detection when no collision occurs."""
    # Create mock objects for testing
    ball = MagicMock()
    ball.rect = MagicMock()
    ball.rect.colliderect = MagicMock(return_value=False)
    
    brick = MagicMock()
    brick.rect = MagicMock()
    
    # Test that collision detection returns False when no collision
    result = check_collision(ball.rect, brick.rect)
    assert result is False


def test_score_update():
    """Test that score updating works correctly."""
    from brick_breaker.score import Score
    
    score = Score()
    
    # Initial score should be zero
    assert score.value == 0
    
    # Update score
    score.update(10)
    assert score.value == 10
    
    # Update again
    score.update(5)
    assert score.value == 15
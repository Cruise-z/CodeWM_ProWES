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
    
    # Verify run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    # Create mock objects for testing collision logic
    ball = MagicMock()
    ball.rect = MagicMock()
    ball.rect.colliderect = MagicMock(return_value=True)
    
    paddle = MagicMock()
    paddle.rect = MagicMock()
    
    # Test that collision check works
    result = check_collision(ball.rect, paddle.rect)
    assert result is True


def test_collision_detection_no_collision():
    """Test collision detection when no collision occurs."""
    # Create mock objects for testing collision logic
    ball = MagicMock()
    ball.rect = MagicMock()
    ball.rect.colliderect = MagicMock(return_value=False)
    
    paddle = MagicMock()
    paddle.rect = MagicMock()
    
    # Test that collision check returns False when no collision
    result = check_collision(ball.rect, paddle.rect)
    assert result is False


def test_score_update():
    """Test that score can be updated."""
    from brick_breaker.score import Score
    
    score = Score()
    
    # Verify initial score
    assert score.value == 0
    
    # Update score
    score.update(10)
    
    # Verify score was updated
    assert score.value == 10
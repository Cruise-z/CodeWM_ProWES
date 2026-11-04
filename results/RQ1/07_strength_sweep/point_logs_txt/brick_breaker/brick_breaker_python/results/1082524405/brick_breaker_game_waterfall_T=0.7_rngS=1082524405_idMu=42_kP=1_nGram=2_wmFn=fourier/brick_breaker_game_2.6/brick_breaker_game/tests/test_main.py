"""
Automated tests for the brick breaker game.

This module contains protocol-level tests to verify basic runtime
wiring and core game rules.
"""

import pytest
from unittest.mock import MagicMock

from brick_breaker.game import Game
from brick_breaker.collision import check_collision


def test_game_initialization():
    """Test that the game can be initialized successfully."""
    game = Game()
    assert game is not None
    assert hasattr(game, 'ball')
    assert hasattr(game, 'paddle')
    assert hasattr(game, 'bricks')
    assert hasattr(game, 'score')


def test_basic_runtime_wiring():
    """Test basic runtime wiring by checking if game components can be accessed."""
    game = Game()
    
    # Check that game components exist and are of correct types
    assert game.ball is not None
    assert game.paddle is not None
    assert isinstance(game.bricks, list)
    assert game.score is not None


def test_collision_detection():
    """Test basic collision detection logic."""
    # Create mock objects for testing
    ball = MagicMock()
    ball.rect = MagicMock()
    ball.rect.colliderect = MagicMock(return_value=True)
    
    paddle = MagicMock()
    paddle.rect = MagicMock()
    
    # Test that collision check works
    result = check_collision(ball.rect, paddle.rect)
    assert result is True
    
    # Test with no collision
    ball.rect.colliderect.return_value = False
    result = check_collision(ball.rect, paddle.rect)
    assert result is False
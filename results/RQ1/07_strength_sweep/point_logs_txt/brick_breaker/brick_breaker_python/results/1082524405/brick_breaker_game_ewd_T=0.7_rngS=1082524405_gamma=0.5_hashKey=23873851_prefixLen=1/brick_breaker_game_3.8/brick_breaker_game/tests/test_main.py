"""Automated tests for the Brick Breaker game."""

import pytest
from unittest.mock import Mock, patch

from brick_breaker.game import Game
from brick_breaker.collision import check_collision


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    game = Game()
    
    assert game.ball is not None
    assert game.paddle is not None
    assert game.bricks is not None
    assert game.score is not None


def test_collision_detection():
    """Test basic collision detection logic."""
    # Create mock objects with known positions
    ball_mock = Mock()
    ball_mock.rect = Mock()
    ball_mock.rect.x = 100
    ball_mock.rect.y = 100
    ball_mock.rect.width = 10
    ball_mock.rect.height = 10
    
    brick_mock = Mock()
    brick_mock.rect = Mock()
    brick_mock.rect.x = 100
    brick_mock.rect.y = 100
    brick_mock.rect.width = 50
    brick_mock.rect.height = 20
    
    # Test collision
    result = check_collision(ball_mock.rect, brick_mock.rect)
    assert result is True


def test_game_run_method_exists():
    """Test that the Game.run method exists and can be called."""
    game = Game()
    
    # This should not raise an exception
    assert hasattr(game, 'run')
    
    # We can't fully test run() without pygame, but we can ensure it's callable
    assert callable(getattr(game, 'run'))
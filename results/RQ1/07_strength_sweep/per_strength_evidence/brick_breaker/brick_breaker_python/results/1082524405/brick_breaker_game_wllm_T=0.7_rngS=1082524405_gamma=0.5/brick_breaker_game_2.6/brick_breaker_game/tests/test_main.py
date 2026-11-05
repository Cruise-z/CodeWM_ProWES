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
    
    # Should not raise an exception
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    # Test with mock objects
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=True)
    
    paddle = Mock()
    paddle.rect = Mock()
    
    # Should return True when collision occurs
    result = check_collision(ball.rect, paddle.rect)
    assert result is True


def test_collision_detection_no_collision():
    """Test collision detection when no collision occurs."""
    # Test with mock objects
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=False)
    
    paddle = Mock()
    paddle.rect = Mock()
    
    # Should return False when no collision
    result = check_collision(ball.rect, paddle.rect)
    assert result is False


def test_game_components_exist():
    """Test that all required game components exist."""
    game = Game()
    
    # Check that all expected components are present
    assert hasattr(game, 'ball')
    assert hasattr(game, 'paddle')
    assert hasattr(game, 'bricks')
    assert hasattr(game, 'score')
    
    # Check that components are of correct types
    from brick_breaker.ball import Ball
    from brick_breaker.paddle import Paddle
    from brick_breaker.brick import Brick
    from brick_breaker.score import Score
    
    assert isinstance(game.ball, Ball)
    assert isinstance(game.paddle, Paddle)
    assert isinstance(game.bricks, list)
    assert isinstance(game.score, Score)
    
    # Check that bricks are Brick instances
    if game.bricks:
        assert isinstance(game.bricks[0], Brick)
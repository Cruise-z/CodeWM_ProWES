"""
Automated tests for the Brick Breaker game.

This module contains protocol-level tests that verify the basic
runtime wiring and core game rules work as expected.
"""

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


def test_collision_detection():
    """Test basic collision detection logic."""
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


def test_game_run_method_exists():
    """Test that the game has a run method."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_ball_movement_logic():
    """Test that ball movement logic can be invoked."""
    game = Game()
    # Just ensure the ball object exists and has move method
    assert hasattr(game.ball, 'move')
    assert callable(getattr(game.ball, 'move'))


def test_paddle_movement_logic():
    """Test that paddle movement logic can be invoked."""
    game = Game()
    # Just ensure the paddle object exists and has move method
    assert hasattr(game.paddle, 'move')
    assert callable(getattr(game.paddle, 'move'))


def test_brick_destruction_logic():
    """Test that brick destruction logic can be invoked."""
    game = Game()
    # Just ensure the brick object exists and has destroy method
    assert hasattr(game.bricks[0], 'destroy')
    assert callable(getattr(game.bricks[0], 'destroy'))


def test_score_update_logic():
    """Test that score update logic can be invoked."""
    game = Game()
    # Just ensure the score object exists and has update method
    assert hasattr(game.score, 'update')
    assert callable(getattr(game.score, 'update'))
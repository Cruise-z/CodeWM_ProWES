"""Automated tests for the brick breaker game protocol compliance."""

import pytest
from unittest.mock import Mock, patch

from brick_breaker.game import Game
from brick_breaker.collision import check_collision


def test_game_initialization():
    """Test that the game initializes correctly."""
    game = Game()
    
    assert game is not None
    assert hasattr(game, 'ball')
    assert hasattr(game, 'paddle')
    assert hasattr(game, 'bricks')
    assert hasattr(game, 'score')


def test_game_run_method_exists():
    """Test that the game has a run method."""
    game = Game()
    
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create mock objects for testing
    ball_mock = Mock()
    ball_mock.x = 100
    ball_mock.y = 100
    ball_mock.radius = 10
    
    brick_mock = Mock()
    brick_mock.x = 100
    brick_mock.y = 100
    brick_mock.width = 50
    brick_mock.height = 20
    
    # Test collision
    result = check_collision(ball_mock, brick_mock)
    assert result is True


def test_game_orchestration():
    """Test basic game orchestration elements."""
    # Test that we can create a game instance
    game = Game()
    
    # Test that game has expected components
    assert game.ball is not None
    assert game.paddle is not None
    assert game.bricks is not None
    assert game.score is not None
    
    # Test that game methods exist
    assert hasattr(game, 'run')
    assert hasattr(game, 'update')
    assert hasattr(game, 'render')
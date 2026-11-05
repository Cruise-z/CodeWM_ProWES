"""Automated tests for the brick breaker game protocol compliance."""

import sys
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


def test_collision_detection_function_exists():
    """Test that collision detection function exists."""
    # Should have a collision detection function
    assert hasattr(check_collision, '__call__')


def test_runtime_wiring_basic():
    """Test basic runtime wiring by importing and instantiating game."""
    # Import and instantiate game - this should not raise exceptions
    game = Game()
    
    # Basic sanity checks
    assert isinstance(game, Game)
    assert hasattr(game, 'ball')
    assert hasattr(game, 'paddle')
    assert hasattr(game, 'bricks')
    assert hasattr(game, 'score')


def test_collision_logic_simple():
    """Test a simple collision scenario."""
    # Create mock objects for testing collision logic
    ball_mock = Mock()
    ball_mock.rect = Mock()
    ball_mock.rect.colliderect = Mock(return_value=True)
    
    brick_mock = Mock()
    brick_mock.rect = Mock()
    
    # Test collision detection
    result = check_collision(ball_mock, brick_mock)
    assert result is True
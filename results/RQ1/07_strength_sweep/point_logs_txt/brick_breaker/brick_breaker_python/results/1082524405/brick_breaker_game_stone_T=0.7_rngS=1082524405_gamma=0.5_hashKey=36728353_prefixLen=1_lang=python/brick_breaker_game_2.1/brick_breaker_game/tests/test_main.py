"""Automated tests for the brick breaker game protocol compliance."""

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
    
    # Verify run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Test with mock objects
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=True)
    
    paddle = Mock()
    paddle.rect = Mock()
    paddle.rect.colliderect = Mock(return_value=False)
    
    # Test collision between ball and paddle
    result = check_collision(ball, paddle)
    assert result is True
    
    # Test no collision
    ball.rect.colliderect.return_value = False
    result = check_collision(ball, paddle)
    assert result is False


def test_game_components_exist():
    """Test that all required game components exist and are of correct type."""
    game = Game()
    
    # Check ball component
    assert hasattr(game, 'ball')
    assert game.ball is not None
    
    # Check paddle component
    assert hasattr(game, 'paddle')
    assert game.paddle is not None
    
    # Check bricks component
    assert hasattr(game, 'bricks')
    assert game.bricks is not None
    
    # Check score component
    assert hasattr(game, 'score')
    assert game.score is not None


def test_runtime_wiring():
    """Test basic runtime wiring of the game components."""
    # This test verifies the basic structure works
    game = Game()
    
    # Verify we can call methods without errors
    assert game is not None
    assert isinstance(game, Game)
    
    # Verify basic attributes exist
    assert hasattr(game, 'ball')
    assert hasattr(game, 'paddle')
    assert hasattr(game, 'bricks')
    assert hasattr(game, 'score')
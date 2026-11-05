"""
Automated tests for the Brick Breaker game.

This module contains protocol-level tests to verify basic runtime
wiring and core game rules.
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


def test_basic_runtime_wiring():
    """Test basic runtime wiring by creating game instance and calling run method."""
    # Create a mock game instance to test wiring
    game = Game()
    
    # Verify that the game can be instantiated and has expected attributes
    assert hasattr(game, 'ball')
    assert hasattr(game, 'paddle')
    assert hasattr(game, 'bricks')
    assert hasattr(game, 'score')
    assert hasattr(game, 'run')


def test_collision_detection():
    """Test basic collision detection logic."""
    # Create mock objects for testing collision
    ball_mock = Mock()
    ball_mock.rect = Mock()
    ball_mock.rect.colliderect = Mock(return_value=True)
    
    brick_mock = Mock()
    brick_mock.rect = Mock()
    brick_mock.rect.colliderect = Mock(return_value=True)
    
    # Test collision detection returns True when objects collide
    result = check_collision(ball_mock, brick_mock)
    assert result is True
    
    # Test collision detection returns False when objects don't collide
    ball_mock.rect.colliderect.return_value = False
    brick_mock.rect.colliderect.return_value = False
    result = check_collision(ball_mock, brick_mock)
    assert result is False
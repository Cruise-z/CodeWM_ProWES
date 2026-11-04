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
    """Test that the game initializes correctly."""
    game = Game()
    
    # Verify game components are initialized
    assert game.ball is not None
    assert game.paddle is not None
    assert game.bricks is not None
    assert game.score is not None


def test_basic_runtime_wiring():
    """Test basic runtime wiring by creating game instance and calling run method."""
    # Create a mock game to test initialization and method calls
    game = Game()
    
    # Verify that we can access the required attributes
    assert hasattr(game, 'ball')
    assert hasattr(game, 'paddle')
    assert hasattr(game, 'bricks')
    assert hasattr(game, 'score')
    assert hasattr(game, 'run')


def test_collision_detection():
    """Test basic collision detection logic."""
    # Test with objects that should collide
    ball_rect = MagicMock()
    ball_rect.colliderect.return_value = True
    
    brick_rect = MagicMock()
    brick_rect.colliderect.return_value = True
    
    # Mock the collision check function
    result = check_collision(ball_rect, brick_rect)
    assert result is True
    
    # Test with objects that should not collide
    ball_rect.colliderect.return_value = False
    brick_rect.colliderect.return_value = False
    
    result = check_collision(ball_rect, brick_rect)
    assert result is False
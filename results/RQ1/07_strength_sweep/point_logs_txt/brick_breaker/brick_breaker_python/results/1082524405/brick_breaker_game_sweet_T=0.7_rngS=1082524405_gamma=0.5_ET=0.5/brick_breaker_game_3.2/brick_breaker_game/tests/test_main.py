"""
Automated tests for the Brick Breaker game.

This module contains protocol-level tests that verify:
1. Basic runtime wiring
2. One small core rule (collision detection)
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


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    # Create mock objects for testing collision logic
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=True)
    
    brick = Mock()
    brick.rect = Mock()
    
    # Test that collision is detected when rectangles overlap
    result = check_collision(ball.rect, brick.rect)
    assert result is True
    
    # Test that collision is not detected when rectangles don't overlap
    ball.rect.colliderect.return_value = False
    result = check_collision(ball.rect, brick.rect)
    assert result is False


def test_game_run_method_exists():
    """Test that the game has a run method."""
    game = Game()
    
    # Verify that run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_game_components_exist():
    """Test that all required game components exist."""
    game = Game()
    
    # Verify all expected components are present
    assert hasattr(game, 'ball')
    assert hasattr(game, 'paddle')
    assert hasattr(game, 'bricks')
    assert hasattr(game, 'score')
"""
Automated tests for the brick breaker game.

This module contains protocol-level tests to verify basic runtime wiring
and core game rules like collision detection.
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


def test_game_run_method_exists():
    """Test that the game has a run method."""
    game = Game()
    
    # Should have a run method
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    # Create mock objects for testing collision
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=True)
    
    brick = Mock()
    brick.rect = Mock()
    
    # Test that collision is detected
    result = check_collision(ball, brick)
    assert result is True
    
    # Test that no collision occurs when rectangles don't overlap
    ball.rect.colliderect.return_value = False
    result = check_collision(ball, brick)
    assert result is False


def test_collision_detection_with_mocked_rects():
    """Test collision detection with more detailed rectangle mocking."""
    # Create mock objects with specific rectangle positions
    ball = Mock()
    ball.rect = Mock()
    ball.rect.x = 10
    ball.rect.y = 10
    ball.rect.width = 10
    ball.rect.height = 10
    
    brick = Mock()
    brick.rect = Mock()
    brick.rect.x = 15
    brick.rect.y = 15
    brick.rect.width = 10
    brick.rect.height = 10
    
    # Rectangles overlap, so collision should occur
    ball.rect.colliderect.return_value = True
    result = check_collision(ball, brick)
    assert result is True
    
    # Move brick so no longer overlapping
    brick.rect.x = 30
    brick.rect.y = 30
    ball.rect.colliderect.return_value = False
    result = check_collision(ball, brick)
    assert result is False


def test_game_components_exist():
    """Test that all expected components exist in the game."""
    game = Game()
    
    # Verify all required components are present
    assert hasattr(game, 'ball')
    assert hasattr(game, 'paddle')
    assert hasattr(game, 'bricks')
    assert hasattr(game, 'score')
    
    # Verify they are of correct types (or at least not None)
    assert game.ball is not None
    assert game.paddle is not None
    assert game.bricks is not None
    assert game.score is not None
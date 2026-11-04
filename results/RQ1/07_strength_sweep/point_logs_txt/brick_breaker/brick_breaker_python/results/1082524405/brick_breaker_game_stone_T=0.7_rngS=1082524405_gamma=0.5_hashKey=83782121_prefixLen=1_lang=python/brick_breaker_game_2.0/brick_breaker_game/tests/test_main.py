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
    
    # The run method should exist and be callable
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
    brick.rect.colliderect = Mock(return_value=True)
    
    # Test that collision is detected
    result = check_collision(ball, brick)
    assert result is True


def test_collision_detection_no_collision():
    """Test collision detection when no collision occurs."""
    # Create mock objects for testing collision
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=False)
    
    brick = Mock()
    brick.rect = Mock()
    brick.rect.colliderect = Mock(return_value=False)
    
    # Test that no collision is detected
    result = check_collision(ball, brick)
    assert result is False


def test_game_integration_runtime_wiring():
    """Test basic runtime wiring of the game components."""
    # This test ensures that the main game components can be instantiated
    # and that they work together without immediate errors
    
    # Create game instance
    game = Game()
    
    # Verify all expected attributes exist
    assert hasattr(game, 'ball')
    assert hasattr(game, 'paddle')
    assert hasattr(game, 'bricks')
    assert hasattr(game, 'score')
    
    # Verify methods exist
    assert hasattr(game, 'run')
    assert hasattr(game, 'update')
    assert hasattr(game, 'draw')
    
    # Verify basic data types
    assert isinstance(game.bricks, list)
    assert hasattr(game.score, 'value')


def test_game_ball_paddle_bricks_existence():
    """Test that core game entities exist and are properly initialized."""
    game = Game()
    
    # Check ball exists and has expected properties
    assert game.ball is not None
    assert hasattr(game.ball, 'rect')
    assert hasattr(game.ball, 'move')
    
    # Check paddle exists and has expected properties
    assert game.paddle is not None
    assert hasattr(game.paddle, 'rect')
    assert hasattr(game.paddle, 'move')
    
    # Check bricks exist and are a list
    assert game.bricks is not None
    assert isinstance(game.bricks, list)
    
    # Check score exists and has expected properties
    assert game.score is not None
    assert hasattr(game.score, 'value')
    assert hasattr(game.score, 'update')
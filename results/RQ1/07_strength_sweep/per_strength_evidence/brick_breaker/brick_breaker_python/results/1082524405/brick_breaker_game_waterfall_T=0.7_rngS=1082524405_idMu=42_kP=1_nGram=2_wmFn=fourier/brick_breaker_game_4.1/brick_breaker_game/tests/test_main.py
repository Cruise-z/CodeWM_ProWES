"""
Automated tests for the brick breaker game.

This module contains protocol-level tests to ensure the basic runtime
wiring and core game rules work correctly.
"""

import pytest
from unittest.mock import Mock, patch

from brick_breaker.game import Game
from brick_breaker.collision import check_collision


def test_game_initialization():
    """Test that the Game object can be initialized successfully."""
    game = Game()
    
    # Verify basic attributes are set
    assert game.ball is not None
    assert game.paddle is not None
    assert game.bricks is not None
    assert game.score is not None


def test_collision_detection():
    """Test basic collision detection logic."""
    # Create mock objects for testing
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=True)
    
    brick = Mock()
    brick.rect = Mock()
    
    # Test that collision is detected
    result = check_collision(ball.rect, brick.rect)
    assert result is True
    
    # Test that no collision occurs when rectangles don't intersect
    ball.rect.colliderect.return_value = False
    result = check_collision(ball.rect, brick.rect)
    assert result is False


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    
    # Check that run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_import_structure():
    """Test that all necessary modules can be imported correctly."""
    # Test importing the main game module
    from brick_breaker.game import Game
    from brick_breaker.ball import Ball
    from brick_breaker.paddle import Paddle
    from brick_breaker.brick import Brick
    from brick_breaker.collision import check_collision
    from brick_breaker.score import Score
    
    # Verify that we can create instances of each class
    ball = Ball()
    paddle = Paddle()
    brick = Brick(0, 0, 10, 10)
    score = Score()
    
    # Verify basic functionality
    assert ball is not None
    assert paddle is not None
    assert brick is not None
    assert score is not None
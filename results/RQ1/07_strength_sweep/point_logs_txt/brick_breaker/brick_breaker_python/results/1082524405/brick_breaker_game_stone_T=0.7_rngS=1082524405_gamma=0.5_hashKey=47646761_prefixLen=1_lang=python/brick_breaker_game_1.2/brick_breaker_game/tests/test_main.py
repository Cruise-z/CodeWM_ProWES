"""
Automated tests for the Brick Breaker game.

This module contains protocol-level tests to verify the basic
runtime wiring and core game rules.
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
    
    # Verify run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    # Create mock objects for testing
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=True)
    
    paddle = Mock()
    paddle.rect = Mock()
    
    # Test that collision check works
    result = check_collision(ball, paddle)
    assert result is True


def test_collision_detection_no_collision():
    """Test collision detection when no collision occurs."""
    # Create mock objects for testing
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=False)
    
    paddle = Mock()
    paddle.rect = Mock()
    
    # Test that collision check returns False when no collision
    result = check_collision(ball, paddle)
    assert result is False


def test_game_runtime_wiring():
    """Test basic runtime wiring of the game components."""
    # This test ensures that all core components can be imported and instantiated
    from brick_breaker.ball import Ball
    from brick_breaker.paddle import Paddle
    from brick_breaker.brick import Brick
    from brick_breaker.score import Score
    
    # Create instances of all core components
    ball = Ball(100, 100)
    paddle = Paddle(200, 300)
    brick = Brick(150, 200, 50, 20)
    score = Score()
    
    # Verify all components were created successfully
    assert isinstance(ball, Ball)
    assert isinstance(paddle, Paddle)
    assert isinstance(brick, Brick)
    assert isinstance(score, Score)
    
    # Verify basic properties
    assert ball.x == 100
    assert ball.y == 100
    assert paddle.x == 200
    assert paddle.y == 300
    assert brick.x == 150
    assert brick.y == 200
    assert brick.width == 50
    assert brick.height == 20
    assert score.points == 0
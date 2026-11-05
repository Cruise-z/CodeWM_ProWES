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
    
    # Should have a run method
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    # Create mock objects for testing
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=True)
    
    brick = Mock()
    brick.rect = Mock()
    brick.rect.colliderect = Mock(return_value=True)
    
    # Test collision detection
    result = check_collision(ball, brick)
    assert result is True


def test_collision_detection_no_collision():
    """Test collision detection when no collision occurs."""
    # Create mock objects for testing
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=False)
    
    brick = Mock()
    brick.rect = Mock()
    brick.rect.colliderect = Mock(return_value=False)
    
    # Test collision detection
    result = check_collision(ball, brick)
    assert result is False


def test_score_update():
    """Test that score updates correctly."""
    from brick_breaker.score import Score
    
    score = Score()
    initial_score = score.value
    
    # Update score
    score.update(10)
    
    # Verify score increased
    assert score.value == initial_score + 10


def test_bricks_destroy():
    """Test that bricks can be destroyed."""
    from brick_breaker.brick import Brick
    
    brick = Brick(0, 0, 50, 20)
    
    # Verify brick exists
    assert brick.is_active is True
    
    # Destroy brick
    brick.destroy()
    
    # Verify brick is destroyed
    assert brick.is_active is False


def test_paddle_movement_bounds():
    """Test that paddle respects movement bounds."""
    from brick_breaker.paddle import Paddle
    
    paddle = Paddle(100, 300, 80, 10)
    
    # Move paddle to the left edge
    paddle.move(-100)
    assert paddle.rect.left >= 0
    
    # Move paddle to the right edge
    paddle.move(1000)
    assert paddle.rect.right <= 800  # Assuming screen width is 800


def test_ball_bounce_behavior():
    """Test that ball bounces correctly."""
    from brick_breaker.ball import Ball
    
    ball = Ball(400, 300, 10, 10)
    
    # Verify initial state
    assert ball.dx != 0
    assert ball.dy != 0
    
    # Simulate bouncing (this would normally be handled by game loop)
    original_dx = ball.dx
    original_dy = ball.dy
    
    # Change direction
    ball.bounce("horizontal")
    assert ball.dx == -original_dx
    assert ball.dy == original_dy
    
    ball.bounce("vertical")
    assert ball.dx == -original_dx
    assert ball.dy == -original_dy
"""
Automated tests for the Brick Breaker game.

This module contains protocol-level tests to verify basic runtime
wiring and core game rules such as collision detection.
"""

import pytest
from unittest.mock import Mock

from brick_breaker.game import Game
from brick_breaker.collision import check_collision
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.score import Score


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
    # Create test objects
    ball = Ball(100, 100)
    paddle = Paddle(90, 300)
    
    # Test collision when ball is within paddle bounds
    ball.x, ball.y = 95, 305
    assert check_collision(ball, paddle) is True
    
    # Test no collision when ball is outside paddle bounds
    ball.x, ball.y = 150, 350
    assert check_collision(ball, paddle) is False


def test_ball_paddle_collision():
    """Test ball-paddle collision behavior."""
    # Setup
    ball = Ball(100, 300)
    paddle = Paddle(90, 300)
    
    # Move ball towards paddle
    ball.x, ball.y = 95, 305
    ball.dx, ball.dy = 2, 2
    
    # Check initial collision
    assert check_collision(ball, paddle) is True
    
    # Simulate bounce - y direction should reverse
    original_dy = ball.dy
    ball.bounce(paddle)
    assert ball.dy != original_dy


def test_brick_destruction():
    """Test brick destruction functionality."""
    brick = Brick(100, 100, 50, 20)
    
    # Brick should initially be alive
    assert brick.alive is True
    
    # Destroy the brick
    brick.destroy()
    
    # Brick should now be dead
    assert brick.alive is False


def test_score_update():
    """Test score updating functionality."""
    score = Score()
    
    # Initial score should be zero
    assert score.value == 0
    
    # Update score
    score.update(10)
    
    # Score should have increased
    assert score.value == 10


def test_game_run_method_exists():
    """Test that the game has a run method."""
    game = Game()
    
    # Should have run method
    assert hasattr(game, 'run')
    
    # Method should be callable
    assert callable(getattr(game, 'run'))
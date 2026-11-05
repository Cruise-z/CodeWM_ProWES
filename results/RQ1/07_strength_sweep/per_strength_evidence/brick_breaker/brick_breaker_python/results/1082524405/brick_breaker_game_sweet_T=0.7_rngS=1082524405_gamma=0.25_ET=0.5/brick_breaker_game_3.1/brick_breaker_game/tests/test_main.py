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
    ball.x, ball.y = 100, 300  # Ball at paddle level
    assert check_collision(ball, paddle) is True
    
    # Test no collision when ball is outside paddle bounds
    ball.x, ball.y = 150, 350  # Ball below paddle
    assert check_collision(ball, paddle) is False


def test_ball_paddle_collision():
    """Test ball-paddle collision handling."""
    # Setup
    ball = Ball(100, 300)
    paddle = Paddle(90, 300)
    
    # Simulate collision
    ball.dx = 5
    ball.dy = 5
    
    # Check that collision changes ball direction
    original_dx, original_dy = ball.dx, ball.dy
    collision_result = check_collision(ball, paddle)
    
    # Verify collision was detected
    assert collision_result is True
    
    # Verify ball direction changed (simple check)
    assert ball.dy < 0  # Should bounce upward


def test_brick_destruction():
    """Test brick destruction logic."""
    brick = Brick(50, 50)
    
    # Verify brick starts as alive
    assert brick.alive is True
    
    # Destroy brick
    brick.destroy()
    
    # Verify brick is now destroyed
    assert brick.alive is False


def test_score_update():
    """Test score update functionality."""
    score = Score()
    
    # Verify initial score
    assert score.value == 0
    
    # Update score
    score.update(10)
    
    # Verify score increased
    assert score.value == 10


def test_game_run_method_exists():
    """Test that the game has a run method."""
    game = Game()
    
    # Verify run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))
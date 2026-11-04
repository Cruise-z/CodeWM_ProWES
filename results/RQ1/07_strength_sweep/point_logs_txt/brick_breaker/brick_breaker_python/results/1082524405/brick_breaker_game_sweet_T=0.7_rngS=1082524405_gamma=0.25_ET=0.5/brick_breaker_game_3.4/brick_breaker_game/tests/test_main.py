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
    ball.vx = 5
    ball.vy = 5
    
    # Check that collision changes ball direction
    original_vx, original_vy = ball.vx, ball.vy
    collision_result = check_collision(ball, paddle)
    
    # Verify collision was detected
    assert collision_result is True
    
    # Verify ball direction changed (simple check)
    assert ball.vy < 0  # Should bounce upward


def test_score_update():
    """Test score updating functionality."""
    score = Score()
    
    # Initial score should be zero
    assert score.value == 0
    
    # Update score
    score.update(10)
    assert score.value == 10
    
    # Update again
    score.update(5)
    assert score.value == 15


def test_brick_destruction():
    """Test brick destruction functionality."""
    brick = Brick(100, 100, 50, 20)
    
    # Brick should initially be alive
    assert brick.alive is True
    
    # Destroy brick
    brick.destroy()
    
    # Brick should now be destroyed
    assert brick.alive is False


def test_game_run_method_exists():
    """Test that the game has a run method."""
    game = Game()
    
    # Should have run method
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_module_imports():
    """Test that all required modules can be imported."""
    # These imports should not raise ImportError
    from brick_breaker.game import Game
    from brick_breaker.ball import Ball
    from brick_breaker.paddle import Paddle
    from brick_breaker.brick import Brick
    from brick_breaker.collision import check_collision
    from brick_breaker.score import Score
    
    # Verify we can create instances
    ball = Ball(0, 0)
    paddle = Paddle(0, 0)
    brick = Brick(0, 0, 10, 10)
    score = Score()
    
    assert isinstance(ball, Ball)
    assert isinstance(paddle, Paddle)
    assert isinstance(brick, Brick)
    assert isinstance(score, Score)
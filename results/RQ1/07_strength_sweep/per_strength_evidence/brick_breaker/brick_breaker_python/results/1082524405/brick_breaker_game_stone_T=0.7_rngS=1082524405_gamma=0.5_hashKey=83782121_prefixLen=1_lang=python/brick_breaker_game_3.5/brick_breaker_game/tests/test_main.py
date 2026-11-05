"""
Unit tests for the Brick Breaker game.

This module contains tests for the core game functionality,
ensuring proper initialization, runtime wiring, and basic game rules.
"""

import pytest
from unittest.mock import MagicMock

from brick_breaker.game import Game
from brick_breaker.collision import check_collision


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    game = Game()
    
    # Verify game components are initialized
    assert game.ball is not None
    assert game.paddle is not None
    assert game.bricks is not None
    assert game.score is not None


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    
    # Verify run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    # Create mock objects for testing
    ball = MagicMock()
    ball.x = 100
    ball.y = 100
    ball.radius = 10
    
    brick = MagicMock()
    brick.x = 100
    brick.y = 100
    brick.width = 50
    brick.height = 20
    
    # Test collision
    result = check_collision(ball, brick)
    assert result is True


def test_collision_detection_no_collision():
    """Test collision detection when objects don't collide."""
    # Create mock objects for testing
    ball = MagicMock()
    ball.x = 100
    ball.y = 100
    ball.radius = 10
    
    brick = MagicMock()
    brick.x = 200
    brick.y = 200
    brick.width = 50
    brick.height = 20
    
    # Test no collision
    result = check_collision(ball, brick)
    assert result is False


def test_ball_movement():
    """Test that ball movement logic works."""
    from brick_breaker.ball import Ball
    
    ball = Ball(100, 100)
    
    # Store initial position
    initial_x = ball.x
    initial_y = ball.y
    
    # Move the ball
    ball.move()
    
    # Verify position changed
    assert ball.x != initial_x or ball.y != initial_y


def test_paddle_movement():
    """Test that paddle movement logic works."""
    from brick_breaker.paddle import Paddle
    
    paddle = Paddle(100, 100)
    
    # Store initial position
    initial_x = paddle.x
    
    # Move the paddle right
    paddle.move("right")
    
    # Verify position changed
    assert paddle.x > initial_x


def test_brick_destruction():
    """Test that brick destruction logic works."""
    from brick_breaker.brick import Brick
    
    brick = Brick(100, 100, 50, 20)
    
    # Verify brick is initially alive
    assert brick.alive is True
    
    # Destroy the brick
    brick.destroy()
    
    # Verify brick is now destroyed
    assert brick.alive is False


def test_score_update():
    """Test that score updating logic works."""
    from brick_breaker.score import Score
    
    score = Score()
    
    # Store initial score
    initial_score = score.value
    
    # Update score
    score.update(10)
    
    # Verify score increased
    assert score.value == initial_score + 10
"""
Automated tests for the brick breaker game.

This module contains protocol-level tests that verify basic runtime
wiring and core game rules without requiring a display.
"""

import pytest
from unittest.mock import Mock, patch

from brick_breaker.game import Game
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import check_collision
from brick_breaker.score import Score


def test_game_initialization():
    """Test that the Game class can be instantiated without errors."""
    game = Game()
    assert game is not None
    assert hasattr(game, 'ball')
    assert hasattr(game, 'paddle')
    assert hasattr(game, 'bricks')
    assert hasattr(game, 'score')


def test_ball_movement():
    """Test basic ball movement functionality."""
    ball = Ball(100, 100)
    initial_x, initial_y = ball.x, ball.y
    
    # Move the ball
    ball.move()
    
    # Check that position has changed
    assert ball.x != initial_x or ball.y != initial_y


def test_paddle_movement():
    """Test basic paddle movement functionality."""
    paddle = Paddle(100, 500)
    initial_x = paddle.x
    
    # Move the paddle
    paddle.move(10)
    
    # Check that position has changed
    assert paddle.x != initial_x


def test_brick_destruction():
    """Test brick destruction functionality."""
    brick = Brick(100, 100, 50, 20)
    assert brick.is_active is True
    
    # Destroy the brick
    brick.destroy()
    
    # Check that brick is no longer active
    assert brick.is_active is False


def test_collision_detection():
    """Test basic collision detection logic."""
    ball = Ball(100, 100)
    paddle = Paddle(90, 500)
    
    # Test collision with paddle
    collision = check_collision(ball, paddle)
    assert collision is True


def test_score_update():
    """Test score update functionality."""
    score = Score()
    initial_score = score.points
    
    # Update score
    score.update(10)
    
    # Check that score has increased
    assert score.points == initial_score + 10


def test_game_run_method_exists():
    """Test that the Game.run method exists and is callable."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_runtime_wiring():
    """Test basic runtime wiring - ensure all components can be created and linked."""
    # Create all components
    ball = Ball(100, 100)
    paddle = Paddle(100, 500)
    brick = Brick(100, 100, 50, 20)
    score = Score()
    
    # Verify all components exist
    assert ball is not None
    assert paddle is not None
    assert brick is not None
    assert score is not None
    
    # Verify that we can create a game with these components
    game = Game()
    assert game.ball is not None
    assert game.paddle is not None
    assert len(game.bricks) > 0
    assert game.score is not None
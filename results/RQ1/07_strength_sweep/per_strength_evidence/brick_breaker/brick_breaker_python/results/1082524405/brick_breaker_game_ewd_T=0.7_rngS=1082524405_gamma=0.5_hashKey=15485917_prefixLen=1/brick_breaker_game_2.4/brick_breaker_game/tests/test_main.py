"""
Automated tests for the brick breaker game.

This module contains protocol-level tests to ensure the basic runtime
wiring and core game rules function correctly.
"""

import pytest
from unittest.mock import Mock, patch

from brick_breaker.game import Game
from brick_breaker.collision import check_collision
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.score import Score


def test_game_initialization():
    """Test that the game initializes correctly."""
    game = Game()
    
    assert game is not None
    assert hasattr(game, 'ball')
    assert hasattr(game, 'paddle')
    assert hasattr(game, 'bricks')
    assert hasattr(game, 'score')


def test_basic_runtime_wiring():
    """Test basic runtime wiring by ensuring the game can be instantiated and run."""
    # This test ensures that the basic wiring works without errors
    game = Game()
    
    # Verify all expected components are present
    assert isinstance(game.ball, Ball)
    assert isinstance(game.paddle, Paddle)
    assert isinstance(game.bricks, list)
    assert isinstance(game.score, Score)
    
    # Verify that the bricks are properly initialized
    assert len(game.bricks) > 0
    assert all(isinstance(brick, Brick) for brick in game.bricks)


def test_collision_detection():
    """Test basic collision detection logic."""
    # Create mock objects to test collision logic
    ball = Ball(100, 100, 5, 5)
    paddle = Paddle(90, 200, 100, 20)
    
    # Test collision between ball and paddle
    collision = check_collision(ball, paddle)
    assert collision is True
    
    # Test no collision when ball is far from paddle
    ball_far = Ball(100, 300, 5, 5)
    collision = check_collision(ball_far, paddle)
    assert collision is False


def test_score_update():
    """Test score update functionality."""
    score = Score()
    
    # Initial score should be zero
    assert score.value == 0
    
    # Update score
    score.update(10)
    assert score.value == 10
    
    # Update again
    score.update(5)
    assert score.value == 15


def test_ball_movement():
    """Test basic ball movement logic."""
    ball = Ball(100, 100, 5, 5)
    
    # Store initial position
    initial_x, initial_y = ball.x, ball.y
    
    # Move the ball
    ball.move()
    
    # Check that position has changed
    assert ball.x != initial_x
    assert ball.y != initial_y


def test_paddle_movement():
    """Test basic paddle movement logic."""
    paddle = Paddle(100, 200, 100, 20)
    
    # Store initial position
    initial_x = paddle.x
    
    # Move the paddle
    paddle.move(10)
    
    # Check that position has changed
    assert paddle.x != initial_x


def test_brick_destruction():
    """Test brick destruction logic."""
    brick = Brick(100, 100, 50, 20)
    
    # Initially brick should be alive
    assert brick.alive is True
    
    # Destroy the brick
    brick.destroy()
    
    # Check that brick is now destroyed
    assert brick.alive is False
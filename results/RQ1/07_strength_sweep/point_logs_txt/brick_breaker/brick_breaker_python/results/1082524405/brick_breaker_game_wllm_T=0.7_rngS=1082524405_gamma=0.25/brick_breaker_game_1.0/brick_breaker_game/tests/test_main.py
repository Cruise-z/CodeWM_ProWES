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
    """Test that the Game object can be initialized without errors."""
    game = Game()
    assert game is not None
    assert hasattr(game, 'ball')
    assert hasattr(game, 'paddle')
    assert hasattr(game, 'bricks')
    assert hasattr(game, 'score')


def test_basic_runtime_wiring():
    """Test basic runtime wiring by creating game components."""
    # Test that we can create all core components
    ball = Ball(100, 100)
    paddle = Paddle(200, 300)
    brick = Brick(150, 150, 50, 20)
    score = Score()

    assert ball is not None
    assert paddle is not None
    assert brick is not None
    assert score is not None


def test_collision_detection():
    """Test the collision detection logic with a simple case."""
    # Create a ball at position (50, 50) with velocity (5, 5)
    ball = Ball(50, 50)
    ball.velocity_x = 5
    ball.velocity_y = 5
    
    # Create a brick at position (60, 60) with size (20, 10)
    brick = Brick(60, 60, 20, 10)
    
    # Check if collision occurs
    collision = check_collision(ball, brick)
    
    # Since ball is at (50, 50) and brick at (60, 60), they should collide
    assert collision is True


def test_ball_movement():
    """Test basic ball movement functionality."""
    ball = Ball(100, 100)
    initial_x = ball.x
    initial_y = ball.y
    
    # Move the ball
    ball.move()
    
    # Check that position has changed
    assert ball.x != initial_x or ball.y != initial_y


def test_paddle_movement():
    """Test basic paddle movement functionality."""
    paddle = Paddle(100, 300)
    initial_x = paddle.x
    
    # Move the paddle right
    paddle.move(10, 0)
    
    # Check that x position has changed
    assert paddle.x != initial_x


def test_brick_destruction():
    """Test brick destruction logic."""
    brick = Brick(100, 100, 50, 20)
    
    # Initially brick should exist
    assert brick.exists is True
    
    # Destroy the brick
    brick.destroy()
    
    # Brick should no longer exist
    assert brick.exists is False


def test_score_update():
    """Test score update functionality."""
    score = Score()
    initial_score = score.value
    
    # Update score
    score.update(10)
    
    # Score should have increased
    assert score.value == initial_score + 10
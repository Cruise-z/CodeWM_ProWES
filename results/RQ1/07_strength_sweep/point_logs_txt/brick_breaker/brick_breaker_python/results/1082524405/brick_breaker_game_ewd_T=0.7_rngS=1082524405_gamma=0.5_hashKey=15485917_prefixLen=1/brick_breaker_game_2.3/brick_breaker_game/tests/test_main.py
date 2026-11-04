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
    
    # Verify that the game has the expected methods
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection():
    """Test the collision detection logic."""
    # Create mock objects to test collision logic
    ball = Ball(100, 100, 5, 5)
    paddle = Paddle(90, 200, 80, 10)
    
    # Test collision with paddle
    assert check_collision(ball, paddle) is True
    
    # Test no collision with paddle
    ball_no_collision = Ball(100, 150, 5, 5)
    assert check_collision(ball_no_collision, paddle) is False


def test_ball_movement():
    """Test basic ball movement logic."""
    ball = Ball(100, 100, 5, 5)
    
    # Store initial position
    initial_x = ball.x
    initial_y = ball.y
    
    # Move the ball
    ball.move()
    
    # Check that position changed
    assert ball.x != initial_x
    assert ball.y != initial_y


def test_paddle_movement():
    """Test basic paddle movement logic."""
    paddle = Paddle(100, 200, 80, 10)
    
    # Store initial position
    initial_x = paddle.x
    
    # Move the paddle right
    paddle.move(10)
    
    # Check that position changed
    assert paddle.x != initial_x
    assert paddle.x == initial_x + 10


def test_brick_destruction():
    """Test brick destruction logic."""
    brick = Brick(100, 100, 50, 20)
    
    # Initially brick should be alive
    assert brick.is_alive is True
    
    # Destroy the brick
    brick.destroy()
    
    # Check that brick is now destroyed
    assert brick.is_alive is False


def test_score_update():
    """Test score update logic."""
    score = Score()
    
    # Initial score should be zero
    assert score.value == 0
    
    # Update score
    score.update(10)
    
    # Check that score increased
    assert score.value == 10
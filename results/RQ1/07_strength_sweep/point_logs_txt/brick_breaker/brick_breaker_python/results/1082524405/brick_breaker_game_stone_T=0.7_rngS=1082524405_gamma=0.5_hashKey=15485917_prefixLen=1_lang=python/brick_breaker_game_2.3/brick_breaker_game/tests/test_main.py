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
    # This test ensures that the basic wiring works
    game = Game()
    
    # Verify all expected components exist
    assert isinstance(game.ball, Ball)
    assert isinstance(game.paddle, Paddle)
    assert isinstance(game.bricks, list)
    assert isinstance(game.score, Score)
    
    # Verify that the bricks list is properly initialized
    assert len(game.bricks) > 0
    
    # Verify that the initial score is zero
    assert game.score.value == 0


def test_collision_detection():
    """Test the collision detection logic."""
    # Create mock objects for testing
    ball = Ball(100, 100, 5, 5)
    paddle = Paddle(90, 300, 100, 20)
    brick = Brick(100, 100, 50, 20, "red")
    
    # Test collision between ball and paddle
    result = check_collision(ball, paddle)
    assert result is True
    
    # Test no collision when ball is far from paddle
    ball.x = 200
    ball.y = 200
    result = check_collision(ball, paddle)
    assert result is False
    
    # Test collision between ball and brick
    ball.x = 120
    ball.y = 110
    result = check_collision(ball, brick)
    assert result is True
    
    # Test no collision when ball is far from brick
    ball.x = 300
    ball.y = 300
    result = check_collision(ball, brick)
    assert result is False


def test_score_update():
    """Test the score update functionality."""
    score = Score()
    
    # Initial score should be zero
    assert score.value == 0
    
    # Update score
    score.update(10)
    assert score.value == 10
    
    # Update score again
    score.update(5)
    assert score.value == 15


def test_bricks_destruction():
    """Test that bricks can be destroyed."""
    brick = Brick(100, 100, 50, 20, "red")
    
    # Initially brick should be alive
    assert brick.alive is True
    
    # Destroy the brick
    brick.destroy()
    
    # Brick should now be dead
    assert brick.alive is False


def test_paddle_movement_bounds():
    """Test that paddle respects movement bounds."""
    paddle = Paddle(100, 300, 100, 20)
    
    # Move paddle to the left edge
    paddle.move(-150)
    assert paddle.x >= 0
    
    # Move paddle to the right edge
    paddle.x = 700  # Near right edge
    paddle.move(150)
    assert paddle.x <= 800 - paddle.width  # Should not exceed right boundary


def test_ball_movement():
    """Test basic ball movement logic."""
    ball = Ball(100, 100, 5, 5)
    
    # Store initial position
    initial_x = ball.x
    initial_y = ball.y
    
    # Move the ball
    ball.move()
    
    # Position should have changed
    assert ball.x != initial_x
    assert ball.y != initial_y
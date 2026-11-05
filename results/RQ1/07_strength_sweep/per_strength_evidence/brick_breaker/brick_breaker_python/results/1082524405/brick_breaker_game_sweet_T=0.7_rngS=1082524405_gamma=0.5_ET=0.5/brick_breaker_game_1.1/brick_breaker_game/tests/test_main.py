"""
Automated tests for the Brick Breaker game.

This module contains protocol-level tests that verify the basic
runtime wiring and core game rules work correctly.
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
    """Test that the game initializes correctly."""
    game = Game()
    
    assert game is not None
    assert hasattr(game, 'ball')
    assert hasattr(game, 'paddle')
    assert hasattr(game, 'bricks')
    assert hasattr(game, 'score')


def test_ball_movement():
    """Test basic ball movement functionality."""
    ball = Ball(100, 100)
    
    # Store initial position
    initial_x, initial_y = ball.x, ball.y
    
    # Move the ball
    ball.move()
    
    # Verify position changed
    assert ball.x != initial_x or ball.y != initial_y


def test_paddle_movement():
    """Test basic paddle movement functionality."""
    paddle = Paddle(100, 100)
    
    # Store initial position
    initial_x = paddle.x
    
    # Move the paddle
    paddle.move(10)
    
    # Verify position changed
    assert paddle.x != initial_x


def test_brick_destruction():
    """Test brick destruction functionality."""
    brick = Brick(100, 100, 50, 20)
    
    # Verify brick exists initially
    assert brick.exists
    
    # Destroy the brick
    brick.destroy()
    
    # Verify brick is destroyed
    assert not brick.exists


def test_collision_detection():
    """Test basic collision detection logic."""
    # Create a ball and paddle
    ball = Ball(50, 50)
    paddle = Paddle(40, 60)
    
    # Test collision (should happen)
    collision = check_collision(ball, paddle)
    assert collision is True
    
    # Test no collision (should not happen)
    ball.x = 100
    ball.y = 100
    collision = check_collision(ball, paddle)
    assert collision is False


def test_score_update():
    """Test score updating functionality."""
    score = Score()
    
    # Initial score should be zero
    assert score.value == 0
    
    # Update score
    score.update(10)
    
    # Verify score increased
    assert score.value == 10


def test_game_run_method_exists():
    """Test that the game has a run method."""
    game = Game()
    
    # Should have run method
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_runtime_wiring():
    """Test basic runtime wiring of game components."""
    # This test ensures all components can be imported and instantiated
    # as expected by the runtime bootstrap
    
    # Import and instantiate all key components
    ball = Ball(0, 0)
    paddle = Paddle(0, 0)
    brick = Brick(0, 0, 10, 10)
    score = Score()
    
    # Verify they were created successfully
    assert isinstance(ball, Ball)
    assert isinstance(paddle, Paddle)
    assert isinstance(brick, Brick)
    assert isinstance(score, Score)
    
    # Verify the game can be instantiated
    game = Game()
    assert isinstance(game, Game)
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
    
    # Test collision
    collision = check_collision(ball, paddle)
    
    # Verify collision result
    assert isinstance(collision, bool)


def test_score_update():
    """Test score update functionality."""
    score = Score()
    
    # Store initial score
    initial_score = score.value
    
    # Update score
    score.update(10)
    
    # Verify score increased
    assert score.value == initial_score + 10


def test_game_run_method_exists():
    """Test that the game has a run method."""
    game = Game()
    
    # Verify run method exists and is callable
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
    
    # Verify classes are defined
    assert Game is not None
    assert Ball is not None
    assert Paddle is not None
    assert Brick is not None
    assert check_collision is not None
    assert Score is not None
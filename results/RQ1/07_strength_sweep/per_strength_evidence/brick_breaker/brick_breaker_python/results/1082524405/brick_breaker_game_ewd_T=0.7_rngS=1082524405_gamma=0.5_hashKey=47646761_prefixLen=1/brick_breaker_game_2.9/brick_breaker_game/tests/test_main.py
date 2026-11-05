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
    """Test that the Game class can be initialized without errors."""
    game = Game()
    
    # Verify game components are properly initialized
    assert game.ball is not None
    assert isinstance(game.ball, Ball)
    assert game.paddle is not None
    assert isinstance(game.paddle, Paddle)
    assert game.bricks is not None
    assert isinstance(game.bricks, list)
    assert game.score is not None
    assert isinstance(game.score, Score)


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
    paddle = Paddle(100, 500)
    
    # Store initial position
    initial_x = paddle.x
    
    # Move the paddle
    paddle.move(10)
    
    # Verify position changed
    assert paddle.x != initial_x


def test_brick_destruction():
    """Test that bricks can be destroyed."""
    brick = Brick(100, 100, 50, 20)
    
    # Verify brick exists initially
    assert brick.exists is True
    
    # Destroy the brick
    brick.destroy()
    
    # Verify brick is destroyed
    assert brick.exists is False


def test_collision_detection():
    """Test basic collision detection between ball and brick."""
    ball = Ball(100, 100)
    brick = Brick(100, 100, 50, 20)
    
    # Verify collision occurs
    collision = check_collision(ball, brick)
    assert collision is True


def test_score_update():
    """Test that score updates correctly when bricks are destroyed."""
    score = Score()
    
    # Store initial score
    initial_score = score.value
    
    # Update score (simulate brick destruction)
    score.update(10)
    
    # Verify score increased
    assert score.value == initial_score + 10


def test_game_run_method_exists():
    """Test that Game class has a run method."""
    game = Game()
    
    # Verify run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_runtime_wiring():
    """Test that all components can be imported and instantiated together."""
    # Import all components
    from brick_breaker.ball import Ball
    from brick_breaker.paddle import Paddle
    from brick_breaker.brick import Brick
    from brick_breaker.collision import check_collision
    from brick_breaker.score import Score
    
    # Create instances
    ball = Ball(100, 100)
    paddle = Paddle(100, 500)
    brick = Brick(100, 100, 50, 20)
    score = Score()
    
    # Verify all instances are created successfully
    assert isinstance(ball, Ball)
    assert isinstance(paddle, Paddle)
    assert isinstance(brick, Brick)
    assert isinstance(score, Score)
    
    # Verify collision works
    collision = check_collision(ball, brick)
    assert isinstance(collision, bool)
    
    # Verify score updates
    initial_value = score.value
    score.update(5)
    assert score.value == initial_value + 5
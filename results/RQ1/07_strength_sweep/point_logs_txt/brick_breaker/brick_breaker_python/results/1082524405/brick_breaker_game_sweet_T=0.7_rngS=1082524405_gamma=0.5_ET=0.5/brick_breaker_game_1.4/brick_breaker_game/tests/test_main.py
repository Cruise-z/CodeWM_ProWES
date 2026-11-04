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
    
    # Verify game components are initialized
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
    ball = Ball(100, 100, 5, 5)
    
    # Store initial position
    initial_x, initial_y = ball.x, ball.y
    
    # Move the ball
    ball.move()
    
    # Verify position changed
    assert ball.x != initial_x
    assert ball.y != initial_y


def test_paddle_movement():
    """Test basic paddle movement functionality."""
    paddle = Paddle(100, 300, 80, 10)
    
    # Store initial position
    initial_x = paddle.x
    
    # Move the paddle right
    paddle.move(10)
    
    # Verify position changed
    assert paddle.x != initial_x
    assert paddle.x == initial_x + 10


def test_brick_destruction():
    """Test brick destruction functionality."""
    brick = Brick(50, 50, 40, 20)
    
    # Verify brick exists
    assert brick.exists is True
    
    # Destroy the brick
    brick.destroy()
    
    # Verify brick is destroyed
    assert brick.exists is False


def test_collision_detection():
    """Test basic collision detection between ball and brick."""
    ball = Ball(60, 60, 5, 5)
    brick = Brick(50, 50, 40, 20)
    
    # Verify collision occurs
    collision = check_collision(ball, brick)
    assert collision is True


def test_score_update():
    """Test score update functionality."""
    score = Score()
    
    # Store initial score
    initial_score = score.points
    
    # Update score
    score.update(10)
    
    # Verify score increased
    assert score.points == initial_score + 10


def test_game_run_method_exists():
    """Test that the game has a run method."""
    game = Game()
    
    # Verify run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_game_components_exist():
    """Test that all expected components exist in the game."""
    game = Game()
    
    # Verify all expected attributes exist
    assert hasattr(game, 'ball')
    assert hasattr(game, 'paddle')
    assert hasattr(game, 'bricks')
    assert hasattr(game, 'score')
    assert hasattr(game, 'screen')
    assert hasattr(game, 'clock')
    assert hasattr(game, 'running')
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


def test_ball_paddle_collision():
    """Test collision between ball and paddle."""
    # Create a ball at position (100, 290) moving down
    ball = Ball(100, 290)
    ball.velocity_y = 5
    
    # Create a paddle at position (90, 300) with width 100
    paddle = Paddle(90, 300)
    
    # Check if collision occurs
    collision = check_collision(ball, paddle)
    
    # Since ball is at (100, 290) and paddle at (90, 300), they should collide
    assert collision is True


def test_score_update():
    """Test that score updates correctly when a brick is destroyed."""
    score = Score()
    initial_score = score.points
    
    # Simulate destroying a brick worth 10 points
    score.update(10)
    
    assert score.points == initial_score + 10


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))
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
    
    # Verify position changed
    assert ball.x != initial_x or ball.y != initial_y


def test_paddle_movement():
    """Test basic paddle movement functionality."""
    paddle = Paddle(100, 500)
    initial_x = paddle.x
    
    # Move the paddle right
    paddle.move('right')
    
    # Verify position changed
    assert paddle.x > initial_x


def test_brick_destruction():
    """Test brick destruction functionality."""
    brick = Brick(100, 100, 50, 20)
    assert brick.is_active
    
    # Destroy the brick
    brick.destroy()
    
    # Verify brick is no longer active
    assert not brick.is_active


def test_collision_detection():
    """Test collision detection between ball and brick."""
    ball = Ball(100, 100)
    brick = Brick(100, 100, 50, 20)
    
    # Check if collision occurs when ball is at brick position
    collision = check_collision(ball, brick)
    assert collision is True


def test_score_update():
    """Test score updating functionality."""
    score = Score()
    initial_score = score.points
    
    # Update score
    score.update(10)
    
    # Verify score increased
    assert score.points == initial_score + 10


def test_game_run_method_exists():
    """Test that Game has a run method."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_runtime_wiring():
    """Test basic runtime wiring of game components."""
    # Mock pygame to avoid display initialization
    with patch('pygame.init'):
        game = Game()
        
        # Ensure all components are properly initialized
        assert isinstance(game.ball, Ball)
        assert isinstance(game.paddle, Paddle)
        assert isinstance(game.score, Score)
        assert len(game.bricks) > 0
        
        # Verify that the game can be instantiated and has expected attributes
        assert hasattr(game, 'ball')
        assert hasattr(game, 'paddle')
        assert hasattr(game, 'bricks')
        assert hasattr(game, 'score')
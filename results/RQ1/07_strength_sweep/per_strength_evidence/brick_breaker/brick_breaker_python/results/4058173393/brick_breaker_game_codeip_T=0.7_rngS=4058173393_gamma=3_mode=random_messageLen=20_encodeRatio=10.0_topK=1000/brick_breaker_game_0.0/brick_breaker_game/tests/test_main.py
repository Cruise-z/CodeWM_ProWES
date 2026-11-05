"""
Automated tests for the brick breaker game.

This module contains protocol-level tests that verify basic runtime
wiring and core game rules work correctly.
"""

import pytest
from unittest.mock import Mock

from brick_breaker.game import Game
from brick_breaker.collision import check_collision


def test_game_initialization():
    """Test that the game initializes correctly."""
    game = Game()
    
    # Verify game components are initialized
    assert game.ball is not None
    assert game.paddle is not None
    assert game.bricks is not None
    assert game.score is not None


def test_game_run_method_exists():
    """Test that the game has a run method."""
    game = Game()
    
    # Should be callable without errors
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    # Create mock objects for testing collision
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=True)
    
    brick = Mock()
    brick.rect = Mock()
    brick.rect.colliderect = Mock(return_value=True)
    
    # Test collision detection
    result = check_collision(ball, brick)
    assert result is True


def test_collision_detection_no_collision():
    """Test collision detection when no collision occurs."""
    # Create mock objects for testing collision
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=False)
    
    brick = Mock()
    brick.rect = Mock()
    brick.rect.colliderect = Mock(return_value=False)
    
    # Test collision detection
    result = check_collision(ball, brick)
    assert result is False


def test_ball_movement():
    """Test that ball movement logic works."""
    from brick_breaker.ball import Ball
    
    # Create a ball at position (100, 100)
    ball = Ball(100, 100)
    
    # Store initial position
    initial_x, initial_y = ball.rect.x, ball.rect.y
    
    # Move the ball
    ball.move()
    
    # Verify position changed
    assert ball.rect.x != initial_x or ball.rect.y != initial_y


def test_paddle_movement():
    """Test that paddle movement logic works."""
    from brick_breaker.paddle import Paddle
    
    # Create a paddle at position (200, 400)
    paddle = Paddle(200, 400)
    
    # Store initial position
    initial_x, initial_y = paddle.rect.x, paddle.rect.y
    
    # Move the paddle right
    paddle.move(10)
    
    # Verify position changed
    assert paddle.rect.x > initial_x


def test_brick_destruction():
    """Test that brick destruction logic works."""
    from brick_breaker.brick import Brick
    
    # Create a brick
    brick = Brick(100, 100)
    
    # Verify brick exists
    assert brick.rect is not None
    assert brick.alive is True
    
    # Destroy the brick
    brick.destroy()
    
    # Verify brick is destroyed
    assert brick.alive is False


def test_score_update():
    """Test that score updating logic works."""
    from brick_breaker.score import Score
    
    # Create a score object
    score = Score()
    
    # Store initial score
    initial_score = score.value
    
    # Update score
    score.update(10)
    
    # Verify score increased
    assert score.value == initial_score + 10
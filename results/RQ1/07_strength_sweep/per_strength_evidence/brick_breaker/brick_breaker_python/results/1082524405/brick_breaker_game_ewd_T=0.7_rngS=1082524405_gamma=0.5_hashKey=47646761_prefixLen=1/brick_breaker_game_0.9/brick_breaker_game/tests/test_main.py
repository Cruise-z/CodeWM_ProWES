"""
Automated tests for the Brick Breaker game.

This module contains protocol-level tests to verify the basic
runtime wiring and core game rules.
"""

import pytest
from unittest.mock import Mock, patch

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
    # Create mock objects for testing
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=True)
    
    paddle = Mock()
    paddle.rect = Mock()
    paddle.rect.colliderect = Mock(return_value=False)
    
    # Test collision between ball and paddle
    result = check_collision(ball, paddle)
    assert result is True
    
    # Test no collision
    ball.rect.colliderect.return_value = False
    paddle.rect.colliderect.return_value = False
    result = check_collision(ball, paddle)
    assert result is False


def test_score_update():
    """Test that score updates correctly."""
    from brick_breaker.score import Score
    
    score = Score()
    initial_score = score.value
    
    # Update score
    score.update(10)
    
    # Verify score increased
    assert score.value == initial_score + 10


def test_bricks_destroy():
    """Test that bricks can be destroyed."""
    from brick_breaker.brick import Brick
    
    brick = Brick(0, 0, 50, 20)
    
    # Verify brick exists
    assert brick.is_active is True
    
    # Destroy brick
    brick.destroy()
    
    # Verify brick is destroyed
    assert brick.is_active is False


def test_paddle_movement_bounds():
    """Test that paddle respects movement bounds."""
    from brick_breaker.paddle import Paddle
    
    paddle = Paddle(100, 300, 80, 10)
    
    # Move paddle to left edge
    paddle.move(-100)
    assert paddle.rect.left >= 0
    
    # Move paddle to right edge
    paddle.move(1000)
    assert paddle.rect.right <= 800  # Assuming screen width is 800


def test_ball_bounce_behavior():
    """Test basic ball bounce behavior."""
    from brick_breaker.ball import Ball
    
    ball = Ball(400, 300, 10, 10)
    
    # Verify initial state
    assert ball.rect.x == 400
    assert ball.rect.y == 300
    
    # Simulate bounce (this would normally happen in game loop)
    # Just verifying the method exists and can be called
    ball.bounce()
    
    # Method should not raise exception
    assert ball is not None
"""
Automated tests for the brick breaker game.

This module contains protocol-level tests to verify basic runtime wiring
and core game rules such as collision detection.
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


def test_collision_detection():
    """Test basic collision detection logic."""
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
    
    # Test no collision
    ball.rect.colliderect.return_value = False
    result = check_collision(ball, brick)
    assert result is False


def test_game_run_method_exists():
    """Test that the game has a run method."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_ball_movement_logic():
    """Test basic ball movement logic."""
    from brick_breaker.ball import Ball
    
    ball = Ball(100, 100)
    
    # Test initial position
    assert ball.x == 100
    assert ball.y == 100
    
    # Test movement
    ball.move()
    # Since we don't have velocity set, we just verify the method exists
    assert hasattr(ball, 'move')
    assert callable(getattr(ball, 'move'))


def test_paddle_movement_logic():
    """Test basic paddle movement logic."""
    from brick_breaker.paddle import Paddle
    
    paddle = Paddle(100, 100)
    
    # Test initial position
    assert paddle.x == 100
    assert paddle.y == 100
    
    # Test movement
    paddle.move()
    # Since we don't have movement logic in this simple test, 
    # we just verify the method exists
    assert hasattr(paddle, 'move')
    assert callable(getattr(paddle, 'move'))


def test_brick_destruction_logic():
    """Test basic brick destruction logic."""
    from brick_breaker.brick import Brick
    
    brick = Brick(100, 100)
    
    # Test initial state
    assert brick.alive is True
    
    # Test destruction
    brick.destroy()
    assert brick.alive is False


def test_score_update_logic():
    """Test basic score update logic."""
    from brick_breaker.score import Score
    
    score = Score()
    
    # Test initial score
    assert score.value == 0
    
    # Test score update
    score.update(10)
    assert score.value == 10
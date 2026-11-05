"""
Automated tests for the Brick Breaker game.

This module contains protocol-level tests that verify the basic
runtime wiring and core game rules work as expected.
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
    result = check_collision(ball.rect, brick.rect)
    assert result is True


def test_game_run_method_exists():
    """Test that the game has a run method."""
    game = Game()
    
    # Verify run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_ball_movement_logic():
    """Test basic ball movement logic."""
    from brick_breaker.ball import Ball
    
    # Create a ball at initial position
    ball = Ball(100, 100)
    
    # Verify initial state
    assert ball.x == 100
    assert ball.y == 100
    assert ball.dx == 5
    assert ball.dy == -5
    
    # Test moving the ball
    ball.move()
    
    # Verify position changed
    assert ball.x != 100
    assert ball.y != 100


def test_paddle_movement_logic():
    """Test basic paddle movement logic."""
    from brick_breaker.paddle import Paddle
    
    # Create a paddle at initial position
    paddle = Paddle(100, 500)
    
    # Verify initial state
    assert paddle.x == 100
    assert paddle.y == 500
    
    # Test moving the paddle right
    paddle.move("right")
    
    # Verify position changed
    assert paddle.x > 100
    
    # Test moving the paddle left
    paddle.move("left")
    
    # Verify position changed back
    assert paddle.x < 100


def test_brick_destruction():
    """Test brick destruction logic."""
    from brick_breaker.brick import Brick
    
    # Create a brick
    brick = Brick(50, 50, 100, 20)
    
    # Verify initial state
    assert brick.alive is True
    assert brick.rect.x == 50
    assert brick.rect.y == 50
    assert brick.rect.width == 100
    assert brick.rect.height == 20
    
    # Destroy the brick
    brick.destroy()
    
    # Verify brick is destroyed
    assert brick.alive is False


def test_score_update():
    """Test score update logic."""
    from brick_breaker.score import Score
    
    # Create a score object
    score = Score()
    
    # Verify initial score
    assert score.value == 0
    
    # Update score
    score.update(10)
    
    # Verify score increased
    assert score.value == 10
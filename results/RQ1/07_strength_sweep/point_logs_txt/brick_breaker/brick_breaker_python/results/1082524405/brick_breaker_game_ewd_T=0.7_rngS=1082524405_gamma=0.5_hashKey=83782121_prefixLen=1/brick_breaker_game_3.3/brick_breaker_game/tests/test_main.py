"""
Automated tests for the Brick Breaker game.

This module contains protocol-level tests that verify the basic
runtime wiring and core game rules.
"""

import pytest
from unittest.mock import MagicMock

from brick_breaker.game import Game
from brick_breaker.collision import check_collision


def test_game_initialization():
    """Test that the Game object can be initialized successfully."""
    game = Game()
    assert game is not None
    assert hasattr(game, 'ball')
    assert hasattr(game, 'paddle')
    assert hasattr(game, 'bricks')
    assert hasattr(game, 'score')


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    # Create mock objects with positions
    obj1 = MagicMock()
    obj1.rect = MagicMock()
    obj1.rect.x = 0
    obj1.rect.y = 0
    obj1.rect.width = 10
    obj1.rect.height = 10
    
    obj2 = MagicMock()
    obj2.rect = MagicMock()
    obj2.rect.x = 5
    obj2.rect.y = 5
    obj2.rect.width = 10
    obj2.rect.height = 10
    
    # Test collision
    result = check_collision(obj1, obj2)
    assert result is True
    
    # Test no collision
    obj2.rect.x = 20
    obj2.rect.y = 20
    result = check_collision(obj1, obj2)
    assert result is False


def test_ball_movement_logic():
    """Test basic ball movement logic."""
    from brick_breaker.ball import Ball
    
    ball = Ball(100, 100)
    initial_x, initial_y = ball.rect.x, ball.rect.y
    
    # Move the ball
    ball.move()
    
    # Verify position changed
    assert ball.rect.x != initial_x or ball.rect.y != initial_y


def test_paddle_movement_logic():
    """Test basic paddle movement logic."""
    from brick_breaker.paddle import Paddle
    
    paddle = Paddle(100, 100)
    initial_x = paddle.rect.x
    
    # Move the paddle right
    paddle.move(10)
    
    # Verify position changed
    assert paddle.rect.x > initial_x


def test_brick_destruction():
    """Test brick destruction logic."""
    from brick_breaker.brick import Brick
    
    brick = Brick(100, 100)
    assert brick.is_destroyed is False
    
    # Destroy the brick
    brick.destroy()
    
    # Verify brick is destroyed
    assert brick.is_destroyed is True


def test_score_update():
    """Test score update logic."""
    from brick_breaker.score import Score
    
    score = Score()
    initial_score = score.value
    
    # Update score
    score.update(10)
    
    # Verify score increased
    assert score.value == initial_score + 10
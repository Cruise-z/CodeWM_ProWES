"""
Automated tests for the brick breaker game.

This module contains protocol-level tests to ensure the basic runtime
wiring and core game rules function correctly.
"""

import pytest
from unittest.mock import Mock, patch

from brick_breaker.game import Game
from brick_breaker.collision import check_collision
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.score import Score


def test_game_initialization():
    """Test that the game initializes correctly."""
    game = Game()
    
    assert game is not None
    assert hasattr(game, 'ball')
    assert hasattr(game, 'paddle')
    assert hasattr(game, 'bricks')
    assert hasattr(game, 'score')


def test_basic_runtime_wiring():
    """Test basic runtime wiring by ensuring the game can be instantiated and run."""
    # This test ensures that the basic wiring works
    game = Game()
    
    # Verify all expected components exist
    assert isinstance(game.ball, Ball)
    assert isinstance(game.paddle, Paddle)
    assert isinstance(game.bricks, list)
    assert isinstance(game.score, Score)
    
    # Verify that the bricks list is properly initialized
    assert len(game.bricks) > 0


def test_collision_detection():
    """Test a simple collision detection rule."""
    # Create mock objects for testing collision logic
    ball = Ball(100, 100, 5, 5)
    paddle = Paddle(90, 300, 100, 20)
    
    # Test collision between ball and paddle
    collision = check_collision(ball, paddle)
    assert collision is True
    
    # Move ball away from paddle and test no collision
    ball.x = 200
    ball.y = 200
    collision = check_collision(ball, paddle)
    assert collision is False


def test_score_update():
    """Test score updating logic."""
    score = Score()
    
    # Initial score should be zero
    assert score.value == 0
    
    # Update score
    score.update(10)
    assert score.value == 10
    
    # Update again
    score.update(5)
    assert score.value == 15
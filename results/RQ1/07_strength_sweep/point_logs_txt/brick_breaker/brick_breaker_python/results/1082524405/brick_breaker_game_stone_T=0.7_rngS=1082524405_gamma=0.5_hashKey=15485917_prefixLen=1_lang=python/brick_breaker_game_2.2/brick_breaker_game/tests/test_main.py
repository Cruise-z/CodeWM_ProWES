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


def test_ball_movement():
    """Test basic ball movement functionality."""
    ball = Ball(100, 100)
    
    # Store initial position
    initial_x, initial_y = ball.x, ball.y
    
    # Move the ball
    ball.move()
    
    # Check that position has changed
    assert ball.x != initial_x or ball.y != initial_y


def test_paddle_movement():
    """Test basic paddle movement functionality."""
    paddle = Paddle(100, 100)
    
    # Store initial position
    initial_x = paddle.x
    
    # Move the paddle right
    paddle.move_right()
    
    # Check that position has changed
    assert paddle.x > initial_x


def test_brick_destruction():
    """Test brick destruction functionality."""
    brick = Brick(100, 100, 50, 20)
    
    # Initially brick should be alive
    assert brick.alive is True
    
    # Destroy the brick
    brick.destroy()
    
    # Check that brick is now destroyed
    assert brick.alive is False


def test_collision_detection():
    """Test collision detection between ball and brick."""
    ball = Ball(100, 100)
    brick = Brick(100, 100, 50, 20)
    
    # Test collision when ball is at brick position
    collision = check_collision(ball, brick)
    assert collision is True


def test_score_update():
    """Test score updating functionality."""
    score = Score()
    
    # Initial score should be zero
    assert score.value == 0
    
    # Update score
    score.update(10)
    
    # Check score was updated
    assert score.value == 10


def test_game_run_method_exists():
    """Test that game has a run method."""
    game = Game()
    
    # Should have run method
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_runtime_wiring():
    """Test basic runtime wiring of the game components."""
    # This test ensures all components can be imported and instantiated
    # without errors, simulating the runtime bootstrapping
    
    # Import and create instances
    game = Game()
    ball = Ball(50, 50)
    paddle = Paddle(100, 100)
    brick = Brick(150, 150, 50, 20)
    score = Score()
    
    # Verify all objects were created
    assert game is not None
    assert ball is not None
    assert paddle is not None
    assert brick is not None
    assert score is not None
    
    # Verify component relationships
    assert hasattr(game, 'ball')
    assert hasattr(game, 'paddle')
    assert hasattr(game, 'bricks')
    assert hasattr(game, 'score')
    
    # Verify ball properties
    assert ball.x == 50
    assert ball.y == 50
    
    # Verify paddle properties
    assert paddle.x == 100
    assert paddle.y == 100
    
    # Verify brick properties
    assert brick.x == 150
    assert brick.y == 150
    assert brick.width == 50
    assert brick.height == 20
    assert brick.alive is True
    
    # Verify score properties
    assert score.value == 0
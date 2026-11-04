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
    ball = Ball(100, 100, 5, 5)
    
    # Store initial position
    initial_x, initial_y = ball.x, ball.y
    
    # Move the ball
    ball.move()
    
    # Check that position has changed
    assert ball.x != initial_x or ball.y != initial_y


def test_paddle_movement():
    """Test basic paddle movement functionality."""
    paddle = Paddle(100, 300, 80, 10)
    
    # Store initial position
    initial_x = paddle.x
    
    # Move the paddle right
    paddle.move_right()
    
    # Check that position has changed
    assert paddle.x > initial_x


def test_brick_destruction():
    """Test brick destruction functionality."""
    brick = Brick(50, 50, 60, 20)
    
    # Initially brick should be alive
    assert brick.is_alive
    
    # Destroy the brick
    brick.destroy()
    
    # Check that brick is now destroyed
    assert not brick.is_alive


def test_collision_detection():
    """Test collision detection between ball and brick."""
    ball = Ball(100, 100, 5, 5)
    brick = Brick(105, 105, 60, 20)
    
    # Check if collision occurs
    collision = check_collision(ball, brick)
    
    # Since ball is near brick, collision should occur
    assert collision is True


def test_score_update():
    """Test score updating functionality."""
    score = Score()
    
    # Initial score should be zero
    assert score.value == 0
    
    # Update score
    score.update(10)
    
    # Check that score was updated
    assert score.value == 10


def test_game_run_method_exists():
    """Test that the game run method can be called."""
    game = Game()
    
    # Should not raise an exception
    try:
        # We're not actually running the game, just checking it exists
        assert callable(getattr(game, 'run', None))
    except AttributeError:
        pytest.fail("Game.run method does not exist")


def test_runtime_wiring():
    """Test basic runtime wiring by importing all modules."""
    # This test ensures all modules can be imported successfully
    from brick_breaker.game import Game
    from brick_breaker.ball import Ball
    from brick_breaker.paddle import Paddle
    from brick_breaker.brick import Brick
    from brick_breaker.collision import check_collision
    from brick_breaker.score import Score
    
    # Create instances to ensure classes work
    game = Game()
    ball = Ball(100, 100, 5, 5)
    paddle = Paddle(100, 300, 80, 10)
    brick = Brick(50, 50, 60, 20)
    score = Score()
    
    # Verify all objects were created
    assert game is not None
    assert ball is not None
    assert paddle is not None
    assert brick is not None
    assert score is not None
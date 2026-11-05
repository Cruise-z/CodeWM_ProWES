"""Automated tests for the brick breaker game protocol compliance."""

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
    
    # Verify run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection_function_exists():
    """Test that collision detection function exists."""
    # Verify the function exists
    assert hasattr(check_collision, '__call__')


def test_basic_runtime_wiring():
    """Test basic runtime wiring by checking imports and instantiation."""
    # Test that we can import and instantiate the main classes
    from brick_breaker.ball import Ball
    from brick_breaker.paddle import Paddle
    from brick_breaker.brick import Brick
    from brick_breaker.score import Score
    
    # Create instances to verify they can be instantiated
    ball = Ball(100, 100)
    paddle = Paddle(200, 400)
    brick = Brick(150, 150, 50, 20)
    score = Score()
    
    # Verify basic properties
    assert ball.x == 100
    assert ball.y == 100
    assert paddle.x == 200
    assert paddle.y == 400
    assert brick.x == 150
    assert brick.y == 150
    assert brick.width == 50
    assert brick.height == 20
    assert score.value == 0


def test_simple_collision_rule():
    """Test a simple collision rule."""
    # Create mock objects
    ball = Mock()
    ball.x = 100
    ball.y = 100
    ball.radius = 10
    
    brick = Mock()
    brick.x = 100
    brick.y = 100
    brick.width = 50
    brick.height = 20
    
    # Test collision detection
    result = check_collision(ball, brick)
    
    # Should detect collision since ball center is at brick center
    assert result is True
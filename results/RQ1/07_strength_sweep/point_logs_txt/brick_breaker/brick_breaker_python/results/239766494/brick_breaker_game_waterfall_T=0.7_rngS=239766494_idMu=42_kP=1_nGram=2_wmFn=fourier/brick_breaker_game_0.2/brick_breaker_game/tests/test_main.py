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
    
    # Should have a run method
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection_function_exists():
    """Test that collision detection function exists."""
    # Should have a collision detection function
    assert hasattr(check_collision, '__call__')


def test_basic_runtime_wiring():
    """Test basic runtime wiring by ensuring modules can be imported."""
    # These imports should not raise ImportError
    from brick_breaker.game import Game
    from brick_breaker.ball import Ball
    from brick_breaker.paddle import Paddle
    from brick_breaker.brick import Brick
    from brick_breaker.collision import check_collision
    from brick_breaker.score import Score
    
    # Verify we can create instances
    ball = Ball(100, 100)
    paddle = Paddle(200, 400)
    brick = Brick(150, 150, 50, 20)
    score = Score()
    
    # Verify basic functionality
    assert ball.x == 100
    assert ball.y == 100
    assert paddle.x == 200
    assert paddle.y == 400
    assert brick.x == 150
    assert brick.y == 150
    assert brick.width == 50
    assert brick.height == 20
    assert score.points == 0


def test_simple_collision_rule():
    """Test a simple collision rule scenario."""
    # Create mock objects to test collision logic
    ball = Mock()
    ball.x = 100
    ball.y = 100
    ball.radius = 10
    
    brick = Mock()
    brick.x = 90
    brick.y = 90
    brick.width = 30
    brick.height = 30
    
    # Test collision detection
    result = check_collision(ball, brick)
    assert result is True


def test_score_update_functionality():
    """Test that score updates correctly."""
    from brick_breaker.score import Score
    
    score = Score()
    initial_points = score.points
    
    # Update score
    score.update(10)
    
    # Verify points increased
    assert score.points == initial_points + 10
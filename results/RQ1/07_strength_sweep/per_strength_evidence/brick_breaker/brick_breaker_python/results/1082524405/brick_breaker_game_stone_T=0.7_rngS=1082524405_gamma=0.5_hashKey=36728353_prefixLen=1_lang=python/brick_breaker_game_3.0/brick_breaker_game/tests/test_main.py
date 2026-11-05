"""Automated tests for the brick breaker game."""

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
    
    # Verify the run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection():
    """Test basic collision detection logic."""
    # Create mock objects for testing
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=True)
    
    brick = Mock()
    brick.rect = Mock()
    brick.rect.colliderect = Mock(return_value=True)
    
    # Test collision detection
    result = check_collision(ball, brick)
    assert result is True


def test_score_update():
    """Test score update functionality."""
    from brick_breaker.score import Score
    
    score = Score()
    initial_score = score.value
    
    # Update score
    score.update(10)
    
    # Verify score was updated
    assert score.value == initial_score + 10


def test_paddle_movement():
    """Test paddle movement logic."""
    from brick_breaker.paddle import Paddle
    
    paddle = Paddle(100, 100)
    initial_x = paddle.x
    
    # Move paddle
    paddle.move(10)
    
    # Verify position changed
    assert paddle.x == initial_x + 10


def test_ball_movement():
    """Test ball movement logic."""
    from brick_breaker.ball import Ball
    
    ball = Ball(100, 100)
    initial_x = ball.x
    initial_y = ball.y
    
    # Move ball
    ball.move()
    
    # Verify position changed
    assert ball.x != initial_x or ball.y != initial_y


def test_brick_destruction():
    """Test brick destruction logic."""
    from brick_breaker.brick import Brick
    
    brick = Brick(100, 100)
    assert brick.is_destroyed is False
    
    # Destroy brick
    brick.destroy()
    
    # Verify brick is destroyed
    assert brick.is_destroyed is True


def test_runtime_wiring():
    """Test basic runtime wiring - ensure all components can be imported and instantiated."""
    # Test importing all required modules
    from brick_breaker.game import Game
    from brick_breaker.ball import Ball
    from brick_breaker.paddle import Paddle
    from brick_breaker.brick import Brick
    from brick_breaker.collision import check_collision
    from brick_breaker.score import Score
    
    # Test instantiation
    game = Game()
    ball = Ball(100, 100)
    paddle = Paddle(100, 100)
    brick = Brick(100, 100)
    score = Score()
    
    # Verify all components were created
    assert game is not None
    assert ball is not None
    assert paddle is not None
    assert brick is not None
    assert score is not None
    assert callable(check_collision)
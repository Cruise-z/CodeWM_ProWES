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


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Test with mock objects
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=True)
    
    brick = Mock()
    brick.rect = Mock()
    
    # Verify collision detection works
    result = check_collision(ball, brick)
    assert result is True


def test_score_update():
    """Test score update functionality."""
    from brick_breaker.score import Score
    
    score = Score()
    
    # Initial score should be 0
    assert score.value == 0
    
    # Update score
    score.update(10)
    assert score.value == 10
    
    # Update again
    score.update(5)
    assert score.value == 15


def test_paddle_movement():
    """Test paddle movement functionality."""
    from brick_breaker.paddle import Paddle
    
    paddle = Paddle(100, 100)
    
    # Test initial position
    assert paddle.x == 100
    assert paddle.y == 100
    
    # Test movement
    paddle.move(10)
    assert paddle.x == 110


def test_ball_movement():
    """Test ball movement functionality."""
    from brick_breaker.ball import Ball
    
    ball = Ball(50, 50)
    
    # Test initial position
    assert ball.x == 50
    assert ball.y == 50
    
    # Test movement
    ball.move(5, 5)
    assert ball.x == 55
    assert ball.y == 55


def test_brick_destruction():
    """Test brick destruction functionality."""
    from brick_breaker.brick import Brick
    
    brick = Brick(100, 100, 50, 20)
    
    # Test initial state
    assert brick.is_destroyed is False
    
    # Destroy brick
    brick.destroy()
    assert brick.is_destroyed is True


def test_game_integration():
    """Test basic integration of game components."""
    game = Game()
    
    # Verify all components are properly linked
    assert game.ball is not None
    assert game.paddle is not None
    assert len(game.bricks) > 0
    assert game.score is not None
    
    # Test that game can be instantiated without error
    assert isinstance(game, Game)
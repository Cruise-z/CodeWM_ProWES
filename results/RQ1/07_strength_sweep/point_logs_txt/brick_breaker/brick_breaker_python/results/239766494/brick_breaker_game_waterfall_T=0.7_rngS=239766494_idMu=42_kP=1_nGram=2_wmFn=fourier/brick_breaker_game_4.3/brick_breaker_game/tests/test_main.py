"""Automated tests for the brick breaker game."""

import pytest
from unittest.mock import Mock, patch

from brick_breaker.game import Game
from brick_breaker.collision import check_collision


def test_game_initialization():
    """Test that the game initializes correctly."""
    game = Game()
    
    # Check that game components are initialized
    assert game.ball is not None
    assert game.paddle is not None
    assert game.bricks is not None
    assert game.score is not None


def test_game_run_returns_string():
    """Test that game run method returns a string."""
    game = Game()
    
    # Mock the game loop to return quickly
    with patch.object(game, 'update') as mock_update:
        mock_update.return_value = True  # Continue running
        result = game.run()
        
    assert isinstance(result, str)


def test_collision_detection():
    """Test basic collision detection logic."""
    # Create mock objects
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=True)
    
    brick = Mock()
    brick.rect = Mock()
    
    # Test collision
    collision = check_collision(ball.rect, brick.rect)
    assert collision is True


def test_score_update():
    """Test that score updates correctly."""
    from brick_breaker.score import Score
    
    score = Score()
    initial_score = score.points
    
    # Update score
    score.update(10)
    
    assert score.points == initial_score + 10


def test_paddle_movement():
    """Test that paddle moves correctly."""
    from brick_breaker.paddle import Paddle
    
    paddle = Paddle()
    initial_x = paddle.rect.x
    
    # Move paddle
    paddle.move(10)
    
    assert paddle.rect.x == initial_x + 10


def test_ball_movement():
    """Test that ball moves correctly."""
    from brick_breaker.ball import Ball
    
    ball = Ball()
    initial_x = ball.rect.x
    initial_y = ball.rect.y
    
    # Move ball
    ball.move()
    
    # Check that ball moved
    assert ball.rect.x != initial_x or ball.rect.y != initial_y


def test_brick_destruction():
    """Test that brick can be destroyed."""
    from brick_breaker.brick import Brick
    
    brick = Brick(0, 0)
    assert brick.is_destroyed is False
    
    # Destroy brick
    brick.destroy()
    assert brick.is_destroyed is True
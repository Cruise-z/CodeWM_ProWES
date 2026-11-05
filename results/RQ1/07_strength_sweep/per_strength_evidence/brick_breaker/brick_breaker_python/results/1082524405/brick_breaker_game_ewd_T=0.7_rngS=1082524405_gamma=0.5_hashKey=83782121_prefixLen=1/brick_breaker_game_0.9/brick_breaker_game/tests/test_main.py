"""
Automated tests for the Brick Breaker game.

This module contains protocol-level tests that verify the basic
runtime wiring and core game rules work correctly.
"""

import pytest
from unittest.mock import Mock, patch

from brick_breaker.game import Game
from brick_breaker.collision import check_collision


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    game = Game()
    
    # Verify game components are initialized
    assert game.ball is not None
    assert game.paddle is not None
    assert game.bricks is not None
    assert game.score is not None


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    
    # Should have a run method
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    # Create mock objects for testing collision
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=True)
    
    brick = Mock()
    brick.rect = Mock()
    brick.rect.colliderect = Mock(return_value=True)
    
    # Test that collision is detected
    result = check_collision(ball, brick)
    assert result is True


def test_collision_detection_no_collision():
    """Test collision detection when no collision occurs."""
    # Create mock objects for testing collision
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=False)
    
    brick = Mock()
    brick.rect = Mock()
    brick.rect.colliderect = Mock(return_value=False)
    
    # Test that no collision is detected
    result = check_collision(ball, brick)
    assert result is False


def test_score_update():
    """Test that score updates correctly."""
    from brick_breaker.score import Score
    
    score = Score()
    initial_score = score.value
    
    # Update score
    score.update(10)
    
    # Verify score increased
    assert score.value == initial_score + 10


def test_bricks_destroy():
    """Test that bricks can be destroyed."""
    from brick_breaker.brick import Brick
    
    brick = Brick(100, 100)
    
    # Verify brick exists
    assert brick.is_destroyed is False
    
    # Destroy brick
    brick.destroy()
    
    # Verify brick is destroyed
    assert brick.is_destroyed is True


def test_paddle_movement_bounds():
    """Test that paddle respects movement boundaries."""
    from brick_breaker.paddle import Paddle
    
    paddle = Paddle(100, 100)
    
    # Test moving paddle within bounds
    original_x = paddle.x
    paddle.move(10)  # Move right
    
    # Verify paddle moved
    assert paddle.x == original_x + 10


def test_ball_movement():
    """Test that ball moves correctly."""
    from brick_breaker.ball import Ball
    
    ball = Ball(100, 100)
    
    # Store original position
    original_x = ball.x
    original_y = ball.y
    
    # Move ball
    ball.move()
    
    # Verify ball moved
    assert ball.x != original_x or ball.y != original_y


@patch('pygame.display.set_mode')
@patch('pygame.time.Clock')
def test_game_runtime_wiring(mock_clock, mock_display):
    """Test basic runtime wiring of the game."""
    # Mock pygame functions to avoid actual display creation
    mock_display.return_value = Mock()
    mock_clock.return_value = Mock()
    
    # Create game instance
    game = Game()
    
    # Verify all components are properly set up
    assert game.ball is not None
    assert game.paddle is not None
    assert game.bricks is not None
    assert game.score is not None
    
    # Verify game has run method
    assert hasattr(game, 'run')
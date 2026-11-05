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
    
    # Should not raise an exception
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    # Create mock objects with basic attributes
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=True)
    
    brick = Mock()
    brick.rect = Mock()
    brick.rect.colliderect = Mock(return_value=True)
    
    # Test that collision detection works
    result = check_collision(ball, brick)
    assert result is True


def test_collision_detection_no_collision():
    """Test collision detection when no collision occurs."""
    # Create mock objects with non-overlapping rectangles
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=False)
    
    brick = Mock()
    brick.rect = Mock()
    brick.rect.colliderect = Mock(return_value=False)
    
    # Test that no collision is detected
    result = check_collision(ball, brick)
    assert result is False


@patch('brick_breaker.game.pygame.display')
def test_game_display_initialization(mock_display):
    """Test that pygame display is initialized during game setup."""
    game = Game()
    
    # Verify that pygame.display.set_mode was called
    # This checks the environment dependency wiring
    mock_display.set_mode.assert_called_once()


def test_score_update_functionality():
    """Test that score updates correctly."""
    from brick_breaker.score import Score
    
    score = Score()
    
    # Initial score should be 0
    assert score.value == 0
    
    # Update score
    score.update(10)
    
    # Score should be updated
    assert score.value == 10


def test_bricks_destroy_functionality():
    """Test that bricks can be destroyed."""
    from brick_breaker.brick import Brick
    
    brick = Brick(0, 0, 50, 20)
    
    # Brick should initially be alive
    assert brick.alive is True
    
    # Destroy the brick
    brick.destroy()
    
    # Brick should now be dead
    assert brick.alive is False


def test_paddle_movement_bounds():
    """Test that paddle respects movement bounds."""
    from brick_breaker.paddle import Paddle
    
    # Create paddle at edge of screen
    paddle = Paddle(0, 0, 100, 10)
    
    # Test moving left beyond bounds
    original_x = paddle.x
    paddle.move(-200)  # Move far left
    
    # Paddle should be constrained to 0 position
    assert paddle.x == 0
    
    # Test moving right beyond bounds
    paddle.move(200)  # Move far right
    
    # Paddle should be constrained to screen width minus paddle width
    # This test assumes standard screen width of 800 (as used in game.py)
    assert paddle.x == 700  # 800 - 100 = 700


def test_ball_movement():
    """Test that ball moves correctly."""
    from brick_breaker.ball import Ball
    
    # Create ball at origin with some velocity
    ball = Ball(0, 0, 10, 10)
    
    # Store initial position
    initial_x = ball.x
    initial_y = ball.y
    
    # Move the ball
    ball.move()
    
    # Ball should have moved based on its velocity
    assert ball.x != initial_x or ball.y != initial_y
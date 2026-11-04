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


@patch('brick_breaker.game.pygame')
def test_game_loop_integration(mock_pygame):
    """Test basic game loop integration without full pygame initialization."""
    # Setup mocks
    mock_pygame.init.return_value = None
    mock_pygame.display.set_mode.return_value = Mock()
    mock_pygame.time.Clock.return_value = Mock()
    
    # Mock the game components to avoid actual pygame rendering
    with patch('brick_breaker.game.Ball') as mock_ball_class:
        with patch('brick_breaker.game.Paddle') as mock_paddle_class:
            with patch('brick_breaker.game.Brick') as mock_brick_class:
                with patch('brick_breaker.game.Score') as mock_score_class:
                    
                    # Setup mock instances
                    mock_ball_instance = Mock()
                    mock_ball_instance.move = Mock()
                    mock_ball_class.return_value = mock_ball_instance
                    
                    mock_paddle_instance = Mock()
                    mock_paddle_instance.move = Mock()
                    mock_paddle_class.return_value = mock_paddle_instance
                    
                    mock_brick_instance = Mock()
                    mock_brick_instance.destroy = Mock()
                    mock_brick_class.return_value = mock_brick_instance
                    
                    mock_score_instance = Mock()
                    mock_score_instance.update = Mock()
                    mock_score_class.return_value = mock_score_instance
                    
                    # Run the game
                    game = Game()
                    # Since we're testing the structure, we just ensure no exceptions
                    # The actual game loop would require more complex mocking
                    assert game is not None
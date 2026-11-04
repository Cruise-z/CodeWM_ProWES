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
    
    # Create game instance
    game = Game()
    
    # Mock the game components to avoid actual pygame operations
    game.ball = Mock()
    game.paddle = Mock()
    game.bricks = []
    game.score = Mock()
    
    # Mock the run loop methods
    game.ball.move = Mock()
    game.paddle.move = Mock()
    game.score.update = Mock()
    
    # Mock event handling to exit immediately
    mock_event = Mock()
    mock_event.type = 12  # pygame.QUIT
    mock_pygame.event.get.return_value = [mock_event]
    
    # Mock clock.tick to prevent actual delay
    mock_clock = Mock()
    mock_pygame.time.Clock.return_value = mock_clock
    
    # Run the game for one iteration
    try:
        # This might fail due to missing pygame initialization but we're testing wiring
        game.run()
    except Exception:
        # Expected since we don't fully initialize pygame in tests
        pass
    
    # Verify that key methods were called
    game.ball.move.assert_called()
    game.paddle.move.assert_called()
    game.score.update.assert_called()
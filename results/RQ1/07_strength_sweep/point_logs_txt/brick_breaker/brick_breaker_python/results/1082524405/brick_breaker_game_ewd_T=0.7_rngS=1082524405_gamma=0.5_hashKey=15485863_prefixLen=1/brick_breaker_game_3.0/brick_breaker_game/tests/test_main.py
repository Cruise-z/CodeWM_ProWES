"""
Automated tests for the brick breaker game.

This module contains protocol-level tests to verify basic runtime wiring
and core game rules functionality.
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
    
    # Should have a run method
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    # Create mock objects for testing collision
    ball_rect = Mock()
    ball_rect.x = 100
    ball_rect.y = 100
    ball_rect.width = 10
    ball_rect.height = 10
    
    brick_rect = Mock()
    brick_rect.x = 105
    brick_rect.y = 105
    brick_rect.width = 50
    brick_rect.height = 20
    
    # Test collision detection
    result = check_collision(ball_rect, brick_rect)
    assert result is True


def test_collision_detection_no_collision():
    """Test collision detection when there is no collision."""
    # Create mock objects for testing collision
    ball_rect = Mock()
    ball_rect.x = 100
    ball_rect.y = 100
    ball_rect.width = 10
    ball_rect.height = 10
    
    brick_rect = Mock()
    brick_rect.x = 200
    brick_rect.y = 200
    brick_rect.width = 50
    brick_rect.height = 20
    
    # Test collision detection
    result = check_collision(ball_rect, brick_rect)
    assert result is False


@patch('pygame.display.set_mode')
@patch('pygame.time.Clock')
@patch('pygame.event.get')
def test_game_runtime_wiring(mock_event_get, mock_clock, mock_display_mode):
    """Test basic runtime wiring of the game."""
    # Setup mocks
    mock_event_get.return_value = []
    mock_display_mode.return_value = Mock()
    mock_clock.return_value = Mock()
    
    # Create game instance
    game = Game()
    
    # Verify that we can instantiate the game without errors
    assert game is not None
    
    # Test that the core components exist
    assert game.ball is not None
    assert game.paddle is not None
    assert game.bricks is not None
    assert game.score is not None
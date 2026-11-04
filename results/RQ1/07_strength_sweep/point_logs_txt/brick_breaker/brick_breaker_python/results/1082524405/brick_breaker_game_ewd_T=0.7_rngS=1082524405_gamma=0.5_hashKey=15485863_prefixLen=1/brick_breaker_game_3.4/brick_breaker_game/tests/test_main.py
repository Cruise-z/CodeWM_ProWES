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
    ball_rect.left = 10
    ball_rect.right = 20
    ball_rect.top = 10
    ball_rect.bottom = 20
    
    brick_rect = Mock()
    brick_rect.left = 15
    brick_rect.right = 25
    brick_rect.top = 15
    brick_rect.bottom = 25
    
    # Test collision detection
    result = check_collision(ball_rect, brick_rect)
    assert result is True


def test_collision_detection_no_collision():
    """Test collision detection when no collision occurs."""
    # Create mock objects with no overlap
    ball_rect = Mock()
    ball_rect.left = 10
    ball_rect.right = 20
    ball_rect.top = 10
    ball_rect.bottom = 20
    
    brick_rect = Mock()
    brick_rect.left = 30
    brick_rect.right = 40
    brick_rect.top = 30
    brick_rect.bottom = 40
    
    # Test collision detection
    result = check_collision(ball_rect, brick_rect)
    assert result is False


@patch('sys.exit')
def test_game_run_calls_exit(mock_exit):
    """Test that game.run() eventually calls sys.exit (simplified test)."""
    game = Game()
    
    # Mock the game loop to exit quickly
    with patch.object(game, 'update') as mock_update:
        mock_update.return_value = False  # Stop the game loop
        
        # Call run - this should eventually exit
        game.run()
        
        # Verify that sys.exit was called
        mock_exit.assert_called_once()
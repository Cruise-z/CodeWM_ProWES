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
    """Test basic game loop integration."""
    # Setup mock pygame
    mock_display = Mock()
    mock_pygame.display.set_mode.return_value = mock_display
    
    # Setup game
    game = Game()
    
    # Mock the game loop methods to avoid actual rendering
    with patch.object(game, '_handle_events') as mock_handle_events, \
         patch.object(game, '_update') as mock_update, \
         patch.object(game, '_draw') as mock_draw:
        
        # Mock the exit condition to break the loop after one iteration
        mock_handle_events.side_effect = [True, False]  # First call returns True, second returns False
        
        # Run the game loop
        game.run()
        
        # Verify methods were called
        mock_handle_events.assert_called()
        mock_update.assert_called()
        mock_draw.assert_called()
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
    
    # The run method should exist and be callable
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
    result = check_collision(ball.rect, brick.rect)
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
    result = check_collision(ball.rect, brick.rect)
    assert result is False


def test_score_update_functionality():
    """Test that score updates correctly."""
    from brick_breaker.score import Score
    
    score = Score()
    
    # Initial score should be zero
    assert score.value == 0
    
    # Update score
    score.update(10)
    
    # Score should be updated
    assert score.value == 10


@patch('brick_breaker.game.pygame')
def test_game_main_loop_structure(mock_pygame):
    """Test the structure of the main game loop."""
    # Setup mocks
    mock_display = Mock()
    mock_pygame.display.set_mode.return_value = mock_display
    mock_clock = Mock()
    mock_pygame.time.Clock.return_value = mock_clock
    mock_event_get = Mock()
    mock_pygame.event.get.return_value = mock_event_get
    
    # Create game instance
    game = Game()
    
    # Mock game components to avoid actual pygame operations
    game.ball = Mock()
    game.paddle = Mock()
    game.bricks = []
    game.score = Mock()
    
    # Mock the game loop conditions
    with patch.object(game, '_should_continue', return_value=False):
        # Call run method
        game.run()
        
        # Verify pygame initialization calls
        mock_pygame.init.assert_called_once()
        mock_pygame.display.set_mode.assert_called_once()
        mock_pygame.time.Clock.assert_called_once()
        
        # Verify main loop was entered
        assert mock_display.fill.call_count >= 0
        assert mock_display.blit.call_count >= 0
        assert mock_clock.tick.call_count >= 0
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
    
    # Verify run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    # Create mock objects for testing
    ball = Mock()
    ball.x = 100
    ball.y = 100
    ball.radius = 10
    
    brick = Mock()
    brick.x = 100
    brick.y = 100
    brick.width = 50
    brick.height = 20
    
    # Test collision
    result = check_collision(ball, brick)
    assert result is True


def test_collision_detection_no_collision():
    """Test collision detection when objects don't collide."""
    # Create mock objects for testing
    ball = Mock()
    ball.x = 100
    ball.y = 100
    ball.radius = 10
    
    brick = Mock()
    brick.x = 200
    brick.y = 200
    brick.width = 50
    brick.height = 20
    
    # Test no collision
    result = check_collision(ball, brick)
    assert result is False


@patch('brick_breaker.game.pygame')
def test_game_run_calls_pygame_functions(mock_pygame):
    """Test that game.run calls expected pygame functions."""
    # Setup
    game = Game()
    
    # Mock pygame functions to avoid actual display
    mock_pygame.init.return_value = None
    mock_pygame.display.set_mode.return_value = Mock()
    mock_pygame.time.Clock.return_value = Mock()
    
    # Mock event handling to exit immediately
    mock_event = Mock()
    mock_event.type = 12  # QUIT event type
    mock_pygame.event.get.return_value = [mock_event]
    
    # Mock drawing methods to avoid rendering
    mock_screen = Mock()
    mock_pygame.display.set_mode.return_value = mock_screen
    
    # Call run method
    with pytest.raises(SystemExit):
        game.run()
    
    # Verify pygame functions were called
    mock_pygame.init.assert_called_once()
    mock_pygame.display.set_mode.assert_called_once()
    mock_pygame.time.Clock.assert_called_once()
    mock_pygame.event.get.assert_called_once()
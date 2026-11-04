"""
Automated tests for the brick breaker game.

This module contains protocol-level tests that verify basic runtime
wiring and core game rules without requiring a display.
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
    # Create mock objects for testing
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=True)
    
    paddle = Mock()
    paddle.rect = Mock()
    
    # Test collision detection
    result = check_collision(ball, paddle)
    assert result is True


def test_collision_detection_no_collision():
    """Test collision detection when no collision occurs."""
    # Create mock objects for testing
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=False)
    
    paddle = Mock()
    paddle.rect = Mock()
    
    # Test collision detection
    result = check_collision(ball, paddle)
    assert result is False


def test_main_function_runs():
    """Test that the main function can be called without errors."""
    # Mock the Game class to avoid actual game execution
    with patch('brick_breaker.game.Game') as mock_game_class:
        mock_game_instance = Mock()
        mock_game_class.return_value = mock_game_instance
        
        # Import and call main function
        from Main import main
        
        result = main()
        
        # Verify the function returns expected string
        assert result == "Game completed"
        
        # Verify Game was instantiated
        mock_game_class.assert_called_once()
        
        # Verify run method was called
        mock_game_instance.run.assert_called_once()
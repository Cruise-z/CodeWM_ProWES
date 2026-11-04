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
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=True)
    
    brick = Mock()
    brick.rect = Mock()
    brick.rect.colliderect = Mock(return_value=True)
    
    # Test collision detection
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
    
    # Test collision detection
    result = check_collision(ball, brick)
    assert result is False


def test_game_components_have_required_methods():
    """Test that game components have required methods."""
    game = Game()
    
    # Test ball methods
    assert hasattr(game.ball, 'move')
    assert hasattr(game.ball, 'bounce')
    
    # Test paddle methods
    assert hasattr(game.paddle, 'move')
    
    # Test brick methods
    assert hasattr(game.bricks[0], 'destroy')
    
    # Test score methods
    assert hasattr(game.score, 'update')


@patch('sys.exit')
def test_main_function_runs(mock_exit):
    """Test that main function can be called without errors."""
    from Main import main
    
    # This test ensures the main function can be imported and called
    # without raising exceptions. It doesn't actually run the game loop
    # since that would require pygame initialization.
    try:
        main()
        # If we reach here, main executed successfully
        assert True
    except Exception:
        # If main raises an exception, we want to know about it
        assert False, "Main function raised an exception"
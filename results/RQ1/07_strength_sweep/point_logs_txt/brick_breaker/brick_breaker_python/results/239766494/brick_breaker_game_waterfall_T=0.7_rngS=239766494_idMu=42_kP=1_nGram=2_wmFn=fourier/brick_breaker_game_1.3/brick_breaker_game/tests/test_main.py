"""Automated tests for the brick breaker game protocol compliance."""

import sys
from unittest.mock import MagicMock

# Add the project root to the path so we can import brick_breaker modules
sys.path.insert(0, '.')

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
    
    # Verify run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create mock objects for testing collision
    ball = MagicMock()
    ball.rect = MagicMock()
    ball.rect.colliderect = MagicMock(return_value=True)
    
    paddle = MagicMock()
    paddle.rect = MagicMock()
    
    # Test that collision check works
    result = check_collision(ball, paddle)
    assert result is True


def test_runtime_wiring():
    """Test basic runtime wiring of the application."""
    # Import and run main function to ensure no import errors
    from Main import main
    
    # Capture the return value
    result = main()
    
    # Verify the expected return value
    assert result == "Game finished"
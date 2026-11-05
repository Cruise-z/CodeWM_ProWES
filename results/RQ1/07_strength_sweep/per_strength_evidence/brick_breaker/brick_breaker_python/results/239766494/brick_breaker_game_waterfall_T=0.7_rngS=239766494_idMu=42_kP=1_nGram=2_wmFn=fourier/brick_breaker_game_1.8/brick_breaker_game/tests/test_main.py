"""Automated tests for the brick breaker game protocol compliance."""

import sys
from unittest.mock import MagicMock

# Add the project root to the path to allow imports
sys.path.insert(0, '.')

from brick_breaker.game import Game
from brick_breaker.collision import check_collision


def test_game_initialization():
    """Test that the game can be initialized without errors."""
    game = Game()
    assert game is not None


def test_game_run_method_exists():
    """Test that the game has a run method."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    # Create mock objects for testing
    ball = MagicMock()
    ball.rect = MagicMock()
    ball.rect.colliderect = MagicMock(return_value=True)
    
    paddle = MagicMock()
    paddle.rect = MagicMock()
    
    # Test that collision check works
    result = check_collision(ball, paddle)
    assert result is True


def test_collision_detection_no_collision():
    """Test collision detection when there is no collision."""
    # Create mock objects for testing
    ball = MagicMock()
    ball.rect = MagicMock()
    ball.rect.colliderect = MagicMock(return_value=False)
    
    paddle = MagicMock()
    paddle.rect = MagicMock()
    
    # Test that collision check returns False when no collision
    result = check_collision(ball, paddle)
    assert result is False
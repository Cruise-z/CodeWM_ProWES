"""
Automated tests for the Brick Breaker game.

This module contains protocol-level tests to verify basic runtime
wiring and core game rules.
"""

import sys
from unittest.mock import MagicMock

# Add the project root to the Python path to allow imports
sys.path.insert(0, '.')

from brick_breaker.game import Game
from brick_breaker.collision import check_collision


def test_game_initialization():
    """Test that the game can be initialized without errors."""
    game = Game()
    assert game is not None
    assert hasattr(game, 'ball')
    assert hasattr(game, 'paddle')
    assert hasattr(game, 'bricks')
    assert hasattr(game, 'score')


def test_game_run_method_exists():
    """Test that the game has a run method."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    # Create mock objects with necessary attributes
    ball = MagicMock()
    ball.rect = MagicMock()
    ball.rect.colliderect = MagicMock(return_value=True)
    
    brick = MagicMock()
    brick.rect = MagicMock()
    
    # Test that collision detection works
    result = check_collision(ball, brick)
    assert result is True


def test_collision_detection_no_collision():
    """Test collision detection when no collision occurs."""
    # Create mock objects with necessary attributes
    ball = MagicMock()
    ball.rect = MagicMock()
    ball.rect.colliderect = MagicMock(return_value=False)
    
    brick = MagicMock()
    brick.rect = MagicMock()
    
    # Test that collision detection correctly identifies no collision
    result = check_collision(ball, brick)
    assert result is False


def test_runtime_wiring():
    """Test that the main entry point can be called successfully."""
    # Import main function
    from Main import main
    
    # Mock pygame to avoid display issues
    import pygame
    pygame.init = MagicMock()
    pygame.quit = MagicMock()
    
    # Capture the return value
    result = main()
    
    # Verify the expected return value
    assert result == "Game finished"
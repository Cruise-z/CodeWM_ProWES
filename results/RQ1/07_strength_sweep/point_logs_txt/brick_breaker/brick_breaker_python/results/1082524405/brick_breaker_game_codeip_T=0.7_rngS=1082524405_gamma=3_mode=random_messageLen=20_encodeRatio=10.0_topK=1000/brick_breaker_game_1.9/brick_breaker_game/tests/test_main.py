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
    ball.rect.x = 100
    ball.rect.y = 100
    ball.rect.width = 10
    ball.rect.height = 10
    
    brick = MagicMock()
    brick.rect = MagicMock()
    brick.rect.x = 105
    brick.rect.y = 105
    brick.rect.width = 50
    brick.rect.height = 20
    
    # Test collision detection
    result = check_collision(ball, brick)
    assert result is True


def test_collision_detection_no_collision():
    """Test collision detection when objects don't collide."""
    # Create mock objects with necessary attributes
    ball = MagicMock()
    ball.rect = MagicMock()
    ball.rect.x = 100
    ball.rect.y = 100
    ball.rect.width = 10
    ball.rect.height = 10
    
    brick = MagicMock()
    brick.rect = MagicMock()
    brick.rect.x = 200
    brick.rect.y = 200
    brick.rect.width = 50
    brick.rect.height = 20
    
    # Test no collision detection
    result = check_collision(ball, brick)
    assert result is False
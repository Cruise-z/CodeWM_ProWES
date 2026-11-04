"""
Automated tests for the brick breaker game.

This module contains protocol-level tests to verify basic runtime
wiring and core game rules.
"""

import pytest
from unittest.mock import MagicMock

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
    # Create mock objects with position and size attributes
    obj1 = MagicMock()
    obj1.rect = MagicMock()
    obj1.rect.left = 0
    obj1.rect.right = 10
    obj1.rect.top = 0
    obj1.rect.bottom = 10
    
    obj2 = MagicMock()
    obj2.rect = MagicMock()
    obj2.rect.left = 5
    obj2.rect.right = 15
    obj2.rect.top = 5
    obj2.rect.bottom = 15
    
    # Test that collision is detected
    result = check_collision(obj1, obj2)
    assert result is True


def test_collision_detection_no_collision():
    """Test collision detection when objects don't collide."""
    # Create mock objects with non-overlapping positions
    obj1 = MagicMock()
    obj1.rect = MagicMock()
    obj1.rect.left = 0
    obj1.rect.right = 5
    obj1.rect.top = 0
    obj1.rect.bottom = 5
    
    obj2 = MagicMock()
    obj2.rect = MagicMock()
    obj2.rect.left = 10
    obj2.rect.right = 15
    obj2.rect.top = 10
    obj2.rect.bottom = 15
    
    # Test that no collision is detected
    result = check_collision(obj1, obj2)
    assert result is False


def test_collision_detection_edge_case():
    """Test collision detection with edge-touching objects."""
    # Create mock objects that touch at edges but don't overlap
    obj1 = MagicMock()
    obj1.rect = MagicMock()
    obj1.rect.left = 0
    obj1.rect.right = 10
    obj1.rect.top = 0
    obj1.rect.bottom = 10
    
    obj2 = MagicMock()
    obj2.rect = MagicMock()
    obj2.rect.left = 10
    obj2.rect.right = 20
    obj2.rect.top = 10
    obj2.rect.bottom = 20
    
    # Test that no collision is detected for edge-touching objects
    result = check_collision(obj1, obj2)
    assert result is False
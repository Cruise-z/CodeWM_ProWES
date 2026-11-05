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
    obj1.x = 0
    obj1.y = 0
    obj1.width = 10
    obj1.height = 10
    
    obj2 = MagicMock()
    obj2.x = 5
    obj2.y = 5
    obj2.width = 10
    obj2.height = 10
    
    # Test overlapping objects
    result = check_collision(obj1, obj2)
    assert result is True
    
    # Test non-overlapping objects
    obj2.x = 20
    obj2.y = 20
    result = check_collision(obj1, obj2)
    assert result is False


def test_collision_detection_edge_case():
    """Test collision detection with edge touching."""
    obj1 = MagicMock()
    obj1.x = 0
    obj1.y = 0
    obj1.width = 10
    obj1.height = 10
    
    obj2 = MagicMock()
    obj2.x = 10
    obj2.y = 10
    obj2.width = 10
    obj2.height = 10
    
    # Objects touch at edges but don't overlap
    result = check_collision(obj1, obj2)
    assert result is False


def test_collision_detection_no_attributes():
    """Test collision detection with objects missing required attributes."""
    obj1 = MagicMock()
    obj1.x = 0
    obj1.y = 0
    # Missing width and height
    
    obj2 = MagicMock()
    obj2.x = 5
    obj2.y = 5
    obj2.width = 10
    obj2.height = 10
    
    # Should not raise an exception, but may return unexpected result
    with pytest.raises(AttributeError):
        check_collision(obj1, obj2)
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
    """Test that the Game object can be initialized without errors."""
    game = Game()
    assert game is not None


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    # Create mock objects with basic attributes
    obj1 = Mock()
    obj1.rect = Mock()
    obj1.rect.left = 0
    obj1.rect.right = 10
    obj1.rect.top = 0
    obj1.rect.bottom = 10
    
    obj2 = Mock()
    obj2.rect = Mock()
    obj2.rect.left = 5
    obj2.rect.right = 15
    obj2.rect.top = 5
    obj2.rect.bottom = 15
    
    # Test collision
    result = check_collision(obj1, obj2)
    assert result is True


def test_collision_detection_no_collision():
    """Test collision detection when objects don't collide."""
    # Create mock objects with non-overlapping positions
    obj1 = Mock()
    obj1.rect = Mock()
    obj1.rect.left = 0
    obj1.rect.right = 5
    obj1.rect.top = 0
    obj1.rect.bottom = 5
    
    obj2 = Mock()
    obj2.rect = Mock()
    obj2.rect.left = 10
    obj2.rect.right = 15
    obj2.rect.top = 10
    obj2.rect.bottom = 15
    
    # Test no collision
    result = check_collision(obj1, obj2)
    assert result is False


@patch('sys.stdout')
def test_main_function_runs(mock_stdout):
    """Test that the main function can be called without error."""
    from Main import main
    
    # Call main function
    result = main()
    
    # Verify it returns expected string
    assert result == "Game ended"
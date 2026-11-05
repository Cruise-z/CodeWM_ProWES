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
    # Create mock objects with positions and sizes
    obj1 = Mock()
    obj1.rect = Mock()
    obj1.rect.x = 0
    obj1.rect.y = 0
    obj1.rect.width = 10
    obj1.rect.height = 10
    
    obj2 = Mock()
    obj2.rect = Mock()
    obj2.rect.x = 5
    obj2.rect.y = 5
    obj2.rect.width = 10
    obj2.rect.height = 10
    
    # Test overlapping rectangles
    result = check_collision(obj1, obj2)
    assert result is True


def test_collision_detection_no_overlap():
    """Test collision detection when objects don't overlap."""
    # Create mock objects with non-overlapping positions
    obj1 = Mock()
    obj1.rect = Mock()
    obj1.rect.x = 0
    obj1.rect.y = 0
    obj1.rect.width = 10
    obj1.rect.height = 10
    
    obj2 = Mock()
    obj2.rect = Mock()
    obj2.rect.x = 15
    obj2.rect.y = 15
    obj2.rect.width = 10
    obj2.rect.height = 10
    
    # Test non-overlapping rectangles
    result = check_collision(obj1, obj2)
    assert result is False


@patch('sys.exit')
def test_game_run_calls_exit(mock_exit):
    """Test that game.run() eventually calls sys.exit (simplified test)."""
    game = Game()
    
    # Mock the game loop to exit quickly
    with patch.object(game, '_game_loop', side_effect=SystemExit):
        with pytest.raises(SystemExit):
            game.run()
    
    # Verify sys.exit was called
    mock_exit.assert_called_once()
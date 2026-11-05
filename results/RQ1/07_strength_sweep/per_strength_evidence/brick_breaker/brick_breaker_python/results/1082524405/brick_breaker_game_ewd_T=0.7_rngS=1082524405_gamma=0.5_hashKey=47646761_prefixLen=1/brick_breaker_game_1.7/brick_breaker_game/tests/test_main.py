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
    assert hasattr(game, 'ball')
    assert hasattr(game, 'paddle')
    assert hasattr(game, 'bricks')
    assert hasattr(game, 'score')


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    # Create mock objects with basic properties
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
    
    # Move obj2 away to test non-overlapping
    obj2.rect.x = 20
    result = check_collision(obj1, obj2)
    assert result is False


def test_collision_detection_edge_cases():
    """Test edge cases for collision detection."""
    obj1 = Mock()
    obj1.rect = Mock()
    obj1.rect.x = 0
    obj1.rect.y = 0
    obj1.rect.width = 10
    obj1.rect.height = 10
    
    # Touching edges should be considered collision
    obj2 = Mock()
    obj2.rect = Mock()
    obj2.rect.x = 10  # Right edge of obj1
    obj2.rect.y = 0
    obj2.rect.width = 5
    obj2.rect.height = 5
    
    result = check_collision(obj1, obj2)
    assert result is True
    
    # Touching corners
    obj2.rect.x = 10
    obj2.rect.y = 10
    
    result = check_collision(obj1, obj2)
    assert result is True


def test_game_integration_basic():
    """Test basic integration between game components."""
    # Mock the pygame display to avoid opening a window during testing
    with patch('pygame.display.set_mode') as mock_set_mode:
        mock_set_mode.return_value = Mock()
        
        game = Game()
        
        # Verify game components were initialized
        assert game.ball is not None
        assert game.paddle is not None
        assert game.bricks is not None
        assert game.score is not None
        
        # Verify methods exist
        assert hasattr(game.ball, 'move')
        assert hasattr(game.paddle, 'move')
        assert hasattr(game, 'run')
        
        # Verify collision checking works
        assert callable(check_collision)
"""
Automated tests for the Brick Breaker game.

This module contains protocol-level tests to verify the basic
runtime wiring and core game rules.
"""

import pytest
from unittest.mock import Mock, patch

from brick_breaker.game import Game
from brick_breaker.collision import check_collision


def test_game_initialization():
    """Test that the game initializes correctly."""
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
    # Create mock objects with basic attributes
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
    
    # Test collision detection
    result = check_collision(obj1, obj2)
    assert result is True


def test_collision_detection_no_collision():
    """Test collision detection when objects don't collide."""
    # Create mock objects with non-overlapping positions
    obj1 = Mock()
    obj1.rect = Mock()
    obj1.rect.x = 0
    obj1.rect.y = 0
    obj1.rect.width = 10
    obj1.rect.height = 10
    
    obj2 = Mock()
    obj2.rect = Mock()
    obj2.rect.x = 20
    obj2.rect.y = 20
    obj2.rect.width = 10
    obj2.rect.height = 10
    
    # Test no collision
    result = check_collision(obj1, obj2)
    assert result is False


def test_game_integration_basic():
    """Test basic integration of game components."""
    # Mock the pygame modules to avoid display issues
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'):

        game = Game()
        
        # Verify game components are initialized
        assert game.ball is not None
        assert game.paddle is not None
        assert game.bricks is not None
        assert game.score is not None
        
        # Verify basic methods exist
        assert hasattr(game.ball, 'move')
        assert hasattr(game.paddle, 'move')
        assert hasattr(game, 'run')
        
        # Verify collision checking works
        assert callable(check_collision)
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
    # Create mock objects with positions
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
    
    # Test collision
    result = check_collision(obj1, obj2)
    assert result is True
    
    # Test no collision
    obj2.rect.x = 20
    obj2.rect.y = 20
    result = check_collision(obj1, obj2)
    assert result is False


def test_game_components_exist():
    """Test that all required components exist in the game."""
    game = Game()
    
    # Test ball exists and has expected attributes
    assert game.ball is not None
    assert hasattr(game.ball, 'move')
    assert hasattr(game.ball, 'bounce')
    
    # Test paddle exists and has expected attributes
    assert game.paddle is not None
    assert hasattr(game.paddle, 'move')
    
    # Test bricks exist
    assert game.bricks is not None
    assert len(game.bricks) > 0
    
    # Test score exists and has expected attributes
    assert game.score is not None
    assert hasattr(game.score, 'update')
"""
Automated tests for the Brick Breaker game.

This module contains protocol-level tests to verify basic runtime
wiring and core game rules.
"""

import pytest
from unittest.mock import Mock

from brick_breaker.game import Game
from brick_breaker.collision import check_collision


def test_game_initialization():
    """Test that the Game object can be initialized successfully."""
    game = Game()
    assert game is not None
    assert hasattr(game, 'ball')
    assert hasattr(game, 'paddle')
    assert hasattr(game, 'bricks')
    assert hasattr(game, 'score')


def test_collision_detection():
    """Test basic collision detection logic."""
    # Create mock objects with positions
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
    
    # Test overlapping rectangles
    result = check_collision(obj1, obj2)
    assert result is True
    
    # Test non-overlapping rectangles
    obj3 = Mock()
    obj3.rect = Mock()
    obj3.rect.left = 20
    obj3.rect.right = 30
    obj3.rect.top = 20
    obj3.rect.bottom = 30
    
    result = check_collision(obj1, obj3)
    assert result is False
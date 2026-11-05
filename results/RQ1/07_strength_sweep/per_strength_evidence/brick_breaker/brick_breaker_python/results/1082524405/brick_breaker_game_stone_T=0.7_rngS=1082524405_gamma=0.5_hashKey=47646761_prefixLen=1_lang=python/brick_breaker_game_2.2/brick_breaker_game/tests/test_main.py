"""
Automated tests for the Brick Breaker game.

This module contains protocol-compliant tests that verify
the basic runtime wiring and core game rules.
"""

import pytest
from brick_breaker.game import Game
from brick_breaker.collision import check_collision


def test_game_initialization():
    """Test that the game initializes without errors."""
    game = Game()
    assert game is not None


def test_game_run_method_exists():
    """Test that the game has a run method."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    # Create mock objects with basic properties
    class MockEntity:
        def __init__(self, x, y, width, height):
            self.x = x
            self.y = y
            self.width = width
            self.height = height
    
    # Test non-overlapping entities
    entity1 = MockEntity(0, 0, 10, 10)
    entity2 = MockEntity(15, 15, 10, 10)
    assert not check_collision(entity1, entity2)
    
    # Test overlapping entities
    entity3 = MockEntity(0, 0, 10, 10)
    entity4 = MockEntity(5, 5, 10, 10)
    assert check_collision(entity3, entity4)
    
    # Test edge touching entities
    entity5 = MockEntity(0, 0, 10, 10)
    entity6 = MockEntity(10, 0, 10, 10)
    assert check_collision(entity5, entity6)
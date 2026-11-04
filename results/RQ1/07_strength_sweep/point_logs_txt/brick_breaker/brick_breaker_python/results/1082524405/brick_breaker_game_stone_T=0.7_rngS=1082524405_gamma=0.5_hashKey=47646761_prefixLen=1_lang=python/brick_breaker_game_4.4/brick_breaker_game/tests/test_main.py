"""
Automated tests for the Brick Breaker game.

This module contains protocol-level tests ensuring basic runtime
wiring and core rule functionality work correctly.
"""

import pytest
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
    # Create mock objects with basic properties
    class MockRect:
        def __init__(self, x, y, width, height):
            self.x = x
            self.y = y
            self.width = width
            self.height = height
        
        @property
        def right(self):
            return self.x + self.width
            
        @property
        def left(self):
            return self.x
            
        @property
        def top(self):
            return self.y
            
        @property
        def bottom(self):
            return self.y + self.height
    
    # Test case 1: Colliding rectangles
    rect1 = MockRect(0, 0, 10, 10)
    rect2 = MockRect(5, 5, 10, 10)
    assert check_collision(rect1, rect2) is True
    
    # Test case 2: Non-colliding rectangles
    rect3 = MockRect(0, 0, 5, 5)
    rect4 = MockRect(10, 10, 5, 5)
    assert check_collision(rect3, rect4) is False
    
    # Test case 3: Edge touching (should be considered as collision)
    rect5 = MockRect(0, 0, 5, 5)
    rect6 = MockRect(5, 0, 5, 5)
    assert check_collision(rect5, rect6) is True
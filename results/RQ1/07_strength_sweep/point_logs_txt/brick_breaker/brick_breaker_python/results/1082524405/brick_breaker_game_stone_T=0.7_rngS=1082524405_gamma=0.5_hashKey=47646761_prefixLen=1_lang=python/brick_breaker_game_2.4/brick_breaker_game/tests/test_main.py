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
    # Create mock objects with simple bounding boxes
    class MockObject:
        def __init__(self, x, y, width, height):
            self.x = x
            self.y = y
            self.width = width
            self.height = height
        
        @property
        def rect(self):
            return (self.x, self.y, self.width, self.height)
    
    # Test overlapping rectangles
    obj1 = MockObject(0, 0, 10, 10)
    obj2 = MockObject(5, 5, 10, 10)
    assert check_collision(obj1.rect, obj2.rect) is True
    
    # Test non-overlapping rectangles
    obj3 = MockObject(0, 0, 5, 5)
    obj4 = MockObject(10, 10, 5, 5)
    assert check_collision(obj3.rect, obj4.rect) is False


def test_game_components_exist():
    """Test that Game has all required components."""
    game = Game()
    
    # Check that required attributes exist
    assert hasattr(game, 'ball')
    assert hasattr(game, 'paddle')
    assert hasattr(game, 'bricks')
    assert hasattr(game, 'score')
    
    # Check types
    from brick_breaker.ball import Ball
    from brick_breaker.paddle import Paddle
    from brick_breaker.brick import Brick
    from brick_breaker.score import Score
    
    assert isinstance(game.ball, Ball)
    assert isinstance(game.paddle, Paddle)
    assert isinstance(game.bricks, list)
    assert isinstance(game.score, Score)
    
    # Check that bricks are Brick instances
    for brick in game.bricks:
        assert isinstance(brick, Brick)
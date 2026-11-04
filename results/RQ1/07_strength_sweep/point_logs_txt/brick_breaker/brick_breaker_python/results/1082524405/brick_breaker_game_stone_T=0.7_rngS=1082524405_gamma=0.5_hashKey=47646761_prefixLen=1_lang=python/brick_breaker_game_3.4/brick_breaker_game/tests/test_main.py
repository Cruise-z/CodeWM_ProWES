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
        def bottom(self):
            return self.y + self.height
            
        @property
        def left(self):
            return self.x
            
        @property
        def top(self):
            return self.y
    
    # Create two rectangles that collide
    rect1 = MockRect(0, 0, 10, 10)
    rect2 = MockRect(5, 5, 10, 10)
    
    # Test collision
    assert check_collision(rect1, rect2) is True
    
    # Create two rectangles that don't collide
    rect3 = MockRect(0, 0, 5, 5)
    rect4 = MockRect(10, 10, 5, 5)
    
    # Test no collision
    assert check_collision(rect3, rect4) is False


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


def test_score_update_functionality():
    """Test basic score update functionality."""
    from brick_breaker.score import Score
    
    score = Score()
    
    # Initial score should be 0
    assert score.value == 0
    
    # Update score
    score.update(10)
    assert score.value == 10
    
    # Update again
    score.update(5)
    assert score.value == 15
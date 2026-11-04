"""
Automated tests for the Brick Breaker game.

This module contains protocol-level tests to verify basic runtime
wiring and core game rules such as collision detection.
"""

import pytest
from brick_breaker.game import Game
from brick_breaker.collision import check_collision


def test_game_initialization():
    """Test that the game can be initialized without errors."""
    game = Game()
    assert game is not None


def test_game_run_method_exists():
    """Test that the game has a run method."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    # Test with objects that should collide
    obj1 = {'x': 0, 'y': 0, 'width': 10, 'height': 10}
    obj2 = {'x': 5, 'y': 5, 'width': 10, 'height': 10}
    
    result = check_collision(obj1, obj2)
    assert result is True
    
    # Test with objects that should not collide
    obj3 = {'x': 0, 'y': 0, 'width': 10, 'height': 10}
    obj4 = {'x': 15, 'y': 15, 'width': 10, 'height': 10}
    
    result = check_collision(obj3, obj4)
    assert result is False


def test_collision_detection_edge_case():
    """Test collision detection with edge touching."""
    # Objects touching at edges should collide
    obj1 = {'x': 0, 'y': 0, 'width': 10, 'height': 10}
    obj2 = {'x': 10, 'y': 0, 'width': 10, 'height': 10}
    
    result = check_collision(obj1, obj2)
    assert result is True


def test_game_imports_correctly():
    """Test that all required modules can be imported."""
    from brick_breaker.game import Game
    from brick_breaker.ball import Ball
    from brick_breaker.paddle import Paddle
    from brick_breaker.brick import Brick
    from brick_breaker.collision import check_collision
    from brick_breaker.score import Score
    
    # Just verify we can create instances
    game = Game()
    ball = Ball(0, 0)
    paddle = Paddle(0, 0)
    brick = Brick(0, 0, 10, 10)
    score = Score()
    
    assert game is not None
    assert ball is not None
    assert paddle is not None
    assert brick is not None
    assert score is not None
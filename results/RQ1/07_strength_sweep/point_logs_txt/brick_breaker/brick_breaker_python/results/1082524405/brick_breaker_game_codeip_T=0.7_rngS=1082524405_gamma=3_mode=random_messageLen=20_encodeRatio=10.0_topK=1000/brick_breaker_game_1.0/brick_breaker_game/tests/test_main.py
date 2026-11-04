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
    """Test that the Game class can be initialized without errors."""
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
    
    # Test overlapping rectangles
    result = check_collision(obj1, obj2)
    assert result is True
    
    # Test non-overlapping rectangles
    obj2.rect.x = 20
    obj2.rect.y = 20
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
    
    # Touching at edges (should be considered colliding)
    obj2 = Mock()
    obj2.rect = Mock()
    obj2.rect.x = 10
    obj2.rect.y = 0
    obj2.rect.width = 10
    obj2.rect.height = 10
    result = check_collision(obj1, obj2)
    assert result is True
    
    # Touching at corners (should be considered colliding)
    obj2.rect.x = 10
    obj2.rect.y = 10
    result = check_collision(obj1, obj2)
    assert result is True


def test_game_runtime_wiring():
    """Test basic runtime wiring of game components."""
    # This test ensures the main game components can be imported and instantiated
    from brick_breaker.ball import Ball
    from brick_breaker.paddle import Paddle
    from brick_breaker.brick import Brick
    from brick_breaker.score import Score
    
    # Test instantiation of all core components
    ball = Ball(100, 100)
    paddle = Paddle(200, 300)
    brick = Brick(150, 150, 50, 20)
    score = Score()
    
    # Verify basic properties
    assert ball.x == 100
    assert ball.y == 100
    assert paddle.x == 200
    assert paddle.y == 300
    assert brick.x == 150
    assert brick.y == 150
    assert brick.width == 50
    assert brick.height == 20
    assert score.points == 0
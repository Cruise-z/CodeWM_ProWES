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
    # Test with two rectangles that don't collide
    rect1 = (0, 0, 10, 10)
    rect2 = (15, 15, 10, 10)
    assert not check_collision(rect1, rect2)

    # Test with two rectangles that do collide
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 10, 10)
    assert check_collision(rect1, rect2)

    # Test with identical rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (0, 0, 10, 10)
    assert check_collision(rect1, rect2)


def test_collision_detection_edge_cases():
    """Test edge cases for collision detection."""
    # Rectangles touching at edges
    rect1 = (0, 0, 10, 10)
    rect2 = (10, 0, 10, 10)  # Adjacent on right
    assert check_collision(rect1, rect2)

    rect1 = (0, 0, 10, 10)
    rect2 = (0, 10, 10, 10)  # Adjacent below
    assert check_collision(rect1, rect2)

    # One rectangle inside another
    rect1 = (0, 0, 20, 20)
    rect2 = (5, 5, 10, 10)
    assert check_collision(rect1, rect2)

    # Rectangles with negative coordinates
    rect1 = (-10, -10, 10, 10)
    rect2 = (-5, -5, 10, 10)
    assert check_collision(rect1, rect2)
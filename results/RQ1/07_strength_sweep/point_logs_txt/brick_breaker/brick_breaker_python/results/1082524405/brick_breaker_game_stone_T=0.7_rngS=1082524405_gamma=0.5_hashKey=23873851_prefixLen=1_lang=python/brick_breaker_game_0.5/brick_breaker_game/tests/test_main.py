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
    # Create mock rectangles for testing
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 10, 10)
    
    # Test overlapping rectangles
    assert check_collision(rect1, rect2) is True
    
    # Test non-overlapping rectangles
    rect3 = (20, 20, 10, 10)
    assert check_collision(rect1, rect3) is False


def test_collision_detection_edge_cases():
    """Test edge cases for collision detection."""
    # Touching edges should count as collision
    rect1 = (0, 0, 10, 10)
    rect2 = (10, 0, 10, 10)  # Adjacent on right
    assert check_collision(rect1, rect2) is True
    
    # Touching corners should count as collision
    rect3 = (0, 0, 10, 10)
    rect4 = (10, 10, 10, 10)  # Touching at corner
    assert check_collision(rect3, rect4) is True
    
    # Completely separate rectangles
    rect5 = (0, 0, 5, 5)
    rect6 = (15, 15, 5, 5)
    assert check_collision(rect5, rect6) is False
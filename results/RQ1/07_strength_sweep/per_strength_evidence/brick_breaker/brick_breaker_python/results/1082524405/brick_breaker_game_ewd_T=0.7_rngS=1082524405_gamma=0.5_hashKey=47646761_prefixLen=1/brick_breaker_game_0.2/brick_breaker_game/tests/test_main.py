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
    # Create simple test objects
    ball_x, ball_y = 100, 100
    ball_radius = 10
    brick_x, brick_y = 90, 90
    brick_width, brick_height = 50, 20
    
    # Check if collision occurs
    collision = check_collision(
        ball_x, ball_y, ball_radius,
        brick_x, brick_y, brick_width, brick_height
    )
    
    assert collision is True


def test_collision_detection_no_collision():
    """Test that no collision is detected when objects are far apart."""
    # Create test objects that are far apart
    ball_x, ball_y = 100, 100
    ball_radius = 10
    brick_x, brick_y = 200, 200
    brick_width, brick_height = 50, 20
    
    # Check if collision occurs
    collision = check_collision(
        ball_x, ball_y, ball_radius,
        brick_x, brick_y, brick_width, brick_height
    )
    
    assert collision is False
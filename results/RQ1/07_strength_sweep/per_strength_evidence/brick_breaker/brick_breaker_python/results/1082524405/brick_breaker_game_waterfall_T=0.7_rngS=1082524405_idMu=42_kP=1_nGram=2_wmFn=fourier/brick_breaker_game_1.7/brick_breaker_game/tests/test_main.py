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
    # Create mock objects for testing collision
    # Since we're testing pure logic, we'll directly test the function
    
    # Test case 1: Ball collides with paddle
    ball_x, ball_y = 100, 200
    paddle_x, paddle_y = 90, 200
    ball_radius = 10
    paddle_width, paddle_height = 80, 10
    
    # Collision should occur when ball is near paddle
    result = check_collision(
        ball_x, ball_y, ball_radius,
        paddle_x, paddle_y, paddle_width, paddle_height
    )
    assert result is True
    
    # Test case 2: No collision
    ball_x, ball_y = 100, 100
    paddle_x, paddle_y = 90, 200
    
    result = check_collision(
        ball_x, ball_y, ball_radius,
        paddle_x, paddle_y, paddle_width, paddle_height
    )
    assert result is False


def test_collision_detection_edge_cases():
    """Test edge cases for collision detection."""
    # Test exact contact points
    ball_x, ball_y = 100, 100
    paddle_x, paddle_y = 100, 110
    ball_radius = 10
    paddle_width, paddle_height = 80, 10
    
    # Should collide at the very edge
    result = check_collision(
        ball_x, ball_y, ball_radius,
        paddle_x, paddle_y, paddle_width, paddle_height
    )
    assert result is True
    
    # Test with negative coordinates
    ball_x, ball_y = -10, -10
    paddle_x, paddle_y = -20, -20
    ball_radius = 5
    paddle_width, paddle_height = 30, 30
    
    result = check_collision(
        ball_x, ball_y, ball_radius,
        paddle_x, paddle_y, paddle_width, paddle_height
    )
    assert result is True
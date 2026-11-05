"""
Automated tests for the Brick Breaker game.

This module contains protocol-level tests to verify basic runtime
wiring and core game rules such as collision detection.
"""

import pytest
from brick_breaker.game import Game
from brick_breaker.collision import check_collision


def test_game_initialization():
    """Test that the game initializes correctly."""
    game = Game()
    assert game is not None
    assert hasattr(game, 'ball')
    assert hasattr(game, 'paddle')
    assert hasattr(game, 'bricks')
    assert hasattr(game, 'score')


def test_basic_runtime_wiring():
    """Test basic runtime wiring by ensuring game can be instantiated and run."""
    # This test verifies that the game can be initialized and that
    # the basic structure is in place without actually running the full game loop
    game = Game()
    
    # Verify all expected components exist
    assert game.ball is not None
    assert game.paddle is not None
    assert game.bricks is not None
    assert game.score is not None


def test_collision_detection():
    """Test the collision detection logic."""
    # Create mock objects to test collision logic
    # Since we're testing pure logic, we don't need actual pygame objects
    
    # Test case 1: Ball collides with paddle
    ball_x, ball_y = 100, 300
    paddle_x, paddle_y = 90, 310
    paddle_width, paddle_height = 100, 10
    ball_radius = 5
    
    # Collision should occur when ball is near paddle
    result = check_collision(ball_x, ball_y, ball_radius, 
                           paddle_x, paddle_y, paddle_width, paddle_height)
    assert result is True
    
    # Test case 2: Ball does not collide with paddle
    ball_x, ball_y = 100, 200
    paddle_x, paddle_y = 90, 310
    paddle_width, paddle_height = 100, 10
    ball_radius = 5
    
    # No collision should occur
    result = check_collision(ball_x, ball_y, ball_radius, 
                           paddle_x, paddle_y, paddle_width, paddle_height)
    assert result is False
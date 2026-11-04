"""
Automated tests for the Brick Breaker game.

This module contains protocol-level tests to verify basic runtime
wiring and core game rules such as collision detection.
"""

import pygame
from brick_breaker.game import Game
from brick_breaker.collision import check_collision


def test_game_initialization():
    """Test that the game initializes correctly."""
    # Initialize pygame before creating game instance
    pygame.init()
    
    try:
        game = Game()
        assert game is not None
        assert hasattr(game, 'ball')
        assert hasattr(game, 'paddle')
        assert hasattr(game, 'bricks')
        assert hasattr(game, 'score')
    finally:
        pygame.quit()


def test_collision_detection():
    """Test basic collision detection logic."""
    # Create simple test case
    ball_x, ball_y = 100, 100
    ball_radius = 10
    brick_x, brick_y = 90, 90
    brick_width, brick_height = 50, 20
    
    # Check collision when ball is overlapping brick
    collision = check_collision(
        ball_x, ball_y, ball_radius,
        brick_x, brick_y, brick_width, brick_height
    )
    assert collision is True
    
    # Check no collision when ball is far from brick
    ball_x, ball_y = 200, 200
    collision = check_collision(
        ball_x, ball_y, ball_radius,
        brick_x, brick_y, brick_width, brick_height
    )
    assert collision is False


def test_game_run_method_exists():
    """Test that the game has a run method."""
    pygame.init()
    
    try:
        game = Game()
        assert hasattr(game, 'run')
        assert callable(getattr(game, 'run'))
    finally:
        pygame.quit()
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
    # Create mock objects for testing collision logic
    # Since we're testing pure logic, we don't need actual pygame objects
    
    # Test case 1: Ball collides with a brick
    ball_rect = pygame.Rect(100, 100, 10, 10)
    brick_rect = pygame.Rect(105, 105, 50, 20)
    
    collision = check_collision(ball_rect, brick_rect)
    assert collision is True
    
    # Test case 2: Ball does not collide with a brick
    ball_rect = pygame.Rect(100, 100, 10, 10)
    brick_rect = pygame.Rect(150, 150, 50, 20)
    
    collision = check_collision(ball_rect, brick_rect)
    assert collision is False
    
    # Test case 3: Ball collides with paddle
    ball_rect = pygame.Rect(50, 380, 10, 10)
    paddle_rect = pygame.Rect(40, 390, 100, 10)
    
    collision = check_collision(ball_rect, paddle_rect)
    assert collision is True


def test_game_run_method_exists():
    """Test that the game has a run method."""
    pygame.init()
    
    try:
        game = Game()
        assert hasattr(game, 'run')
        assert callable(getattr(game, 'run'))
    finally:
        pygame.quit()
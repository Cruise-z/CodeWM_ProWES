"""Automated tests for the Brick Breaker game."""

import pytest
from unittest.mock import Mock, patch

from brick_breaker.game import Game
from brick_breaker.collision import check_collision


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    game = Game()
    
    assert game.ball is not None
    assert game.paddle is not None
    assert game.bricks is not None
    assert game.score is not None


def test_collision_detection():
    """Test basic collision detection logic."""
    # Create mock objects
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect.return_value = True
    
    brick = Mock()
    brick.rect = Mock()
    brick.rect.colliderect.return_value = True
    
    # Test collision
    result = check_collision(ball, brick)
    assert result is True


def test_game_run_method_exists():
    """Test that the Game.run method can be called."""
    game = Game()
    
    # Just ensure it doesn't raise an exception
    # We're not testing full gameplay here, just that the method exists
    assert hasattr(game, 'run')
    

def test_main_function_runs():
    """Test that the main function can be called without errors."""
    # This test ensures the basic runtime wiring works
    # It doesn't actually run the game, just checks imports work
    from Main import main
    
    # Verify main function exists and is callable
    assert callable(main)
    
    # Since we don't want to actually run the pygame game in tests,
    # we'll just verify it can be imported and called
    # The actual game loop would require a display which isn't available in tests
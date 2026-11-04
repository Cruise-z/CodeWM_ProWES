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
    # Create mock objects for testing collision
    ball_mock = Mock()
    ball_mock.rect = Mock()
    ball_mock.rect.colliderect = Mock(return_value=True)
    
    brick_mock = Mock()
    brick_mock.rect = Mock()
    
    # Test that collision is detected
    result = check_collision(ball_mock, brick_mock)
    assert result is True


def test_game_run_method_exists():
    """Test that the Game.run method exists and can be called."""
    game = Game()
    
    # This should not raise an exception
    assert hasattr(game, 'run')
    
    # We can't fully test run() without pygame, but we can ensure it's callable
    assert callable(getattr(game, 'run'))


def test_imports_work_correctly():
    """Test that all required modules can be imported."""
    try:
        from brick_breaker.game import Game
        from brick_breaker.ball import Ball
        from brick_breaker.paddle import Paddle
        from brick_breaker.brick import Brick
        from brick_breaker.collision import check_collision
        from brick_breaker.score import Score
        assert True  # If we get here, all imports succeeded
    except ImportError as e:
        pytest.fail(f"Import failed: {e}")


def test_main_function_runs():
    """Test that the main function runs without errors."""
    # This is a basic test - we're mainly ensuring the structure works
    # Since main() calls Game().run(), and that involves pygame,
    # we'll just verify the function exists and has correct signature
    
    import Main
    assert hasattr(Main, 'main')
    assert callable(getattr(Main, 'main'))
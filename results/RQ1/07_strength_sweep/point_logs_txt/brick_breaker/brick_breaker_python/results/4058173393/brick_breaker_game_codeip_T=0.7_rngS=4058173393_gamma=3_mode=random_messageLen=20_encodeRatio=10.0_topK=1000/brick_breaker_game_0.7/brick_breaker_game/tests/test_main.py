"""Automated tests for the brick breaker game protocol compliance."""

import sys
from unittest.mock import Mock, patch

# Test that we can import the game module
try:
    from brick_breaker.game import Game
    from brick_breaker.collision import check_collision
except ImportError as e:
    print(f"Import error: {e}")
    sys.exit(1)


def test_game_initialization():
    """Test that the Game class can be instantiated."""
    game = Game()
    assert game is not None
    assert hasattr(game, 'run')


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    assert callable(getattr(game, 'run', None))


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    # Create mock objects for testing
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=True)
    
    brick = Mock()
    brick.rect = Mock()
    brick.rect.colliderect = Mock(return_value=True)
    
    # Test that collision detection works
    result = check_collision(ball, brick)
    assert result is True


def test_collision_detection_no_collision():
    """Test collision detection when there is no collision."""
    # Create mock objects for testing
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=False)
    
    brick = Mock()
    brick.rect = Mock()
    brick.rect.colliderect = Mock(return_value=False)
    
    # Test that collision detection works
    result = check_collision(ball, brick)
    assert result is False


def test_runtime_wiring():
    """Test that the main function can be called without errors."""
    try:
        from Main import main
        result = main()
        assert result == "Game finished"
    except Exception as e:
        print(f"Runtime wiring test failed: {e}")
        raise
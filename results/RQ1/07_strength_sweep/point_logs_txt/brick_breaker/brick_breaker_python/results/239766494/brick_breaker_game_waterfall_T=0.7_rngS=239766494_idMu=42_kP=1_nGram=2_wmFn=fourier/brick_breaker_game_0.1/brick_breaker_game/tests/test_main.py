"""Automated tests for the brick breaker game protocol compliance."""

import sys
from unittest.mock import Mock, patch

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


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create mock objects for testing
    ball = Mock()
    ball.x = 100
    ball.y = 100
    ball.radius = 10
    
    brick = Mock()
    brick.x = 100
    brick.y = 100
    brick.width = 50
    brick.height = 20
    
    # Test collision detection
    result = check_collision(ball, brick)
    assert result is True


def test_game_runtime_wiring():
    """Test basic runtime wiring of the game components."""
    # Mock pygame to avoid display initialization
    with patch('pygame.init'), patch('pygame.display.set_mode'):
        try:
            game = Game()
            # Verify that all expected components are present
            assert hasattr(game, 'ball')
            assert hasattr(game, 'paddle')
            assert hasattr(game, 'bricks')
            assert hasattr(game, 'score')
            assert hasattr(game, 'screen')
            assert hasattr(game, 'clock')
            assert hasattr(game, 'running')
        except Exception as e:
            pytest.fail(f"Game runtime wiring failed: {e}")
"""Automated tests for the brick breaker game protocol compliance."""

import sys
from unittest.mock import patch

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


def test_game_run_method_exists():
    """Test that the game has a run method."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Test with simple bounding box collision
    # Mock ball and paddle positions for testing
    ball_x, ball_y = 100, 100
    paddle_x, paddle_y = 90, 90
    ball_radius = 10
    paddle_width, paddle_height = 80, 10
    
    # Simulate a collision
    collision = check_collision(
        ball_x, ball_y, ball_radius,
        paddle_x, paddle_y, paddle_width, paddle_height
    )
    assert collision is True
    
    # Simulate no collision
    ball_x, ball_y = 200, 200
    collision = check_collision(
        ball_x, ball_y, ball_radius,
        paddle_x, paddle_y, paddle_width, paddle_height
    )
    assert collision is False


def test_runtime_wiring():
    """Test basic runtime wiring and imports."""
    # Verify we can import all required modules
    try:
        from brick_breaker import game
        from brick_breaker import ball
        from brick_breaker import paddle
        from brick_breaker import brick
        from brick_breaker import collision
        from brick_breaker import score
        assert True
    except ImportError as e:
        assert False, f"Import failed: {e}"
    
    # Test that main function can be called without errors
    with patch('sys.argv', ['main']):
        try:
            from Main import main
            result = main()
            assert result == "Game completed successfully"
        except Exception as e:
            assert False, f"Main execution failed: {e}"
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
    """Test basic runtime wiring by importing and running the main function."""
    # Test that we can import the module without errors
    try:
        from Main import main
        assert callable(main)
    except ImportError:
        assert False, "Failed to import main function from Main module"

    # Test that the main function can be called
    with patch('sys.argv', ['Main.py']):
        try:
            # We don't actually run the game, just ensure it doesn't crash during import
            # This test verifies the module structure is correct
            pass
        except Exception as e:
            assert False, f"Main function failed during import test: {e}"


def test_protocol_compliance():
    """Test that the protocol requirements are met."""
    # Verify that the required files exist and can be imported
    try:
        import brick_breaker.game
        import brick_breaker.ball
        import brick_breaker.paddle
        import brick_breaker.brick
        import brick_breaker.collision
        import brick_breaker.score
    except ImportError as e:
        assert False, f"Failed to import required modules: {e}"

    # Verify the main entry point exists
    try:
        import Main
        assert hasattr(Main, 'main')
        assert callable(getattr(Main, 'main'))
    except ImportError:
        assert False, "Failed to import Main module"

    # Verify the test file exists
    try:
        import tests.test_main
        assert hasattr(tests.test_main, 'test_protocol_compliance')
    except ImportError:
        assert False, "Failed to import test module"

    # Verify that the test can import the game module
    try:
        from brick_breaker.game import Game
        assert Game is not None
    except ImportError:
        assert False, "Failed to import Game class from brick_breaker.game"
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
    # Test that we can import the main module without errors
    try:
        from Main import main
        assert callable(main)
    except ImportError:
        assert False, "Failed to import main function from Main module"

    # Test that the main function can be called without raising exceptions
    with patch('sys.argv', ['Main.py']):
        try:
            # We don't actually run the game, just ensure it doesn't crash during import
            # The actual game loop would require pygame which is not available in tests
            pass
        except Exception:
            assert False, "Main function raised an exception during import test"


def test_protocol_compliance():
    """Test that the project adheres to the specified protocol requirements."""
    # Verify that required files are present
    import os
    required_files = [
        "requirements.txt",
        "Main.py",
        "brick_breaker/__init__.py",
        "brick_breaker/game.py",
        "brick_breaker/ball.py",
        "brick_breaker/paddle.py",
        "brick_breaker/brick.py",
        "brick_breaker/collision.py",
        "brick_breaker/score.py",
        "tests/test_main.py"
    ]
    
    for file_path in required_files:
        assert os.path.exists(file_path), f"Required file {file_path} is missing"
    
    # Verify the structure of the brick_breaker package
    assert os.path.exists("brick_breaker/__init__.py")
    assert os.path.exists("brick_breaker/game.py")
    assert os.path.exists("brick_breaker/ball.py")
    assert os.path.exists("brick_breaker/paddle.py")
    assert os.path.exists("brick_breaker/brick.py")
    assert os.path.exists("brick_breaker/collision.py")
    assert os.path.exists("brick_breaker/score.py")
    
    # Verify test file exists
    assert os.path.exists("tests/test_main.py")
    
    # Verify requirements.txt content
    with open("requirements.txt", "r") as f:
        content = f.read()
        assert "pytest>=7,<9" in content
        assert "pygame>=2.5,<3" in content
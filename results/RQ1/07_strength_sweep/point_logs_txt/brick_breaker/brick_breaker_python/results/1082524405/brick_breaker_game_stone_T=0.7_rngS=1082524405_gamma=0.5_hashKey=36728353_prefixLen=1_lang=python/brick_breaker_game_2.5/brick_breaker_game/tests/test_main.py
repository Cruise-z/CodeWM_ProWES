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
    # Test with simple rectangle collision
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 10, 10)
    result = check_collision(rect1, rect2)
    assert result is True

    # Test non-colliding rectangles
    rect3 = (0, 0, 5, 5)
    rect4 = (10, 10, 5, 5)
    result = check_collision(rect3, rect4)
    assert result is False


def test_runtime_wiring():
    """Test basic runtime wiring of the application."""
    # Mock pygame.quit to avoid actual exit
    with patch('sys.exit') as mock_exit:
        # Try to import and run main function
        try:
            from Main import main
            result = main()
            assert result == "Game completed successfully"
        except Exception:
            # If we can't import main directly, test via subprocess
            import subprocess
            result = subprocess.run(
                [sys.executable, 'Main.py'],
                capture_output=True,
                text=True,
                timeout=10
            )
            assert result.returncode == 0
            assert "Game completed successfully" in result.stdout
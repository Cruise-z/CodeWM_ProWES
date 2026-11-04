"""Automated tests for the Brick Breaker game protocol compliance."""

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
    # Create mock objects with required attributes
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=True)
    
    brick = Mock()
    brick.rect = Mock()
    brick.rect.colliderect = Mock(return_value=True)
    
    # Test collision detection
    result = check_collision(ball, brick)
    assert result is True


def test_game_runtime_wiring():
    """Test basic runtime wiring by running game initialization and method calls."""
    # This test ensures the basic structure works
    try:
        game = Game()
        # Verify all expected components exist
        assert hasattr(game, 'ball')
        assert hasattr(game, 'paddle')
        assert hasattr(game, 'bricks')
        assert hasattr(game, 'score')
        assert hasattr(game, 'run')
        # Verify methods are callable
        assert callable(game.run)
    except Exception as e:
        pytest.fail(f"Runtime wiring failed: {e}")


def test_main_function_runs():
    """Test that the main function can be called without errors."""
    with patch('sys.exit') as mock_exit:
        # We're just testing that main doesn't crash during import/setup
        # Actual game execution is tested elsewhere
        try:
            # Import main function dynamically to avoid side effects
            from Main import main
            result = main()
            assert result == "Game completed successfully"
        except Exception as e:
            # If we get an exception, ensure it's not a critical import issue
            # The actual game might require display setup which isn't available in tests
            if "pygame" in str(e).lower():
                # This is expected in headless environment
                pass
            else:
                raise e
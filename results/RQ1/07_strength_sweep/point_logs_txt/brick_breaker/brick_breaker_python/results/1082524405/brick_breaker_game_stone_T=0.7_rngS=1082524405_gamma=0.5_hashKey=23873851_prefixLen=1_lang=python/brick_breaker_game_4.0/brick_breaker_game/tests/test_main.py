"""Automated tests for the Brick Breaker game protocol compliance."""

import sys
from pathlib import Path

# Add the project root to Python path to allow imports
project_root = Path(__file__).parent.parent
sys.path.insert(0, str(project_root))

from brick_breaker.game import Game
from brick_breaker.collision import check_collision


def test_game_initialization():
    """Test that the Game object can be instantiated successfully."""
    game = Game()
    assert game is not None


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    # Test with simple rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 10, 10)
    
    result = check_collision(rect1, rect2)
    assert result is True


def test_collision_detection_no_collision():
    """Test collision detection when objects don't collide."""
    rect1 = (0, 0, 10, 10)
    rect2 = (15, 15, 10, 10)
    
    result = check_collision(rect1, rect2)
    assert result is False


def test_game_imports_correctly():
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
"""Automated tests for the Brick Breaker game protocol compliance."""

import sys
from pathlib import Path

# Add the project root to Python path to allow imports
project_root = Path(__file__).parent.parent
sys.path.insert(0, str(project_root))

from brick_breaker.game import Game
from brick_breaker.collision import check_collision


def test_game_initialization():
    """Test that the game can be initialized successfully."""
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
    
    # Test with non-overlapping rectangles
    rect3 = (0, 0, 5, 5)
    rect4 = (10, 10, 5, 5)
    result = check_collision(rect3, rect4)
    assert result is False
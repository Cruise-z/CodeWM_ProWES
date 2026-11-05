"""Automated tests for the Brick Breaker game protocol compliance."""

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


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    # Create mock objects with basic attributes
    obj1 = Mock()
    obj1.rect = Mock()
    obj1.rect.x = 0
    obj1.rect.y = 0
    obj1.rect.width = 10
    obj1.rect.height = 10
    
    obj2 = Mock()
    obj2.rect = Mock()
    obj2.rect.x = 5
    obj2.rect.y = 5
    obj2.rect.width = 10
    obj2.rect.height = 10
    
    # Test collision
    result = check_collision(obj1, obj2)
    assert result is True


def test_collision_detection_no_collision():
    """Test collision detection when objects don't collide."""
    # Create mock objects with non-overlapping positions
    obj1 = Mock()
    obj1.rect = Mock()
    obj1.rect.x = 0
    obj1.rect.y = 0
    obj1.rect.width = 10
    obj1.rect.height = 10
    
    obj2 = Mock()
    obj2.rect = Mock()
    obj2.rect.x = 20
    obj2.rect.y = 20
    obj2.rect.width = 10
    obj2.rect.height = 10
    
    # Test no collision
    result = check_collision(obj1, obj2)
    assert result is False


def test_runtime_wiring():
    """Test that the main entry point can be called without errors."""
    try:
        from Main import main
        result = main()
        assert result == "Game finished"
    except Exception as e:
        pytest.fail(f"Runtime wiring failed: {e}")


if __name__ == "__main__":
    # Run tests if script is executed directly
    test_game_initialization()
    test_game_run_method_exists()
    test_collision_detection_basic()
    test_collision_detection_no_collision()
    test_runtime_wiring()
    print("All tests passed!")
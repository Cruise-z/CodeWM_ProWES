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
    
    # Test collision detection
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
    """Test that the main entry point works correctly."""
    # Mock the Game class to avoid actual pygame initialization
    with patch('brick_breaker.game.Game') as mock_game_class:
        # Create a mock game instance
        mock_game_instance = Mock()
        mock_game_class.return_value = mock_game_instance
        
        # Import and call main function
        from Main import main
        
        result = main()
        
        # Verify the game was instantiated and run
        mock_game_class.assert_called_once()
        mock_game_instance.run.assert_called_once()
        assert result == "Game finished"
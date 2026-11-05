"""Test suite for the brick breaker game protocol compliance."""

import sys
from unittest.mock import Mock, patch

from brick_breaker.game import Game
from brick_breaker.collision import check_collision


def test_game_initialization():
    """Test that the game initializes correctly."""
    game = Game()
    
    # Verify game components are initialized
    assert game.ball is not None
    assert game.paddle is not None
    assert game.bricks is not None
    assert game.score is not None


def test_game_run_method_exists():
    """Test that the game run method exists and is callable."""
    game = Game()
    
    # Verify run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    # Create mock objects for testing
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=True)
    
    brick = Mock()
    brick.rect = Mock()
    brick.rect.colliderect = Mock(return_value=True)
    
    # Test collision detection
    result = check_collision(ball, brick)
    assert result is True


def test_collision_detection_no_collision():
    """Test collision detection when no collision occurs."""
    # Create mock objects for testing
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=False)
    
    brick = Mock()
    brick.rect = Mock()
    brick.rect.colliderect = Mock(return_value=False)
    
    # Test no collision detection
    result = check_collision(ball, brick)
    assert result is False


def test_runtime_wiring():
    """Test basic runtime wiring of the application."""
    # Mock pygame initialization to avoid display issues
    with patch('pygame.init') as mock_init, \
         patch('pygame.display.set_mode') as mock_display, \
         patch('pygame.time.Clock') as mock_clock:
        
        # Setup mocks
        mock_init.return_value = None
        mock_display.return_value = Mock()
        mock_clock.return_value = Mock()
        
        # Test that we can create and run the game without errors
        try:
            game = Game()
            # We don't actually run the game, just verify it can be instantiated
            assert game is not None
            assert isinstance(game, Game)
        except Exception as e:
            pytest.fail(f"Game instantiation failed: {e}")

        # Verify the main function can be called without exceptions
        try:
            from Main import main
            result = main()
            assert result == "Game completed successfully"
        except Exception as e:
            pytest.fail(f"Main function failed: {e}")
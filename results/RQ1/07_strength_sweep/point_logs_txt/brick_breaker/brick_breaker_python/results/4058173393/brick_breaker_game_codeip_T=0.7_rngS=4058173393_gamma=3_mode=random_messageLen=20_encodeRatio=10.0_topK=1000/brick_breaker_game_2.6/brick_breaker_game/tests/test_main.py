"""Test suite for the Brick Breaker game protocol compliance."""

import sys
from unittest.mock import Mock, patch

# Import the modules we need to test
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
    """Test that the game has a run method."""
    game = Game()
    
    # Verify run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create mock objects for testing
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=True)
    
    paddle = Mock()
    paddle.rect = Mock()
    
    # Test collision detection
    result = check_collision(ball, paddle)
    assert result is True
    
    # Test no collision
    ball.rect.colliderect.return_value = False
    result = check_collision(ball, paddle)
    assert result is False


def test_runtime_wiring():
    """Test that the main function can be called without errors."""
    # Mock the Game class to avoid actual pygame initialization
    with patch('brick_breaker.game.Game') as mock_game_class:
        # Create a mock game instance
        mock_game_instance = Mock()
        mock_game_class.return_value = mock_game_instance
        
        # Import and call main
        from Main import main
        result = main()
        
        # Verify the game was instantiated and run
        mock_game_class.assert_called_once()
        mock_game_instance.run.assert_called_once()
        
        # Verify return value
        assert result == "Game finished"
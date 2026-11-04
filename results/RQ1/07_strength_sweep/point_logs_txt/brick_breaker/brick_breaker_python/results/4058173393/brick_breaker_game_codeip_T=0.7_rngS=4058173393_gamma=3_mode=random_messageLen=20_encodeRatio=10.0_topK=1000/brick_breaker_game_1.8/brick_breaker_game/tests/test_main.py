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
    
    paddle = Mock()
    paddle.rect = Mock()
    
    # Test collision detection
    result = check_collision(ball, paddle)
    assert result is True


def test_collision_detection_no_collision():
    """Test collision detection when no collision occurs."""
    # Create mock objects for testing
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=False)
    
    paddle = Mock()
    paddle.rect = Mock()
    
    # Test collision detection
    result = check_collision(ball, paddle)
    assert result is False


def test_runtime_wiring():
    """Test basic runtime wiring of the application."""
    # Mock pygame to avoid display initialization
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock') as mock_clock:
        
        # Mock the clock tick method to avoid delays
        mock_clock.return_value.tick.return_value = 0
        
        # Mock game loop to prevent actual execution
        with patch.object(Game, 'run') as mock_run:
            # Import and run main function
            from Main import main
            
            # Capture stdout
            with patch('sys.stdout') as mock_stdout:
                result = main()
                
                # Verify main function returns expected string
                assert result == "Game completed successfully"
                
                # Verify run method was called
                mock_run.assert_called_once()
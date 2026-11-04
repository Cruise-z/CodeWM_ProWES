"""Automated tests for the Brick Breaker game protocol compliance."""

import sys
from unittest.mock import Mock, patch

from brick_breaker.game import Game
from brick_breaker.collision import check_collision


def test_game_initialization():
    """Test that the Game object can be initialized successfully."""
    game = Game()
    assert game is not None


def test_game_run_returns_string():
    """Test that the Game.run() method returns a string."""
    # We're doing a basic test here since we don't want to run the full game loop
    # in our test environment
    game = Game()
    
    # Mock the pygame display to avoid opening a window
    with patch('pygame.display.set_mode') as mock_display:
        mock_display.return_value = Mock()
        
        # Mock other pygame dependencies
        with patch('pygame.init'):
            with patch('pygame.time.Clock') as mock_clock:
                mock_clock_instance = Mock()
                mock_clock.return_value = mock_clock_instance
                
                # Mock event handling to avoid hanging
                with patch('pygame.event.get') as mock_events:
                    mock_events.return_value = []
                    
                    # Mock the main game loop to exit immediately
                    with patch.object(game, '_update_game_state') as mock_update:
                        mock_update.return_value = False  # Exit condition
                        
                        result = game.run()
                        
                        # Verify the result is a string (as specified in the interface)
                        assert isinstance(result, str)


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Test collision between two rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 10, 10)
    
    # This should detect a collision
    assert check_collision(rect1, rect2) is True
    
    # Test no collision
    rect3 = (0, 0, 10, 10)
    rect4 = (15, 15, 10, 10)
    
    assert check_collision(rect3, rect4) is False


def test_protocol_runtime_wiring():
    """Test that the runtime entry point works correctly."""
    # This tests that the main function properly instantiates and runs the game
    with patch('sys.exit') as mock_exit:
        with patch('brick_breaker.game.Game') as mock_game_class:
            # Setup mock game instance
            mock_game_instance = Mock()
            mock_game_instance.run.return_value = "success"
            mock_game_class.return_value = mock_game_instance
            
            # Import and run main function
            from Main import main
            result = main()
            
            # Verify the correct calls were made
            assert result == "success"
            mock_game_class.assert_called_once()
            mock_game_instance.run.assert_called_once()
            mock_exit.assert_called_once_with(0)
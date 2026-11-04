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


def test_game_runtime_wiring():
    """Test basic runtime wiring of the game components."""
    # This test ensures the main game components can be imported and instantiated
    try:
        from brick_breaker.ball import Ball
        from brick_breaker.paddle import Paddle
        from brick_breaker.brick import Brick
        from brick_breaker.score import Score
        
        # Verify we can create instances of core components
        ball = Ball(100, 100)
        paddle = Paddle(200, 300)
        brick = Brick(150, 200, 50, 20)
        score = Score()
        
        # Verify basic properties
        assert ball.x == 100
        assert ball.y == 100
        assert paddle.x == 200
        assert paddle.y == 300
        assert brick.x == 150
        assert brick.y == 200
        assert brick.width == 50
        assert brick.height == 20
        assert score.points == 0
        
    except ImportError as e:
        pytest.fail(f"Failed to import game components: {e}")
    except Exception as e:
        pytest.fail(f"Unexpected error during runtime wiring test: {e}")


def test_main_function_runs():
    """Test that the main function runs without throwing exceptions."""
    # We'll test this by mocking the Game.run() method to avoid actual pygame initialization
    with patch('brick_breaker.game.Game') as mock_game_class:
        mock_game_instance = Mock()
        mock_game_class.return_value = mock_game_instance
        mock_game_instance.run.return_value = None
        
        # Import main function and run it
        from Main import main
        result = main()
        
        # Verify the expected result
        assert result == "Game completed successfully"
        
        # Verify that Game was instantiated and run called
        mock_game_class.assert_called_once()
        mock_game_instance.run.assert_called_once()
"""Automated tests for the brick breaker game protocol compliance."""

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
    """Test that the game has a run method."""
    game = Game()
    
    # Verify run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Test with mock objects
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=True)
    
    paddle = Mock()
    paddle.rect = Mock()
    paddle.rect.colliderect = Mock(return_value=False)
    
    # Test collision between ball and paddle
    result = check_collision(ball, paddle)
    assert result is True
    
    # Test no collision
    ball.rect.colliderect.return_value = False
    result = check_collision(ball, paddle)
    assert result is False


def test_runtime_wiring():
    """Test basic runtime wiring and imports."""
    # Verify we can import all required modules
    try:
        from brick_breaker.game import Game
        from brick_breaker.ball import Ball
        from brick_breaker.paddle import Paddle
        from brick_breaker.brick import Brick
        from brick_breaker.collision import check_collision
        from brick_breaker.score import Score
        
        # Verify we can create instances
        game = Game()
        ball = Ball()
        paddle = Paddle()
        brick = Brick()
        score = Score()
        
        # Verify basic functionality
        assert game is not None
        assert ball is not None
        assert paddle is not None
        assert brick is not None
        assert score is not None
        
    except ImportError as e:
        pytest.fail(f"Import error: {e}")
    except Exception as e:
        pytest.fail(f"Runtime error: {e}")


def test_main_function_execution():
    """Test that main function can be called without errors."""
    # Mock pygame.init to avoid actual display initialization
    with patch('pygame.init'):
        with patch('pygame.display.set_mode') as mock_display:
            mock_display.return_value = Mock()
            
            # Mock the game run method to avoid actual game loop
            with patch('brick_breaker.game.Game.run') as mock_run:
                mock_run.return_value = None
                
                # Import and test main function
                from Main import main
                
                # Capture stdout to verify return value
                import io
                import contextlib
                
                f = io.StringIO()
                with contextlib.redirect_stdout(f):
                    result = main()
                
                # Verify the function returns expected string
                assert result == "Game completed successfully"
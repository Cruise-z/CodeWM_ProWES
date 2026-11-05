"""
Automated tests for the brick breaker game.

This module contains protocol-level tests to verify basic runtime wiring
and core game rules functionality.
"""

import pytest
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
    
    # Should have a run method that can be called
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    # Create mock objects for testing collision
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
    # Create mock objects for testing collision
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=False)
    
    brick = Mock()
    brick.rect = Mock()
    brick.rect.colliderect = Mock(return_value=False)
    
    # Test collision detection with no collision
    result = check_collision(ball, brick)
    assert result is False


def test_ball_movement_simulation():
    """Test that ball movement logic can be simulated."""
    from brick_breaker.ball import Ball
    
    # Create a ball at position (100, 100) with velocity (5, -5)
    ball = Ball(100, 100, 5, -5)
    
    # Store initial position
    initial_x = ball.rect.x
    initial_y = ball.rect.y
    
    # Move the ball
    ball.move()
    
    # Verify position changed according to velocity
    assert ball.rect.x == initial_x + 5
    assert ball.rect.y == initial_y - 5


def test_paddle_movement_simulation():
    """Test that paddle movement logic can be simulated."""
    from brick_breaker.paddle import Paddle
    
    # Create a paddle at position (200, 400)
    paddle = Paddle(200, 400)
    
    # Store initial position
    initial_x = paddle.rect.x
    
    # Move paddle right
    paddle.move("right")
    
    # Verify position changed
    assert paddle.rect.x == initial_x + 5


def test_brick_destruction():
    """Test that brick destruction works correctly."""
    from brick_breaker.brick import Brick
    
    # Create a brick
    brick = Brick(100, 100, 50, 20)
    
    # Verify brick is initially alive
    assert brick.alive is True
    
    # Destroy the brick
    brick.destroy()
    
    # Verify brick is now dead
    assert brick.alive is False


def test_score_update():
    """Test that score updates correctly."""
    from brick_breaker.score import Score
    
    # Create a score object
    score = Score()
    
    # Initial score should be 0
    assert score.value == 0
    
    # Update score
    score.update(10)
    
    # Score should be updated
    assert score.value == 10


def test_runtime_wiring():
    """Test basic runtime wiring of the game components."""
    # Import and run main function to ensure no import errors
    from Main import main
    
    # Mock pygame to avoid display initialization
    with patch('pygame.init'):
        with patch('pygame.display.set_mode'):
            with patch('pygame.time.Clock'):
                with patch('pygame.event.get') as mock_events:
                    # Mock events to return empty list (no events)
                    mock_events.return_value = []
                    
                    # Mock the game loop to prevent actual execution
                    with patch.object(Game, 'run') as mock_run:
                        # Call main function
                        try:
                            main()
                        except SystemExit:
                            # Expected when pygame.quit() is called
                            pass
                        
                        # Verify game was instantiated and run was called
                        mock_run.assert_called_once()
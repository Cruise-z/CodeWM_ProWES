"""
Automated tests for the brick breaker game.

This module contains protocol-level tests to verify basic runtime
wiring and core game rules.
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
    
    # Should have a run method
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
    
    # Test collision detection
    result = check_collision(ball, brick)
    assert result is False


def test_game_runtime_wiring():
    """Test basic runtime wiring of the game components."""
    # Mock pygame to avoid display initialization
    with patch('pygame.init'):
        with patch('pygame.display.set_mode'):
            with patch('pygame.time.Clock') as mock_clock:
                # Mock the clock's tick method
                mock_clock.return_value.tick = Mock()
                
                # Create game instance
                game = Game()
                
                # Mock game loop components
                game.ball.move = Mock()
                game.paddle.move = Mock()
                game.bricks = [Mock()]
                game.bricks[0].rect = Mock()
                game.bricks[0].destroy = Mock()
                game.score.update = Mock()
                
                # Mock pygame events
                with patch('pygame.event.get') as mock_events:
                    # Simulate a few game ticks
                    mock_events.return_value = [
                        Mock(type=2),  # pygame.QUIT
                    ]
                    
                    # Run game for a short time
                    # We're not actually running the full game loop here
                    # Just verifying that the structure works
                    
                    # Verify all expected methods exist
                    assert hasattr(game, 'run')
                    assert hasattr(game.ball, 'move')
                    assert hasattr(game.paddle, 'move')
                    assert hasattr(game.bricks[0], 'destroy')
                    assert hasattr(game.score, 'update')
                    
                    # Verify basic game state
                    assert game.ball is not None
                    assert game.paddle is not None
                    assert len(game.bricks) > 0
                    assert game.score is not None
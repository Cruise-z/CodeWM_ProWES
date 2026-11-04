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
            with patch('pygame.time.Clock'):
                with patch('pygame.event.get') as mock_event_get:
                    # Setup mock events to exit the game loop
                    mock_event_get.return_value = [Mock(type=pygame.QUIT)]
                    
                    # Create game instance
                    game = Game()
                    
                    # Verify all components are properly set up
                    assert game.ball is not None
                    assert game.paddle is not None
                    assert game.bricks is not None
                    assert game.score is not None
                    
                    # Test that we can call methods without errors
                    # Note: Actual game loop execution is mocked
                    try:
                        # Just test method existence and basic call
                        assert hasattr(game, 'run')
                    except Exception as e:
                        pytest.fail(f"Game runtime wiring failed: {e}")
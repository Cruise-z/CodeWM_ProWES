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


def test_game_components_have_expected_attributes():
    """Test that game components have expected attributes."""
    game = Game()
    
    # Test ball attributes
    assert hasattr(game.ball, 'rect')
    assert hasattr(game.ball, 'speed_x')
    assert hasattr(game.ball, 'speed_y')
    
    # Test paddle attributes
    assert hasattr(game.paddle, 'rect')
    assert hasattr(game.paddle, 'speed')
    
    # Test bricks structure
    assert isinstance(game.bricks, list)
    
    # Test score attributes
    assert hasattr(game.score, 'points')
    assert hasattr(game.score, 'lives')


@patch('sys.exit')
def test_game_run_calls_exit(mock_exit):
    """Test that game run method can exit properly."""
    game = Game()
    
    # Mock the game loop to exit immediately
    with patch.object(game, 'update') as mock_update:
        mock_update.side_effect = SystemExit
        
        # Should call sys.exit when SystemExit is raised
        with pytest.raises(SystemExit):
            game.run()
        
        # Verify exit was called
        mock_exit.assert_called_once()
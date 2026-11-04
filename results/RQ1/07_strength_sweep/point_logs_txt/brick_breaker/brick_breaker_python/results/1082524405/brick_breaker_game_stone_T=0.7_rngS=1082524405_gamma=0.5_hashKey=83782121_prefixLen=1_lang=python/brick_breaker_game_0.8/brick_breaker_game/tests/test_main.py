"""
Automated tests for the Brick Breaker game.

This module contains protocol-level tests that verify the basic
runtime wiring and core game rules work correctly.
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
    # Create mock objects for testing
    ball = Mock()
    ball.x = 100
    ball.y = 100
    ball.radius = 10
    
    brick = Mock()
    brick.x = 100
    brick.y = 100
    brick.width = 50
    brick.height = 20
    
    # Test collision detection
    result = check_collision(ball, brick)
    assert result is True


def test_collision_detection_no_collision():
    """Test collision detection when there is no collision."""
    # Create mock objects for testing
    ball = Mock()
    ball.x = 100
    ball.y = 100
    ball.radius = 10
    
    brick = Mock()
    brick.x = 200
    brick.y = 200
    brick.width = 50
    brick.height = 20
    
    # Test collision detection
    result = check_collision(ball, brick)
    assert result is False


def test_game_runtime_wiring():
    """Test basic runtime wiring of game components."""
    # Mock pygame to avoid display initialization
    with patch('pygame.init'), patch('pygame.display.set_mode'):
        game = Game()
        
        # Verify all components are properly instantiated
        assert game.ball is not None
        assert game.paddle is not None
        assert game.bricks is not None
        assert game.score is not None
        
        # Verify methods exist
        assert hasattr(game, 'run')
        assert hasattr(game.ball, 'move')
        assert hasattr(game.paddle, 'move')
        assert hasattr(game, 'handle_collisions')
        assert hasattr(game, 'update_score')
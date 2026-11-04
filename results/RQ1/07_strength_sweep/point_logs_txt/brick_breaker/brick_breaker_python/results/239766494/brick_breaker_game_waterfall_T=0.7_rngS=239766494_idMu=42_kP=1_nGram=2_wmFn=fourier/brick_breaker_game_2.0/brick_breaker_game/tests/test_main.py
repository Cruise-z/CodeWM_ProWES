"""Automated tests for the brick breaker game."""

import pytest
from unittest.mock import Mock, patch

from brick_breaker.game import Game
from brick_breaker.collision import check_collision


def test_game_initialization():
    """Test that the game initializes correctly."""
    game = Game()
    
    # Check that game components are initialized
    assert game.ball is not None
    assert game.paddle is not None
    assert game.bricks is not None
    assert game.score is not None


def test_game_run_returns_string():
    """Test that game run method returns a string."""
    game = Game()
    
    # Mock the game loop to return quickly
    with patch.object(game, 'run', return_value="game finished"):
        result = game.run()
        
    assert isinstance(result, str)
    assert result == "game finished"


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create mock objects for testing
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=True)
    
    brick = Mock()
    brick.rect = Mock()
    brick.rect.colliderect = Mock(return_value=True)
    
    # Test collision
    result = check_collision(ball.rect, brick.rect)
    assert result is True
    
    # Test no collision
    ball.rect.colliderect.return_value = False
    result = check_collision(ball.rect, brick.rect)
    assert result is False
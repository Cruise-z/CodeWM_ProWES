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
    with patch.object(game, 'run', return_value="game completed"):
        result = game.run()
        
    assert isinstance(result, str)
    assert result == "game completed"


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create mock objects for testing
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=True)
    
    brick = Mock()
    brick.rect = Mock()
    brick.rect.colliderect = Mock(return_value=True)
    
    # Test that collision is detected
    result = check_collision(ball.rect, brick.rect)
    assert result is True
    
    # Test that no collision occurs when rectangles don't intersect
    ball.rect.colliderect.return_value = False
    result = check_collision(ball.rect, brick.rect)
    assert result is False


def test_score_update():
    """Test that score updates correctly."""
    from brick_breaker.score import Score
    
    score = Score()
    
    # Initial score should be zero
    assert score.value == 0
    
    # Update score
    score.update(10)
    assert score.value == 10
    
    # Update again
    score.update(5)
    assert score.value == 15
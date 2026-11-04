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
    with patch.object(game, 'update') as mock_update:
        mock_update.return_value = True  # Continue running
        result = game.run()
        
    assert isinstance(result, str)


def test_collision_detection():
    """Test basic collision detection logic."""
    # Test with objects that should collide
    ball_rect = Mock()
    ball_rect.colliderect = Mock(return_value=True)
    
    brick_rect = Mock()
    
    # Check that collision is detected
    collision = check_collision(ball_rect, brick_rect)
    assert collision is True
    
    # Test with objects that should not collide
    ball_rect.colliderect.return_value = False
    collision = check_collision(ball_rect, brick_rect)
    assert collision is False


def test_score_update():
    """Test that score updates correctly."""
    from brick_breaker.score import Score
    
    score = Score()
    
    # Initial score should be 0
    assert score.value == 0
    
    # Update score
    score.update(10)
    assert score.value == 10
    
    # Update score again
    score.update(5)
    assert score.value == 15
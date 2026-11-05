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
    # Create mock objects
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=True)
    
    brick = Mock()
    brick.rect = Mock()
    
    # Test collision
    collision = check_collision(ball.rect, brick.rect)
    assert collision is True
    
    # Test no collision
    ball.rect.colliderect.return_value = False
    collision = check_collision(ball.rect, brick.rect)
    assert collision is False


def test_score_update():
    """Test that score updates correctly."""
    from brick_breaker.score import Score
    
    score = Score()
    initial_score = score.points
    
    # Update score
    score.update(10)
    assert score.points == initial_score + 10
    
    # Update with negative value
    score.update(-5)
    assert score.points == initial_score + 5
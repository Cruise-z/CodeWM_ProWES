"""Automated tests for the brick breaker game protocol compliance."""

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
    
    # Verify run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Test with mock objects
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=True)
    
    brick = Mock()
    brick.rect = Mock()
    
    # Verify collision detection works
    result = check_collision(ball, brick)
    assert result is True


def test_score_update():
    """Test basic score update functionality."""
    from brick_breaker.score import Score
    
    score = Score()
    
    # Verify initial score
    assert score.value == 0
    
    # Update score
    score.update(10)
    
    # Verify score updated
    assert score.value == 10
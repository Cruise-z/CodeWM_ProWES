"""
Automated tests for the Brick Breaker game.

This module contains protocol-level tests that verify:
1. Basic runtime wiring
2. One small core rule (collision, movement, or scoring)
"""

import pygame
from unittest.mock import Mock, patch

from brick_breaker.game import Game
from brick_breaker.collision import check_collision


def test_game_initialization():
    """Test that the game initializes correctly."""
    # Arrange & Act
    game = Game()
    
    # Assert
    assert game is not None
    assert hasattr(game, 'ball')
    assert hasattr(game, 'paddle')
    assert hasattr(game, 'bricks')
    assert hasattr(game, 'score')


def test_game_run_method_exists():
    """Test that the game has a run method."""
    # Arrange
    game = Game()
    
    # Assert
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


@patch('pygame.display.set_mode')
@patch('pygame.time.Clock')
@patch('pygame.event.get')
def test_game_run_calls_ball_move(mock_event_get, mock_clock, mock_display):
    """Test that game.run calls ball.move()."""
    # Arrange
    game = Game()
    mock_event_get.return_value = []
    mock_clock.return_value.tick.return_value = 60
    
    # Mock ball to track if move is called
    original_ball_move = game.ball.move
    ball_move_called = Mock()
    game.ball.move = ball_move_called
    
    # Act
    with patch('sys.exit'):
        try:
            game.run()
        except SystemExit:
            pass  # Expected when exiting
    
    # Assert
    ball_move_called.assert_called()


@patch('pygame.display.set_mode')
@patch('pygame.time.Clock')
@patch('pygame.event.get')
def test_game_run_calls_paddle_move(mock_event_get, mock_clock, mock_display):
    """Test that game.run calls paddle.move()."""
    # Arrange
    game = Game()
    mock_event_get.return_value = []
    mock_clock.return_value.tick.return_value = 60
    
    # Mock paddle to track if move is called
    original_paddle_move = game.paddle.move
    paddle_move_called = Mock()
    game.paddle.move = paddle_move_called
    
    # Act
    with patch('sys.exit'):
        try:
            game.run()
        except SystemExit:
            pass  # Expected when exiting
    
    # Assert
    paddle_move_called.assert_called()


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    # Arrange
    ball_rect = pygame.Rect(100, 100, 10, 10)
    brick_rect = pygame.Rect(105, 105, 50, 20)
    
    # Act
    collision = check_collision(ball_rect, brick_rect)
    
    # Assert
    assert collision is True


def test_collision_detection_no_collision():
    """Test collision detection when there is no collision."""
    # Arrange
    ball_rect = pygame.Rect(100, 100, 10, 10)
    brick_rect = pygame.Rect(200, 200, 50, 20)
    
    # Act
    collision = check_collision(ball_rect, brick_rect)
    
    # Assert
    assert collision is False


def test_score_update_functionality():
    """Test that score updates correctly."""
    # Arrange
    from brick_breaker.score import Score
    score = Score()
    
    # Act
    initial_score = score.get_score()
    score.update(10)
    new_score = score.get_score()
    
    # Assert
    assert initial_score == 0
    assert new_score == 10
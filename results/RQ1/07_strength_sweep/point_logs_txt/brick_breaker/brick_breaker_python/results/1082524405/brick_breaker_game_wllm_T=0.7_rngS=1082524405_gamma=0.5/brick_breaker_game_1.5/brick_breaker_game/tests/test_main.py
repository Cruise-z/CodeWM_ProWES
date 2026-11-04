"""
Automated tests for the Brick Breaker game.

This module contains protocol-level tests that verify the basic
runtime wiring and core game rules work correctly.
"""

import pytest
from unittest.mock import Mock, patch

from brick_breaker.game import Game
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import check_collision
from brick_breaker.score import Score


def test_game_initialization():
    """Test that the game initializes correctly."""
    game = Game()
    
    # Verify game components are initialized
    assert game.ball is not None
    assert isinstance(game.ball, Ball)
    assert game.paddle is not None
    assert isinstance(game.paddle, Paddle)
    assert game.bricks is not None
    assert isinstance(game.bricks, list)
    assert game.score is not None
    assert isinstance(game.score, Score)


def test_ball_movement():
    """Test basic ball movement functionality."""
    ball = Ball(100, 100, 5, 5)
    
    # Store initial position
    initial_x, initial_y = ball.x, ball.y
    
    # Move the ball
    ball.move()
    
    # Verify position changed
    assert ball.x != initial_x
    assert ball.y != initial_y


def test_paddle_movement():
    """Test basic paddle movement functionality."""
    paddle = Paddle(100, 300, 80, 10)
    
    # Store initial position
    initial_x = paddle.x
    
    # Move the paddle
    paddle.move(10)
    
    # Verify position changed
    assert paddle.x != initial_x
    assert paddle.x == initial_x + 10


def test_brick_destruction():
    """Test brick destruction functionality."""
    brick = Brick(100, 100, 50, 20)
    
    # Verify brick exists
    assert brick.exists
    
    # Destroy the brick
    brick.destroy()
    
    # Verify brick is destroyed
    assert not brick.exists


def test_collision_detection():
    """Test basic collision detection logic."""
    # Create a ball and paddle
    ball = Ball(100, 100, 5, 5)
    paddle = Paddle(90, 120, 80, 10)
    
    # Test collision (should happen)
    assert check_collision(ball, paddle)
    
    # Move ball away from paddle
    ball.x = 200
    ball.y = 200
    
    # Test no collision
    assert not check_collision(ball, paddle)


def test_score_update():
    """Test score updating functionality."""
    score = Score()
    
    # Verify initial score
    assert score.value == 0
    
    # Update score
    score.update(10)
    
    # Verify score changed
    assert score.value == 10


def test_game_run_basic():
    """Test that game can be run without errors (basic wiring)."""
    # Mock the pygame methods to avoid actual rendering
    with patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'), \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.display.flip'):
        
        # Mock event to quit immediately
        mock_event_get.return_value = [Mock(type=pygame.QUIT)]
        
        # Create game and try to run it
        game = Game()
        
        # This should not raise an exception
        try:
            game.run()
        except SystemExit:
            # Expected when pygame.Quit is called
            pass
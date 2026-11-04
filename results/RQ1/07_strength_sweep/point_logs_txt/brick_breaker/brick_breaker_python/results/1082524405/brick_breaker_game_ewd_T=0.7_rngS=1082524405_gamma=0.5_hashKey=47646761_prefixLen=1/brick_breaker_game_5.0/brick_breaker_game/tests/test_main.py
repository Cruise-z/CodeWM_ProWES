"""
Automated test suite for the Brick Breaker game.

This module contains protocol-level tests to ensure basic runtime
wiring and core game rules work correctly.
"""

import pytest
from unittest.mock import Mock, patch

from brick_breaker.game import Game
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import detect_collision


class TestGameIntegration:
    """Test the integration between game components."""

    def test_game_initialization(self):
        """Test that the game initializes properly."""
        game = Game()
        
        assert game is not None
        assert hasattr(game, 'ball')
        assert hasattr(game, 'paddle')
        assert hasattr(game, 'bricks')
        assert hasattr(game, 'score')

    def test_game_run_method_exists(self):
        """Test that the game has a run method."""
        game = Game()
        
        assert callable(getattr(game, 'run', None))

    def test_ball_movement_simulation(self):
        """Test basic ball movement functionality."""
        ball = Ball(100, 100)
        
        # Store initial position
        initial_x, initial_y = ball.x, ball.y
        
        # Move the ball
        ball.move()
        
        # Verify position changed
        assert ball.x != initial_x or ball.y != initial_y

    def test_paddle_movement(self):
        """Test basic paddle movement functionality."""
        paddle = Paddle(100, 500)
        
        # Store initial position
        initial_x = paddle.x
        
        # Move paddle right
        paddle.move(10)
        
        # Verify position changed
        assert paddle.x > initial_x

    def test_brick_destruction(self):
        """Test that bricks can be destroyed."""
        brick = Brick(50, 50, 100, 20)
        
        # Verify brick exists
        assert brick.exists
        
        # Destroy brick
        brick.destroy()
        
        # Verify brick is destroyed
        assert not brick.exists

    def test_collision_detection(self):
        """Test basic collision detection logic."""
        ball = Ball(50, 50)
        paddle = Paddle(40, 450)
        
        # Mock ball and paddle positions to create collision
        ball.x, ball.y = 45, 445
        
        # Detect collision
        collision = detect_collision(ball, paddle)
        
        # Verify collision detected
        assert collision is True

    def test_score_update(self):
        """Test that score updates correctly."""
        from brick_breaker.score import Score
        
        score = Score()
        
        # Initial score
        assert score.value == 0
        
        # Update score
        score.update(10)
        
        # Verify score updated
        assert score.value == 10
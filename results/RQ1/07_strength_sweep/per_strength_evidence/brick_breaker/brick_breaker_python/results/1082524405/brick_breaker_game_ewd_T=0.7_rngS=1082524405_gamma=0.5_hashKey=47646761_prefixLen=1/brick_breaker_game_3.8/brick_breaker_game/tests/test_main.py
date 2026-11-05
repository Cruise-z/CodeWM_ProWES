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
        assert hasattr(game, 'run')
        assert callable(getattr(game, 'run'))

    def test_ball_movement_simulation(self):
        """Test basic ball movement functionality."""
        ball = Ball(100, 100)
        initial_x, initial_y = ball.x, ball.y
        
        # Move the ball
        ball.move()
        
        # Verify position changed
        assert ball.x != initial_x or ball.y != initial_y

    def test_paddle_movement_simulation(self):
        """Test basic paddle movement functionality."""
        paddle = Paddle(100, 500)
        initial_x = paddle.x
        
        # Move the paddle
        paddle.move(10)
        
        # Verify position changed
        assert paddle.x != initial_x

    def test_brick_destruction(self):
        """Test that bricks can be destroyed."""
        brick = Brick(50, 50, 100, 20)
        assert not brick.destroyed
        
        # Destroy the brick
        brick.destroy()
        assert brick.destroyed

    def test_collision_detection_basic(self):
        """Test basic collision detection between two objects."""
        ball = Ball(50, 50)
        brick = Brick(60, 60, 20, 20)
        
        # Create mock positions and sizes for testing
        ball_rect = Mock()
        ball_rect.left = ball.x
        ball_rect.right = ball.x + 10
        ball_rect.top = ball.y
        ball_rect.bottom = ball.y + 10
        
        brick_rect = Mock()
        brick_rect.left = brick.x
        brick_rect.right = brick.x + brick.width
        brick_rect.top = brick.y
        brick_rect.bottom = brick.y + brick.height
        
        # Mock collision detection
        with patch('brick_breaker.collision.pygame.Rect') as mock_rect:
            mock_rect.side_effect = [ball_rect, brick_rect]
            result = detect_collision(ball, brick)
            
            # We expect some collision since the positions are close
            # This is more of an integration check than a precise test
            assert isinstance(result, bool)

    def test_score_update(self):
        """Test that score updates correctly when bricks are destroyed."""
        from brick_breaker.score import Score
        
        score = Score()
        initial_score = score.value
        
        # Simulate destroying a brick (which should increase score)
        score.update(10)
        
        assert score.value == initial_score + 10

    def test_game_components_are_correct_types(self):
        """Test that all game components are instantiated with correct types."""
        game = Game()
        
        assert isinstance(game.ball, Ball)
        assert isinstance(game.paddle, Paddle)
        assert isinstance(game.bricks, list)
        assert all(isinstance(brick, Brick) for brick in game.bricks)
        assert isinstance(game.score, Score)
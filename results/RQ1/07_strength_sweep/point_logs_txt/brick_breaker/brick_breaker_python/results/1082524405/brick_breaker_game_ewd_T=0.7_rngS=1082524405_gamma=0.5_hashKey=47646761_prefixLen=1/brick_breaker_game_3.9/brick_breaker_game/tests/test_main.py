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
        paddle = Paddle(40, 500)
        
        # Mock the bounding boxes to simulate overlap
        ball.rect = Mock()
        ball.rect.colliderect.return_value = True
        paddle.rect = Mock()
        paddle.rect.colliderect.return_value = True
        
        # Verify collision detected
        assert detect_collision(ball, paddle)

    def test_score_update(self):
        """Test that score updates correctly when bricks are destroyed."""
        # Create a game instance
        game = Game()
        
        # Get initial score
        initial_score = game.score.value
        
        # Simulate destroying a brick (which should increase score)
        # We'll directly access the bricks and modify their state
        if len(game.bricks) > 0:
            # Get the first brick and destroy it
            brick = game.bricks[0]
            brick.destroy()
            
            # Update score (this would normally happen in the game loop)
            game.score.update(brick)
            
            # Verify score increased
            assert game.score.value > initial_score
        else:
            # If no bricks, just verify the score object exists
            assert hasattr(game.score, 'value')
            assert hasattr(game.score, 'update')

    def test_game_loop_structure(self):
        """Test that basic game loop structure is maintained."""
        game = Game()
        
        # Verify essential game components exist
        assert isinstance(game.ball, Ball)
        assert isinstance(game.paddle, Paddle)
        assert isinstance(game.bricks, list)
        assert all(isinstance(brick, Brick) for brick in game.bricks)
        assert hasattr(game.score, 'value')
        assert hasattr(game.score, 'update')

    def test_runtime_wiring(self):
        """Test that all components can be imported and instantiated."""
        # Import all components that should be accessible
        from brick_breaker.ball import Ball
        from brick_breaker.paddle import Paddle
        from brick_breaker.brick import Brick
        from brick_breaker.collision import detect_collision
        from brick_breaker.score import Score
        
        # Create instances
        ball = Ball(0, 0)
        paddle = Paddle(0, 0)
        brick = Brick(0, 0, 10, 10)
        score = Score()
        
        # Verify instantiation worked
        assert isinstance(ball, Ball)
        assert isinstance(paddle, Paddle)
        assert isinstance(brick, Brick)
        assert isinstance(score, Score)
        
        # Verify collision function is callable
        assert callable(detect_collision)
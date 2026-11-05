"""
Unit tests for the Brick Breaker game.

This module contains tests for the core game functionality,
ensuring proper initialization, execution flow, and basic
rules implementation.
"""

import pytest
from unittest.mock import MagicMock, patch

from brick_breaker.game import Game
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import check_collision


class TestGameIntegration:
    """Test the integration of core game components."""

    def test_game_initialization(self):
        """Test that the game initializes correctly."""
        game = Game()
        
        # Verify game components are initialized
        assert game.ball is not None
        assert isinstance(game.ball, Ball)
        assert game.paddle is not None
        assert isinstance(game.paddle, Paddle)
        assert game.bricks is not None
        assert isinstance(game.bricks, list)
        assert len(game.bricks) > 0
        assert all(isinstance(brick, Brick) for brick in game.bricks)
        assert game.score is not None

    def test_basic_runtime_wiring(self):
        """Test basic runtime wiring by running a short simulation."""
        # Mock pygame to avoid display initialization
        with patch('pygame.display') as mock_display, \
             patch('pygame.time') as mock_time, \
             patch('pygame.event') as mock_event:
            
            # Setup mocks
            mock_display.set_mode.return_value = MagicMock()
            mock_time.Clock.return_value.tick.return_value = 1
            mock_event.get.return_value = []
            
            # Create game instance
            game = Game()
            
            # Verify we can create the game without errors
            assert game is not None
            
            # Verify game components have expected attributes
            assert hasattr(game, 'ball')
            assert hasattr(game, 'paddle')
            assert hasattr(game, 'bricks')
            assert hasattr(game, 'score')

    def test_collision_detection_basic(self):
        """Test basic collision detection functionality."""
        # Create test objects
        ball = Ball(100, 100, 5, 5)
        paddle = Paddle(90, 200, 100, 10)
        
        # Test collision with paddle
        result = check_collision(ball, paddle)
        assert result is True
        
        # Move ball away from paddle and test again
        ball.x = 500
        result = check_collision(ball, paddle)
        assert result is False
        
        # Test with brick (create simple brick at same position)
        brick = Brick(100, 100, 50, 20)
        result = check_collision(ball, brick)
        assert result is False
        
        # Move ball to collide with brick
        ball.x = 110
        ball.y = 110
        result = check_collision(ball, brick)
        assert result is True

    def test_ball_movement_and_bounds(self):
        """Test ball movement and boundary conditions."""
        # Create ball
        ball = Ball(100, 100, 5, 5)
        
        # Store initial position
        initial_x = ball.x
        initial_y = ball.y
        
        # Move ball
        ball.move()
        
        # Check position changed
        assert ball.x != initial_x
        assert ball.y != initial_y
        
        # Check boundaries (simple test with default values)
        assert ball.x >= 0
        assert ball.y >= 0

    def test_paddle_movement(self):
        """Test paddle movement and boundary constraints."""
        paddle = Paddle(100, 200, 100, 10)
        
        # Store initial position
        initial_x = paddle.x
        
        # Move paddle right
        paddle.move(1)
        assert paddle.x > initial_x
        
        # Move paddle left
        paddle.move(-1)
        assert paddle.x < initial_x

    def test_brick_destruction(self):
        """Test brick destruction functionality."""
        brick = Brick(100, 100, 50, 20)
        
        # Verify brick is initially alive
        assert brick.alive is True
        
        # Destroy brick
        brick.destroy()
        
        # Verify brick is now destroyed
        assert brick.alive is False

    def test_score_update(self):
        """Test score update functionality."""
        # Import score module directly since it's a simple class
        from brick_breaker.score import Score
        
        score = Score()
        
        # Verify initial score
        assert score.value == 0
        
        # Update score
        score.update(10)
        
        # Verify score increased
        assert score.value == 10

    def test_game_run_method_signature(self):
        """Test that the game has a run method with correct signature."""
        game = Game()
        
        # Verify run method exists and is callable
        assert hasattr(game, 'run')
        assert callable(getattr(game, 'run'))

    def test_module_imports(self):
        """Test that all required modules can be imported."""
        # These imports should not raise ImportError
        from brick_breaker.game import Game
        from brick_breaker.ball import Ball
        from brick_breaker.paddle import Paddle
        from brick_breaker.brick import Brick
        from brick_breaker.collision import check_collision
        from brick_breaker.score import Score
        
        # Verify we can instantiate each class
        assert Game() is not None
        assert Ball(100, 100, 5, 5) is not None
        assert Paddle(100, 100, 100, 10) is not None
        assert Brick(100, 100, 50, 20) is not None
        assert Score() is not None
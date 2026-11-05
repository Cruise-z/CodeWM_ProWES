"""Automated tests for the brick breaker game protocol compliance."""

import sys
from unittest.mock import Mock, patch

# Test basic runtime wiring
def test_game_initialization():
    """Test that the game can be initialized without errors."""
    from brick_breaker.game import Game
    
    # Create a game instance
    game = Game()
    
    # Verify game components are initialized
    assert game.ball is not None
    assert game.paddle is not None
    assert game.bricks is not None
    assert game.score is not None


def test_collision_detection():
    """Test basic collision detection functionality."""
    from brick_breaker.collision import check_collision
    from brick_breaker.ball import Ball
    from brick_breaker.brick import Brick
    
    # Create a ball and brick for testing
    ball = Ball(100, 100, 5, 5)
    brick = Brick(90, 90, 20, 20)
    
    # Test collision
    assert check_collision(ball, brick) is True
    
    # Test no collision
    ball_no_collide = Ball(200, 200, 5, 5)
    assert check_collision(ball_no_collide, brick) is False


def test_score_update():
    """Test basic score update functionality."""
    from brick_breaker.score import Score
    
    # Create a score instance
    score = Score()
    
    # Test initial score
    assert score.value == 0
    
    # Test updating score
    score.update(10)
    assert score.value == 10
    
    # Test multiple updates
    score.update(5)
    assert score.value == 15


def test_paddle_movement():
    """Test basic paddle movement functionality."""
    from brick_breaker.paddle import Paddle
    
    # Create a paddle instance
    paddle = Paddle(100, 300, 80, 10)
    
    # Test initial position
    assert paddle.x == 100
    assert paddle.y == 300
    
    # Test moving paddle
    paddle.move(10)
    assert paddle.x == 110
    
    # Test moving paddle left
    paddle.move(-5)
    assert paddle.x == 105


def test_ball_movement():
    """Test basic ball movement functionality."""
    from brick_breaker.ball import Ball
    
    # Create a ball instance
    ball = Ball(100, 100, 5, 5)
    
    # Test initial position
    assert ball.x == 100
    assert ball.y == 100
    assert ball.dx == 5
    assert ball.dy == 5
    
    # Test moving ball
    ball.move()
    assert ball.x == 105
    assert ball.y == 105


def test_brick_destruction():
    """Test basic brick destruction functionality."""
    from brick_breaker.brick import Brick
    
    # Create a brick instance
    brick = Brick(100, 100, 50, 20)
    
    # Test initial state
    assert brick.is_destroyed is False
    
    # Test destroying brick
    brick.destroy()
    assert brick.is_destroyed is True
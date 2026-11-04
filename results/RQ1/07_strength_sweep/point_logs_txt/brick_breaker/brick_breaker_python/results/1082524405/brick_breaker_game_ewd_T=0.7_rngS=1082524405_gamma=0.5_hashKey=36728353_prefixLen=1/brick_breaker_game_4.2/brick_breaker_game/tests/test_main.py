"""Automated tests for the brick breaker game protocol compliance."""

import sys
from unittest.mock import Mock, patch

# Test that the game can be imported and instantiated
def test_game_import_and_instantiation():
    """Test that the game module can be imported and instantiated."""
    try:
        from brick_breaker.game import Game
        game = Game()
        assert game is not None
    except ImportError as e:
        pytest.fail(f"Failed to import Game: {e}")


# Test basic runtime wiring
def test_main_function_runs():
    """Test that the main function runs without error."""
    try:
        from Main import main
        result = main()
        assert result == "Game finished successfully"
    except Exception as e:
        pytest.fail(f"Main function failed: {e}")


# Test core rule: collision detection
def test_collision_detection():
    """Test basic collision detection functionality."""
    from brick_breaker.collision import check_collision
    
    # Test ball collides with brick
    ball_rect = Mock()
    ball_rect.left = 10
    ball_rect.right = 20
    ball_rect.top = 10
    ball_rect.bottom = 20
    
    brick_rect = Mock()
    brick_rect.left = 15
    brick_rect.right = 25
    brick_rect.top = 15
    brick_rect.bottom = 25
    
    assert check_collision(ball_rect, brick_rect) == True
    
    # Test ball does not collide with brick
    brick_rect.left = 30
    brick_rect.right = 40
    brick_rect.top = 30
    brick_rect.bottom = 40
    
    assert check_collision(ball_rect, brick_rect) == False


# Test core rule: ball movement
def test_ball_movement():
    """Test basic ball movement functionality."""
    from brick_breaker.ball import Ball
    
    ball = Ball(100, 100)
    initial_x, initial_y = ball.x, ball.y
    
    # Move the ball
    ball.move()
    
    # Verify position changed
    assert ball.x != initial_x or ball.y != initial_y


# Test core rule: paddle movement
def test_paddle_movement():
    """Test basic paddle movement functionality."""
    from brick_breaker.paddle import Paddle
    
    paddle = Paddle(100, 100)
    initial_x = paddle.x
    
    # Move the paddle right
    paddle.move_right()
    
    # Verify position changed
    assert paddle.x > initial_x


# Test core rule: brick destruction
def test_brick_destruction():
    """Test basic brick destruction functionality."""
    from brick_breaker.brick import Brick
    
    brick = Brick(100, 100)
    assert brick.is_destroyed is False
    
    # Destroy the brick
    brick.destroy()
    
    # Verify brick is destroyed
    assert brick.is_destroyed is True


# Test core rule: scoring
def test_scoring():
    """Test basic scoring functionality."""
    from brick_breaker.score import Score
    
    score = Score()
    initial_score = score.value
    
    # Update score
    score.update(10)
    
    # Verify score increased
    assert score.value == initial_score + 10
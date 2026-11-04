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


# Test core collision rule
def test_collision_detection():
    """Test basic collision detection functionality."""
    from brick_breaker.collision import check_collision
    
    # Test ball collides with paddle
    ball_rect = Mock()
    ball_rect.colliderect.return_value = True
    
    paddle_rect = Mock()
    
    result = check_collision(ball_rect, paddle_rect)
    assert result is True
    
    # Test ball does not collide with paddle
    ball_rect.colliderect.return_value = False
    result = check_collision(ball_rect, paddle_rect)
    assert result is False


# Test ball movement logic
def test_ball_movement():
    """Test basic ball movement functionality."""
    from brick_breaker.ball import Ball
    
    # Create a ball at position (100, 100) with velocity (5, -5)
    ball = Ball(100, 100, 5, -5)
    
    # Store initial position
    initial_x, initial_y = ball.x, ball.y
    
    # Move the ball
    ball.move()
    
    # Check that position changed according to velocity
    expected_x = initial_x + ball.velocity_x
    expected_y = initial_y + ball.velocity_y
    
    assert ball.x == expected_x
    assert ball.y == expected_y


# Test paddle movement
def test_paddle_movement():
    """Test basic paddle movement functionality."""
    from brick_breaker.paddle import Paddle
    
    # Create a paddle at position (100, 500)
    paddle = Paddle(100, 500)
    
    # Store initial position
    initial_x = paddle.x
    
    # Move paddle right
    paddle.move("right")
    assert paddle.x == initial_x + paddle.speed
    
    # Move paddle left
    paddle.move("left")
    assert paddle.x == initial_x


# Test brick destruction
def test_brick_destruction():
    """Test basic brick destruction functionality."""
    from brick_breaker.brick import Brick
    
    # Create a brick
    brick = Brick(100, 100, 50, 20)
    
    # Initially brick should be alive
    assert brick.is_alive is True
    
    # Destroy the brick
    brick.destroy()
    
    # Brick should be dead now
    assert brick.is_alive is False


# Test score update
def test_score_update():
    """Test basic score update functionality."""
    from brick_breaker.score import Score
    
    # Create a score object
    score = Score()
    
    # Initial score should be zero
    assert score.value == 0
    
    # Update score
    score.update(10)
    
    # Score should be updated
    assert score.value == 10
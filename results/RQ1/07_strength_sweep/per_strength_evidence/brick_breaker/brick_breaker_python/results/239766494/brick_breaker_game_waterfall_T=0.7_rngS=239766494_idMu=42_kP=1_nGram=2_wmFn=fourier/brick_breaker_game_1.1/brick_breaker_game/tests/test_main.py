"""Automated tests for the brick breaker game protocol compliance."""

import sys
from unittest.mock import Mock, patch

# Test basic runtime wiring
def test_runtime_wiring():
    """Test that the game can be imported and instantiated."""
    try:
        from brick_breaker.game import Game
        game = Game()
        assert game is not None
        assert hasattr(game, 'run')
    except ImportError as e:
        pytest.fail(f"Failed to import Game: {e}")
    except Exception as e:
        pytest.fail(f"Failed to instantiate Game: {e}")


# Test one small core rule: collision detection
def test_collision_detection():
    """Test basic collision detection functionality."""
    # Import the collision module directly
    from brick_breaker.collision import check_collision
    
    # Test ball collides with paddle
    ball_rect = Mock()
    ball_rect.left = 50
    ball_rect.right = 70
    ball_rect.top = 200
    ball_rect.bottom = 220
    
    paddle_rect = Mock()
    paddle_rect.left = 40
    paddle_rect.right = 100
    paddle_rect.top = 200
    paddle_rect.bottom = 220
    
    result = check_collision(ball_rect, paddle_rect)
    assert result is True
    
    # Test ball does not collide with paddle
    ball_rect.left = 50
    ball_rect.right = 70
    ball_rect.top = 180
    ball_rect.bottom = 200
    
    paddle_rect.left = 40
    paddle_rect.right = 100
    paddle_rect.top = 200
    paddle_rect.bottom = 220
    
    result = check_collision(ball_rect, paddle_rect)
    assert result is False


# Test one small core rule: ball movement
def test_ball_movement():
    """Test basic ball movement functionality."""
    from brick_breaker.ball import Ball
    
    # Create a ball at position (100, 100) with velocity (5, -3)
    ball = Ball(100, 100, 5, -3)
    
    # Store initial position
    initial_x = ball.x
    initial_y = ball.y
    
    # Move the ball
    ball.move()
    
    # Check that position has changed according to velocity
    expected_x = initial_x + 5
    expected_y = initial_y + (-3)
    
    assert ball.x == expected_x
    assert ball.y == expected_y


# Test one small core rule: paddle movement
def test_paddle_movement():
    """Test basic paddle movement functionality."""
    from brick_breaker.paddle import Paddle
    
    # Create a paddle at position (100, 300)
    paddle = Paddle(100, 300)
    
    # Store initial position
    initial_x = paddle.x
    
    # Move paddle right
    paddle.move_right()
    
    # Check that position has changed correctly
    assert paddle.x == initial_x + 10
    
    # Move paddle left
    paddle.move_left()
    
    # Check that position has changed correctly
    assert paddle.x == initial_x


# Test one small core rule: brick destruction
def test_brick_destruction():
    """Test basic brick destruction functionality."""
    from brick_breaker.brick import Brick
    
    # Create a brick at position (50, 50)
    brick = Brick(50, 50)
    
    # Check that brick exists initially
    assert brick.exists is True
    
    # Destroy the brick
    brick.destroy()
    
    # Check that brick no longer exists
    assert brick.exists is False


# Test one small core rule: scoring
def test_scoring():
    """Test basic scoring functionality."""
    from brick_breaker.score import Score
    
    # Create a score object
    score = Score()
    
    # Check initial score
    assert score.value == 0
    
    # Update score
    score.update(10)
    
    # Check updated score
    assert score.value == 10


# Test that main function runs without error
def test_main_function():
    """Test that main function executes without throwing exceptions."""
    from Main import main
    
    # Mock pygame.init to avoid actual initialization
    with patch('pygame.init'):
        # Mock the Game.run method to avoid full game execution
        with patch('brick_breaker.game.Game.run') as mock_run:
            # Call main function
            result = main()
            
            # Verify that run was called
            mock_run.assert_called_once()
            
            # Verify return value
            assert result == "Game finished"
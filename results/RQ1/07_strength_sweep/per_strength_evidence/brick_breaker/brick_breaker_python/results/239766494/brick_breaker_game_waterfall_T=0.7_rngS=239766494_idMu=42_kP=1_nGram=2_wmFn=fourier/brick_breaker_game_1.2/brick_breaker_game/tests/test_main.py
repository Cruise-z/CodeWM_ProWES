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
    # Import the collision module directly since it's pure logic
    from brick_breaker.collision import check_collision
    
    # Test case 1: Ball collides with brick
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
    
    result = check_collision(ball_rect, brick_rect)
    assert result is True
    
    # Test case 2: Ball does not collide with brick
    ball_rect.left = 10
    ball_rect.right = 20
    ball_rect.top = 10
    ball_rect.bottom = 20
    
    brick_rect.left = 30
    brick_rect.right = 40
    brick_rect.top = 30
    brick_rect.bottom = 40
    
    result = check_collision(ball_rect, brick_rect)
    assert result is False


# Test one small core rule: ball movement
def test_ball_movement():
    """Test basic ball movement functionality."""
    from brick_breaker.ball import Ball
    
    # Create a ball at position (100, 100) with velocity (5, -3)
    ball = Ball(100, 100, 5, -3)
    
    # Move the ball
    ball.move()
    
    # Check new position
    expected_x = 100 + 5
    expected_y = 100 + (-3)
    assert ball.x == expected_x
    assert ball.y == expected_y
    
    # Check that velocity remains unchanged
    assert ball.dx == 5
    assert ball.dy == -3


# Test one small core rule: paddle movement
def test_paddle_movement():
    """Test basic paddle movement functionality."""
    from brick_breaker.paddle import Paddle
    
    # Create a paddle at position (100, 500) with width 100
    paddle = Paddle(100, 500, 100)
    
    # Move the paddle right
    paddle.move_right()
    
    # Check new position
    expected_x = 100 + 10  # Default step size
    assert paddle.x == expected_x
    
    # Move the paddle left
    paddle.move_left()
    
    # Check new position
    expected_x = 100  # Should be back to original position
    assert paddle.x == expected_x


# Test one small core rule: brick destruction
def test_brick_destruction():
    """Test basic brick destruction functionality."""
    from brick_breaker.brick import Brick
    
    # Create a brick at position (100, 100) with dimensions 50x20
    brick = Brick(100, 100, 50, 20)
    
    # Check initial state
    assert brick.is_destroyed is False
    assert brick.rect.left == 100
    assert brick.rect.top == 100
    assert brick.rect.width == 50
    assert brick.rect.height == 20
    
    # Destroy the brick
    brick.destroy()
    
    # Check that brick is destroyed
    assert brick.is_destroyed is True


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
    
    # Update score again
    score.update(5)
    
    # Check updated score
    assert score.value == 15


# Test that main function runs without error
def test_main_function():
    """Test that main function runs without error."""
    # Patch pygame.init to avoid actual initialization
    with patch('pygame.init'):
        # Patch pygame.display.set_mode to avoid window creation
        with patch('pygame.display.set_mode'):
            # Patch the game loop to exit immediately
            with patch('sys.exit') as mock_exit:
                # Mock the game run method to return immediately
                with patch('brick_breaker.game.Game.run') as mock_run:
                    mock_run.return_value = None
                    
                    # Import main function
                    from Main import main
                    
                    # Run main function
                    result = main()
                    
                    # Check result
                    assert result == "Game finished"
                    
                    # Verify game was instantiated and run
                    mock_run.assert_called_once()
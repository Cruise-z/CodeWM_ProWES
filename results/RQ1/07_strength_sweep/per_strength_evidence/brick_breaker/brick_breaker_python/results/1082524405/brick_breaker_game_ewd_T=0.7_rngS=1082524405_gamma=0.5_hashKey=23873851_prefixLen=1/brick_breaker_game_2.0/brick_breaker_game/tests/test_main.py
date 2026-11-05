"""Automated tests for the Brick Breaker game protocol compliance."""

import sys
from unittest.mock import Mock, patch

# Test the basic runtime wiring
def test_game_initialization() -> None:
    """Test that the game can be initialized without errors."""
    try:
        from brick_breaker.game import Game
        game = Game()
        assert game is not None
    except Exception as e:
        pytest.fail(f"Failed to initialize Game: {e}")


# Test one small core rule: collision detection
def test_collision_detection() -> None:
    """Test basic collision detection functionality."""
    from brick_breaker.collision import check_collision
    from brick_breaker.ball import Ball
    from brick_breaker.paddle import Paddle
    
    # Create a ball and paddle
    ball = Ball(100, 100, 5, 5)
    paddle = Paddle(90, 150, 80, 10)
    
    # Test collision - should collide
    assert check_collision(ball, paddle) == True
    
    # Move ball away from paddle
    ball.x = 200
    ball.y = 200
    
    # Test no collision
    assert check_collision(ball, paddle) == False


# Test one small core rule: ball movement
def test_ball_movement() -> None:
    """Test basic ball movement functionality."""
    from brick_breaker.ball import Ball
    
    # Create a ball at position (100, 100) moving right and down
    ball = Ball(100, 100, 5, 5)
    
    # Store initial position
    initial_x = ball.x
    initial_y = ball.y
    
    # Move the ball
    ball.move()
    
    # Check that position changed correctly
    assert ball.x == initial_x + 5
    assert ball.y == initial_y + 5


# Test one small core rule: paddle movement
def test_paddle_movement() -> None:
    """Test basic paddle movement functionality."""
    from brick_breaker.paddle import Paddle
    
    # Create a paddle at position (100, 150)
    paddle = Paddle(100, 150, 80, 10)
    
    # Store initial position
    initial_x = paddle.x
    
    # Move the paddle right
    paddle.move(10)
    
    # Check that position changed correctly
    assert paddle.x == initial_x + 10


# Test one small core rule: brick destruction
def test_brick_destruction() -> None:
    """Test basic brick destruction functionality."""
    from brick_breaker.brick import Brick
    
    # Create a brick
    brick = Brick(50, 50, 60, 20)
    
    # Check that brick exists
    assert brick.exists is True
    
    # Destroy the brick
    brick.destroy()
    
    # Check that brick is destroyed
    assert brick.exists is False


# Test one small core rule: scoring
def test_scoring() -> None:
    """Test basic scoring functionality."""
    from brick_breaker.score import Score
    
    # Create a score object
    score = Score()
    
    # Check initial score
    assert score.value == 0
    
    # Add points
    score.update(10)
    
    # Check updated score
    assert score.value == 10


# Test the main function runs without error
def test_main_function() -> None:
    """Test that the main function runs without errors."""
    try:
        from Main import main
        # Mock pygame.init to avoid actual initialization
        with patch('pygame.init'):
            # Mock the game run method to prevent actual game loop
            with patch('brick_breaker.game.Game.run') as mock_run:
                main()
                # Verify that run was called
                mock_run.assert_called_once()
    except Exception as e:
        pytest.fail(f"Main function failed: {e}")
"""Automated tests for the brick breaker game protocol compliance."""

import sys
from unittest.mock import Mock, patch

# Test basic runtime wiring
def test_game_initialization():
    """Test that the game can be initialized without errors."""
    from brick_breaker.game import Game
    
    # Create a game instance
    game = Game()
    
    # Verify that the game has the expected attributes
    assert hasattr(game, 'ball')
    assert hasattr(game, 'paddle')
    assert hasattr(game, 'bricks')
    assert hasattr(game, 'score')


# Test one small core rule: collision detection
def test_collision_detection():
    """Test basic collision detection functionality."""
    from brick_breaker.collision import check_collision
    from brick_breaker.ball import Ball
    from brick_breaker.brick import Brick
    
    # Create a ball and brick at known positions
    ball = Ball(100, 100)
    brick = Brick(110, 110, 50, 20)
    
    # Test collision when ball is near brick
    result = check_collision(ball, brick)
    assert result is True
    
    # Test no collision when ball is far from brick
    ball_far = Ball(200, 200)
    result = check_collision(ball_far, brick)
    assert result is False


# Test one small core rule: ball movement
def test_ball_movement():
    """Test basic ball movement functionality."""
    from brick_breaker.ball import Ball
    
    # Create a ball at initial position
    ball = Ball(100, 100)
    
    # Store initial position
    initial_x = ball.x
    initial_y = ball.y
    
    # Move the ball
    ball.move()
    
    # Check that position changed
    assert ball.x != initial_x or ball.y != initial_y


# Test one small core rule: paddle movement
def test_paddle_movement():
    """Test basic paddle movement functionality."""
    from brick_breaker.paddle import Paddle
    
    # Create a paddle at initial position
    paddle = Paddle(100, 300)
    
    # Store initial position
    initial_x = paddle.x
    
    # Move the paddle right
    paddle.move(10)
    
    # Check that position changed
    assert paddle.x > initial_x


# Test one small core rule: brick destruction
def test_brick_destruction():
    """Test basic brick destruction functionality."""
    from brick_breaker.brick import Brick
    
    # Create a brick
    brick = Brick(100, 100, 50, 20)
    
    # Verify brick exists
    assert brick.exists is True
    
    # Destroy the brick
    brick.destroy()
    
    # Verify brick is destroyed
    assert brick.exists is False


# Test one small core rule: scoring
def test_scoring():
    """Test basic scoring functionality."""
    from brick_breaker.score import Score
    
    # Create a score object
    score = Score()
    
    # Verify initial score
    assert score.value == 0
    
    # Update score
    score.update(10)
    
    # Verify score increased
    assert score.value == 10


# Test that main function runs without error
def test_main_function():
    """Test that the main function executes without error."""
    from Main import main
    
    # Mock pygame to avoid display issues
    with patch('pygame.init'):
        with patch('pygame.display.set_mode'):
            with patch('pygame.time.Clock'):
                with patch('pygame.event.get') as mock_event_get:
                    # Mock event to quit immediately
                    mock_event_get.return_value = [Mock(type=pygame.QUIT)]
                    
                    # Call main function
                    result = main()
                    
                    # Verify it returns expected string
                    assert result == "Game finished"
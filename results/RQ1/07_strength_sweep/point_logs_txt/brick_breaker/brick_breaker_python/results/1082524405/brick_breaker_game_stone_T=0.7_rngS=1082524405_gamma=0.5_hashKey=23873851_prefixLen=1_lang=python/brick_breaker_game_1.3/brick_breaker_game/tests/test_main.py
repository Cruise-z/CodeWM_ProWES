"""Automated tests for the Brick Breaker game protocol compliance."""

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
        pytest.fail(f"Failed to import Game class: {e}")


# Test basic runtime wiring - that main function runs without error
def test_main_function_runs():
    """Test that the main function executes without throwing an exception."""
    try:
        from Main import main
        # Mock pygame.init to avoid actual display initialization
        with patch('pygame.init'):
            main()
    except Exception as e:
        pytest.fail(f"Main function failed with exception: {e}")


# Test one small collision rule
def test_collision_detection():
    """Test basic collision detection functionality."""
    from brick_breaker.collision import check_collision
    from brick_breaker.ball import Ball
    from brick_breaker.paddle import Paddle
    
    # Create a ball and paddle
    ball = Ball(100, 100, 5, 5)
    paddle = Paddle(90, 200, 100, 20)
    
    # Test collision - should return True when ball hits paddle
    assert check_collision(ball, paddle) == True
    
    # Test no collision - ball above paddle
    ball.y = 150
    assert check_collision(ball, paddle) == False


# Test one small movement rule
def test_ball_movement():
    """Test basic ball movement functionality."""
    from brick_breaker.ball import Ball
    
    # Create a ball at position (100, 100) moving right and down
    ball = Ball(100, 100, 5, 5)
    
    # Move the ball
    ball.move()
    
    # Check that the ball has moved
    assert ball.x == 105
    assert ball.y == 105


# Test one small scoring rule
def test_score_update():
    """Test basic score update functionality."""
    from brick_breaker.score import Score
    
    # Create a score object
    score = Score()
    
    # Update score
    score.update(10)
    
    # Check that the score was updated
    assert score.value == 10
    
    # Update score again
    score.update(5)
    
    # Check that the score was updated cumulatively
    assert score.value == 15
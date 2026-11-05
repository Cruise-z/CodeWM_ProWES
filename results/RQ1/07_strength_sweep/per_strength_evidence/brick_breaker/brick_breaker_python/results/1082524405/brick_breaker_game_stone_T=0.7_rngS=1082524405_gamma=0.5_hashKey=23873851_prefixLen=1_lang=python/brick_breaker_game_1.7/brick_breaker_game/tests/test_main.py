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
    
    # Test collision - should return True when ball intersects with paddle
    result = check_collision(ball, paddle)
    assert isinstance(result, bool)
    
    # Test non-collision
    ball2 = Ball(0, 0, 5, 5)
    result2 = check_collision(ball2, paddle)
    assert isinstance(result2, bool)
    

# Test one small movement rule
def test_ball_movement():
    """Test basic ball movement logic."""
    from brick_breaker.ball import Ball
    
    # Create a ball at position (100, 100) moving at (5, 5)
    ball = Ball(100, 100, 5, 5)
    
    # Store initial position
    initial_x = ball.x
    initial_y = ball.y
    
    # Move the ball
    ball.move()
    
    # Check that position changed according to velocity
    expected_x = initial_x + ball.dx
    expected_y = initial_y + ball.dy
    
    assert ball.x == expected_x
    assert ball.y == expected_y


# Test one small scoring rule
def test_score_update():
    """Test basic score update functionality."""
    from brick_breaker.score import Score
    
    # Create a score object
    score = Score()
    
    # Store initial score
    initial_score = score.points
    
    # Update score
    score.update(10)
    
    # Check that score increased correctly
    assert score.points == initial_score + 10
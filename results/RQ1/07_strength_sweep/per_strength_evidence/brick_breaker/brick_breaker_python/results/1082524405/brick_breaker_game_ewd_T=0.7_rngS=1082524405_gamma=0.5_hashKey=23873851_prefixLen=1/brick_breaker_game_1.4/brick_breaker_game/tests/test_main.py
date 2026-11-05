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


# Test one small movement rule
def test_ball_movement():
    """Test basic ball movement functionality."""
    from brick_breaker.ball import Ball
    
    # Create a ball at position (100, 100) with velocity (5, -5)
    ball = Ball(100, 100, 5, -5)
    
    # Move the ball
    ball.move()
    
    # Check new position
    assert ball.x == 105  # 100 + 5
    assert ball.y == 95   # 100 - 5


# Test one small scoring rule
def test_score_update():
    """Test basic score update functionality."""
    from brick_breaker.score import Score
    
    score = Score()
    
    # Update score
    score.update(10)
    
    # Check score
    assert score.value == 10


# Test that all required modules can be imported
def test_all_modules_import():
    """Test that all core modules can be imported successfully."""
    modules_to_import = [
        'brick_breaker.game',
        'brick_breaker.ball',
        'brick_breaker.paddle',
        'brick_breaker.brick',
        'brick_breaker.collision',
        'brick_breaker.score'
    ]
    
    for module in modules_to_import:
        try:
            __import__(module)
        except ImportError as e:
            pytest.fail(f"Failed to import {module}: {e}")
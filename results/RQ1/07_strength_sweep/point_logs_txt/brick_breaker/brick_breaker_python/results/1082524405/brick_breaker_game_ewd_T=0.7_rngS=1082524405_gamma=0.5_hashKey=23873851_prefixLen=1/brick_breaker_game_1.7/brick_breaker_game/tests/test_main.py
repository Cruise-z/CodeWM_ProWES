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
    
    # Test ball colliding with paddle
    ball_rect = Mock()
    ball_rect.colliderect.return_value = True
    
    paddle_rect = Mock()
    
    result = check_collision(ball_rect, paddle_rect)
    assert result is True
    
    # Test ball not colliding with paddle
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
    
    assert score.points == 10


# Test game orchestration
def test_game_run():
    """Test that game.run() method can be called without errors."""
    from brick_breaker.game import Game
    
    # Create a mock game instance
    game = Game()
    
    # Mock the necessary components to avoid actual rendering
    with patch.object(game, 'update') as mock_update, \
         patch.object(game, 'draw') as mock_draw, \
         patch.object(game, 'handle_events') as mock_handle_events, \
         patch('pygame.time.Clock.tick'):
        
        # Call run method with a limited number of iterations
        game.running = True
        game.run()
        
        # Verify that key methods were called
        mock_handle_events.assert_called()
        mock_update.assert_called()
        mock_draw.assert_called()
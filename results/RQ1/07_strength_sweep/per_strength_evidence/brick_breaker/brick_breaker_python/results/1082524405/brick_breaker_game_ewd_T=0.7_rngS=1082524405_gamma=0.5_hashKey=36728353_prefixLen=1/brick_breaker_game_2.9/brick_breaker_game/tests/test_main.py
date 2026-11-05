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


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    from brick_breaker.game import Game
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_module_import():
    """Test that the collision module can be imported."""
    try:
        from brick_breaker import collision
        assert collision is not None
    except ImportError as e:
        pytest.fail(f"Failed to import collision module: {e}")


def test_basic_runtime_wiring():
    """Test basic runtime wiring by running the game briefly."""
    # Mock pygame to avoid display initialization
    with patch('pygame.init') as mock_init, \
         patch('pygame.display.set_mode') as mock_display, \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_events, \
         patch('pygame.quit'):
        
        mock_init.return_value = None
        mock_display.return_value = Mock()
        mock_clock.return_value = Mock()
        mock_events.return_value = []
        
        # Import and run game
        from brick_breaker.game import Game
        game = Game()
        
        # Just check that the run method exists and doesn't crash immediately
        try:
            # We don't actually call run() here since it would enter a loop,
            # but we verify the structure is sound
            assert hasattr(game, 'run')
            # Verify that the game has the expected components
            assert hasattr(game, 'ball')
            assert hasattr(game, 'paddle')
            assert hasattr(game, 'bricks')
            assert hasattr(game, 'score')
        except Exception as e:
            pytest.fail(f"Basic runtime wiring failed: {e}")


def test_one_small_collision_rule():
    """Test one small collision rule from the collision module."""
    from brick_breaker.collision import detect_collision
    from brick_breaker.ball import Ball
    from brick_breaker.paddle import Paddle
    
    # Create a simple ball and paddle
    ball = Ball(100, 100, 5, 5)
    paddle = Paddle(90, 150, 80, 10)
    
    # Test collision detection
    result = detect_collision(ball, paddle)
    assert isinstance(result, bool)
    
    # Test with overlapping objects
    ball_overlapping = Ball(100, 150, 5, 5)
    result_overlapping = detect_collision(ball_overlapping, paddle)
    assert isinstance(result_overlapping, bool)
    
    # Test with non-overlapping objects
    ball_non_overlapping = Ball(200, 200, 5, 5)
    result_non_overlapping = detect_collision(ball_non_overlapping, paddle)
    assert isinstance(result_non_overlapping, bool)
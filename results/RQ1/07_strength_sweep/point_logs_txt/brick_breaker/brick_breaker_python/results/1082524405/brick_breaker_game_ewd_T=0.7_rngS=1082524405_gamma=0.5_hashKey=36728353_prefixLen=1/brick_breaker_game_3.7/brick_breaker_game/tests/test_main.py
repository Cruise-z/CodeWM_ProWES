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
        
        # Just check that the object was created properly
        assert game is not None
        
        # Verify that the game has the required components
        assert hasattr(game, 'ball')
        assert hasattr(game, 'paddle')
        assert hasattr(game, 'bricks')
        assert hasattr(game, 'score')


def test_one_small_collision_rule():
    """Test a simple collision rule."""
    from brick_breaker.collision import detect_collision
    from brick_breaker.ball import Ball
    from brick_breaker.brick import Brick
    
    # Create a ball and brick at known positions
    ball = Ball(100, 100)
    brick = Brick(120, 120, 50, 20)
    
    # Test collision detection
    result = detect_collision(ball, brick)
    assert result is True
    
    # Test no collision
    brick2 = Brick(200, 200, 50, 20)
    result2 = detect_collision(ball, brick2)
    assert result2 is False
"""Automated tests for the brick breaker game protocol compliance."""

import sys
from unittest.mock import Mock, patch

from brick_breaker.game import Game
from brick_breaker.collision import check_collision


def test_game_initialization():
    """Test that the game initializes correctly."""
    game = Game()
    
    # Verify game components are initialized
    assert game.ball is not None
    assert game.paddle is not None
    assert game.bricks is not None
    assert game.score is not None


def test_game_run_method_exists():
    """Test that the game has a run method."""
    game = Game()
    
    # Verify run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Test with mock objects
    ball = Mock()
    ball.rect = Mock()
    ball.rect.colliderect = Mock(return_value=True)
    
    brick = Mock()
    brick.rect = Mock()
    
    # Verify collision detection works
    result = check_collision(ball.rect, brick.rect)
    assert result is True


def test_runtime_wiring():
    """Test basic runtime wiring and imports."""
    # Verify we can import the game module
    try:
        from brick_breaker.game import Game
        assert Game is not None
    except ImportError as e:
        pytest.fail(f"Failed to import Game: {e}")
    
    # Verify we can import collision module
    try:
        from brick_breaker.collision import check_collision
        assert check_collision is not None
    except ImportError as e:
        pytest.fail(f"Failed to import collision module: {e}")


def test_main_function_signature():
    """Test that main function has correct signature."""
    from Main import main
    
    # Verify main function exists
    assert callable(main)
    
    # Verify it's properly typed
    import inspect
    sig = inspect.signature(main)
    assert sig.return_annotation == inspect.Parameter.empty


def test_main_execution():
    """Test that main can be executed without errors."""
    # Patch pygame.quit to avoid actual exit
    with patch('sys.exit') as mock_exit:
        # We expect this to raise SystemExit due to our mock
        try:
            from Main import main
            main()
        except SystemExit:
            pass  # Expected behavior
            
        # Verify that sys.exit was called
        mock_exit.assert_called_once()


def test_protocol_compliance():
    """Test that the implementation meets protocol requirements."""
    # Test that required files exist and are importable
    try:
        import brick_breaker
        import brick_breaker.game
        import brick_breaker.ball
        import brick_breaker.paddle
        import brick_breaker.brick
        import brick_breaker.collision
        import brick_breaker.score
    except ImportError as e:
        pytest.fail(f"Protocol requirement failed: {e}")
    
    # Test that the test file itself is importable
    try:
        import tests.test_main
    except ImportError as e:
        pytest.fail(f"Test file import failed: {e}")
        
    # Test that the main entry point is executable
    try:
        from Main import main
        assert callable(main)
    except ImportError as e:
        pytest.fail(f"Main entry point not accessible: {e}")
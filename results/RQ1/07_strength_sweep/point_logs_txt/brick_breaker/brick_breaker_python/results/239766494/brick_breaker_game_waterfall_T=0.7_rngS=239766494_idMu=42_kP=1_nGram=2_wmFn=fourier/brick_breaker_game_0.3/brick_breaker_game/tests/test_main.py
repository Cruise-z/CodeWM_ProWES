"""Automated tests for the brick breaker game protocol compliance."""

import sys
from unittest.mock import Mock, patch

import pytest

from brick_breaker.game import Game
from brick_breaker.collision import check_collision


def test_game_initialization():
    """Test that the game initializes correctly."""
    game = Game(title="Test Game", width=800, height=600)
    
    assert game.title == "Test Game"
    assert game.width == 800
    assert game.height == 600
    assert hasattr(game, 'ball')
    assert hasattr(game, 'paddle')
    assert hasattr(game, 'bricks')
    assert hasattr(game, 'score')


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create mock objects for testing
    ball = Mock()
    ball.x = 100
    ball.y = 100
    ball.radius = 10
    
    brick = Mock()
    brick.x = 100
    brick.y = 100
    brick.width = 50
    brick.height = 20
    
    # Test collision
    result = check_collision(ball, brick)
    assert result is True


def test_game_run_method_exists():
    """Test that the game has a run method."""
    game = Game(title="Test Game", width=800, height=600)
    
    # Check that run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_main_function_importable():
    """Test that main function can be imported without errors."""
    try:
        from Main import main
        assert callable(main)
    except ImportError:
        pytest.fail("Could not import main function from Main module")


def test_main_function_signature():
    """Test that main function has correct signature."""
    from Main import main
    
    # Should accept no arguments and return an integer
    import inspect
    sig = inspect.signature(main)
    assert len(sig.parameters) == 0
    assert sig.return_annotation == int


def test_game_dependencies_available():
    """Test that all required game modules are available."""
    try:
        from brick_breaker.ball import Ball
        from brick_breaker.paddle import Paddle
        from brick_breaker.brick import Brick
        from brick_breaker.collision import check_collision
        from brick_breaker.score import Score
        from brick_breaker.game import Game
        
        # Test that we can create instances
        ball = Ball(100, 100)
        paddle = Paddle(100, 100)
        brick = Brick(100, 100, 50, 20)
        score = Score()
        
        assert isinstance(ball, Ball)
        assert isinstance(paddle, Paddle)
        assert isinstance(brick, Brick)
        assert isinstance(score, Score)
        
    except ImportError as e:
        pytest.fail(f"Missing required module: {e}")
    except Exception as e:
        pytest.fail(f"Error creating game objects: {e}")


@patch('sys.exit')
def test_main_function_exit_code(mock_exit):
    """Test that main function exits with correct code."""
    from Main import main
    
    # Mock the game run to avoid actual pygame initialization
    with patch('brick_breaker.game.Game.run'):
        result = main()
        assert result == 0
        mock_exit.assert_called_once_with(0)


def test_protocol_compliance():
    """Test that the implementation meets protocol requirements."""
    # Test that required files exist and are importable
    required_files = [
        'Main.py',
        'brick_breaker/__init__.py',
        'brick_breaker/game.py',
        'brick_breaker/ball.py',
        'brick_breaker/paddle.py',
        'brick_breaker/brick.py',
        'brick_breaker/collision.py',
        'brick_breaker/score.py',
        'tests/test_main.py'
    ]
    
    # Check imports work
    import Main
    import brick_breaker.game
    import brick_breaker.ball
    import brick_breaker.paddle
    import brick_breaker.brick
    import brick_breaker.collision
    import brick_breaker.score
    
    # Verify the main entry point works
    assert hasattr(Main, 'main')
    assert callable(Main.main)
    
    # Verify game components exist
    assert hasattr(brick_breaker.game, 'Game')
    assert hasattr(brick_breaker.ball, 'Ball')
    assert hasattr(brick_breaker.paddle, 'Paddle')
    assert hasattr(brick_breaker.brick, 'Brick')
    assert hasattr(brick_breaker.collision, 'check_collision')
    assert hasattr(brick_breaker.score, 'Score')
    
    # Verify the test file itself can be imported
    import tests.test_main
    assert hasattr(tests.test_main, 'test_protocol_compliance')
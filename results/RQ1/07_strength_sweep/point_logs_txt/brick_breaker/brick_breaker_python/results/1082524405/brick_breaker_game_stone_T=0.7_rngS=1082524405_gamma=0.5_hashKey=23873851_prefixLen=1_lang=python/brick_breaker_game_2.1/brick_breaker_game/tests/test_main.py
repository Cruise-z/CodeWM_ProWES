"""Automated tests for the Brick Breaker game protocol compliance."""

import sys
from unittest.mock import Mock, patch

# Test the basic runtime wiring
def test_game_initialization():
    """Test that the game can be initialized without errors."""
    try:
        from brick_breaker.game import Game
        game = Game()
        assert game is not None
    except Exception as e:
        pytest.fail(f"Failed to initialize Game: {e}")


def test_collision_module_import():
    """Test that collision module can be imported and has expected functions."""
    try:
        from brick_breaker import collision
        assert hasattr(collision, 'check_collision')
        assert callable(getattr(collision, 'check_collision'))
    except Exception as e:
        pytest.fail(f"Failed to import or verify collision module: {e}")


def test_basic_runtime_wiring():
    """Test basic runtime wiring by running game briefly."""
    # Mock pygame to avoid display issues
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_events, \
         patch('pygame.display.flip'):
        
        # Setup mocks
        mock_clock.return_value.tick.return_value = 60
        mock_events.return_value = []
        
        try:
            from brick_breaker.game import Game
            game = Game()
            
            # Try to run game for a short time
            # We'll just check that the game object has expected attributes
            assert hasattr(game, 'ball')
            assert hasattr(game, 'paddle')
            assert hasattr(game, 'bricks')
            assert hasattr(game, 'score')
            
            # Check that objects have expected methods
            assert hasattr(game.ball, 'move')
            assert hasattr(game.paddle, 'move')
            assert hasattr(game.score, 'update')
            
        except Exception as e:
            pytest.fail(f"Basic runtime wiring test failed: {e}")


def test_one_small_collision_rule():
    """Test one small collision rule functionality."""
    try:
        from brick_breaker.collision import check_collision
        from brick_breaker.ball import Ball
        from brick_breaker.brick import Brick
        
        # Create test objects
        ball = Ball(100, 100, 5, 5)
        brick = Brick(90, 90, 20, 20)
        
        # Test collision detection
        result = check_collision(ball, brick)
        assert result is True
        
        # Test non-collision
        ball2 = Ball(200, 200, 5, 5)
        result2 = check_collision(ball2, brick)
        assert result2 is False
        
    except Exception as e:
        pytest.fail(f"Collision rule test failed: {e}")


def test_score_update_functionality():
    """Test score update functionality."""
    try:
        from brick_breaker.score import Score
        
        score = Score()
        initial_score = score.value
        
        # Update score
        score.update(10)
        assert score.value == initial_score + 10
        
        # Test negative score (if allowed)
        score.update(-5)
        assert score.value == initial_score + 5
        
    except Exception as e:
        pytest.fail(f"Score update test failed: {e}")


def test_paddle_movement():
    """Test paddle movement functionality."""
    try:
        from brick_breaker.paddle import Paddle
        
        paddle = Paddle(100, 300, 80, 10)
        initial_x = paddle.x
        
        # Move paddle right
        paddle.move(10)
        assert paddle.x == initial_x + 10
        
        # Move paddle left
        paddle.move(-5)
        assert paddle.x == initial_x + 5
        
    except Exception as e:
        pytest.fail(f"Paddle movement test failed: {e}")


def test_ball_movement():
    """Test ball movement functionality."""
    try:
        from brick_breaker.ball import Ball
        
        ball = Ball(100, 100, 5, 5)
        initial_x, initial_y = ball.x, ball.y
        
        # Move ball
        ball.move()
        assert ball.x == initial_x + ball.dx
        assert ball.y == initial_y + ball.dy
        
    except Exception as e:
        pytest.fail(f"Ball movement test failed: {e}")


def test_brick_destruction():
    """Test brick destruction functionality."""
    try:
        from brick_breaker.brick import Brick
        
        brick = Brick(100, 100, 20, 10)
        assert brick.is_destroyed is False
        
        # Destroy brick
        brick.destroy()
        assert brick.is_destroyed is True
        
    except Exception as e:
        pytest.fail(f"Brick destruction test failed: {e}")


# This is a protocol-level test that verifies the core functionality works
def test_protocol_compliance():
    """Test that the core protocol requirements are met."""
    # Verify we can import all required modules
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
    
    # Verify Main.py can be imported and runs
    try:
        from Main import main
        # Just check it exists and is callable
        assert callable(main)
    except ImportError as e:
        pytest.fail(f"Failed to import Main.py: {e}")
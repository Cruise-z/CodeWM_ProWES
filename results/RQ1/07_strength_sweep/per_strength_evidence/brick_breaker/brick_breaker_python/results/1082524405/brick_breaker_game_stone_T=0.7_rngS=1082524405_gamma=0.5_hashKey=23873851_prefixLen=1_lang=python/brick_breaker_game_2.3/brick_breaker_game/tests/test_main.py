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
            # We'll just check that the basic structure works
            assert hasattr(game, 'ball')
            assert hasattr(game, 'paddle')
            assert hasattr(game, 'bricks')
            assert hasattr(game, 'score')
            
        except Exception as e:
            pytest.fail(f"Basic runtime wiring failed: {e}")


def test_collision_detection_logic():
    """Test one small collision detection rule."""
    try:
        from brick_breaker.collision import check_collision
        from brick_breaker.ball import Ball
        from brick_breaker.paddle import Paddle
        
        # Create test objects
        ball = Ball(100, 100)
        paddle = Paddle(90, 300)
        
        # Test collision detection
        result = check_collision(ball, paddle)
        assert isinstance(result, bool)
        
    except Exception as e:
        pytest.fail(f"Collision detection test failed: {e}")


def test_score_module_import():
    """Test that score module can be imported."""
    try:
        from brick_breaker import score
        assert hasattr(score, 'Score')
    except Exception as e:
        pytest.fail(f"Failed to import score module: {e}")


def test_ball_movement():
    """Test basic ball movement functionality."""
    try:
        from brick_breaker.ball import Ball
        
        # Create ball at position (100, 100)
        ball = Ball(100, 100)
        
        # Verify initial state
        assert ball.x == 100
        assert ball.y == 100
        assert hasattr(ball, 'move')
        assert hasattr(ball, 'bounce')
        
    except Exception as e:
        pytest.fail(f"Ball movement test failed: {e}")


def test_paddle_movement():
    """Test basic paddle movement functionality."""
    try:
        from brick_breaker.paddle import Paddle
        
        # Create paddle at position (90, 300)
        paddle = Paddle(90, 300)
        
        # Verify initial state
        assert paddle.x == 90
        assert paddle.y == 300
        assert hasattr(paddle, 'move')
        
    except Exception as e:
        pytest.fail(f"Paddle movement test failed: {e}")


def test_brick_functionality():
    """Test basic brick functionality."""
    try:
        from brick_breaker.brick import Brick
        
        # Create a brick
        brick = Brick(50, 50, 1)
        
        # Verify initial state
        assert brick.x == 50
        assert brick.y == 50
        assert brick.health == 1
        assert hasattr(brick, 'destroy')
        
    except Exception as e:
        pytest.fail(f"Brick functionality test failed: {e}")


# Additional test to ensure all required modules are importable
def test_all_modules_importable():
    """Test that all core modules can be imported successfully."""
    modules_to_test = [
        'brick_breaker.game',
        'brick_breaker.ball', 
        'brick_breaker.paddle',
        'brick_breaker.brick',
        'brick_breaker.collision',
        'brick_breaker.score'
    ]
    
    for module_name in modules_to_test:
        try:
            __import__(module_name)
        except ImportError as e:
            pytest.fail(f"Failed to import {module_name}: {e}")
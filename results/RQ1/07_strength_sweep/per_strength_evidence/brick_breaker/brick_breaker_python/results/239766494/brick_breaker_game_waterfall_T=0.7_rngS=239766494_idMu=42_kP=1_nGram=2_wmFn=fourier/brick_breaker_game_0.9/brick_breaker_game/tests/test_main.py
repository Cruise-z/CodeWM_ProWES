"""Automated tests for the brick breaker game protocol compliance."""

import sys
from unittest.mock import Mock, patch

# Test basic runtime wiring
def test_runtime_wiring():
    """Test that the game can be imported and instantiated."""
    try:
        from brick_breaker.game import Game
        game = Game()
        assert game is not None
        assert hasattr(game, 'run')
    except ImportError as e:
        pytest.fail(f"Failed to import Game: {e}")
    except Exception as e:
        pytest.fail(f"Failed to instantiate Game: {e}")


# Test one small core rule: collision detection
def test_collision_detection():
    """Test basic collision detection functionality."""
    try:
        from brick_breaker.collision import check_collision
        from brick_breaker.ball import Ball
        from brick_breaker.paddle import Paddle
        from brick_breaker.brick import Brick
        
        # Create test objects
        ball = Ball(100, 100, 5, 5)
        paddle = Paddle(90, 200, 100, 20)
        brick = Brick(100, 100, 50, 20)
        
        # Test collision between ball and brick
        result = check_collision(ball, brick)
        assert result is True
        
        # Test no collision
        ball.x = 200
        ball.y = 200
        result = check_collision(ball, brick)
        assert result is False
        
    except ImportError as e:
        pytest.fail(f"Failed to import collision components: {e}")
    except Exception as e:
        pytest.fail(f"Collision detection test failed: {e}")


# Test one small core rule: ball movement
def test_ball_movement():
    """Test basic ball movement functionality."""
    try:
        from brick_breaker.ball import Ball
        
        # Create ball at origin
        ball = Ball(0, 0, 5, 5)
        
        # Move ball
        ball.move()
        
        # Check position changed
        assert ball.x == 5
        assert ball.y == 5
        
    except ImportError as e:
        pytest.fail(f"Failed to import Ball: {e}")
    except Exception as e:
        pytest.fail(f"Ball movement test failed: {e}")


# Test one small core rule: paddle movement
def test_paddle_movement():
    """Test basic paddle movement functionality."""
    try:
        from brick_breaker.paddle import Paddle
        
        # Create paddle
        paddle = Paddle(100, 100, 100, 20)
        
        # Move paddle right
        paddle.move(10)
        assert paddle.x == 110
        
        # Move paddle left
        paddle.move(-5)
        assert paddle.x == 105
        
    except ImportError as e:
        pytest.fail(f"Failed to import Paddle: {e}")
    except Exception as e:
        pytest.fail(f"Paddle movement test failed: {e}")


# Test one small core rule: brick destruction
def test_brick_destruction():
    """Test basic brick destruction functionality."""
    try:
        from brick_breaker.brick import Brick
        
        # Create brick
        brick = Brick(100, 100, 50, 20)
        
        # Check brick exists
        assert brick.exists is True
        
        # Destroy brick
        brick.destroy()
        
        # Check brick is destroyed
        assert brick.exists is False
        
    except ImportError as e:
        pytest.fail(f"Failed to import Brick: {e}")
    except Exception as e:
        pytest.fail(f"Brick destruction test failed: {e}")


# Test one small core rule: scoring
def test_scoring():
    """Test basic scoring functionality."""
    try:
        from brick_breaker.score import Score
        
        # Create score
        score = Score()
        
        # Check initial score
        assert score.value == 0
        
        # Update score
        score.update(10)
        
        # Check updated score
        assert score.value == 10
        
    except ImportError as e:
        pytest.fail(f"Failed to import Score: {e}")
    except Exception as e:
        pytest.fail(f"Scoring test failed: {e}")


# Test that main function runs without error
def test_main_function():
    """Test that main function executes without raising exceptions."""
    try:
        from Main import main
        result = main()
        assert result == "Game finished"
    except ImportError as e:
        pytest.fail(f"Failed to import main function: {e}")
    except Exception as e:
        pytest.fail(f"Main function test failed: {e}")


# Test that game run method works
def test_game_run():
    """Test that game run method executes without error."""
    try:
        from brick_breaker.game import Game
        game = Game()
        
        # Mock the pygame methods to avoid display issues
        with patch('pygame.init'), \
             patch('pygame.display.set_mode'), \
             patch('pygame.time.Clock'), \
             patch('pygame.event.get') as mock_events, \
             patch('pygame.display.flip'):
            
            # Set up mock events to exit quickly
            mock_events.return_value = [Mock(type=pygame.QUIT)]
            
            # Run game for a short time (this should not raise an exception)
            # We're just checking it doesn't crash during setup
            try:
                game.run()
            except SystemExit:
                # Expected when pygame quits
                pass
                
    except ImportError as e:
        pytest.fail(f"Failed to import Game: {e}")
    except Exception as e:
        pytest.fail(f"Game run test failed: {e}")
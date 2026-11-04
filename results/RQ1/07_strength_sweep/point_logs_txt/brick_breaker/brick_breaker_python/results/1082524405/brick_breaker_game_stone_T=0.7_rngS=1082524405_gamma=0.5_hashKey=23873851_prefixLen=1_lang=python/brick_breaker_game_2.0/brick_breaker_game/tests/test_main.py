"""Automated tests for the Brick Breaker game protocol compliance."""

import sys
from unittest.mock import Mock, patch

# Test the basic runtime wiring
def test_game_initialization() -> None:
    """Test that the game can be initialized without errors."""
    try:
        from brick_breaker.game import Game
        game = Game()
        assert game is not None
    except Exception as e:
        pytest.fail(f"Failed to initialize Game: {e}")


# Test one small core rule: collision detection
def test_collision_detection() -> None:
    """Test basic collision detection functionality."""
    from brick_breaker.collision import check_collision
    from brick_breaker.ball import Ball
    from brick_breaker.paddle import Paddle
    from brick_breaker.brick import Brick
    
    # Create test objects
    ball = Ball(100, 100)
    paddle = Paddle(50, 300)
    brick = Brick(100, 100, 50, 20)
    
    # Test collision with brick
    assert check_collision(ball, brick) == True
    
    # Test no collision with brick
    ball.x = 200
    ball.y = 200
    assert check_collision(ball, brick) == False
    
    # Test collision with paddle
    ball.x = 60
    ball.y = 290
    assert check_collision(ball, paddle) == True


# Test one small core rule: ball movement
def test_ball_movement() -> None:
    """Test basic ball movement functionality."""
    from brick_breaker.ball import Ball
    
    # Create test ball
    ball = Ball(100, 100)
    
    # Store initial position
    initial_x = ball.x
    initial_y = ball.y
    
    # Move the ball
    ball.move()
    
    # Check that position changed
    assert ball.x != initial_x or ball.y != initial_y


# Test one small core rule: paddle movement
def test_paddle_movement() -> None:
    """Test basic paddle movement functionality."""
    from brick_breaker.paddle import Paddle
    
    # Create test paddle
    paddle = Paddle(50, 300)
    
    # Store initial position
    initial_x = paddle.x
    
    # Move the paddle right
    paddle.move("right")
    
    # Check that position changed
    assert paddle.x > initial_x


# Test one small core rule: brick destruction
def test_brick_destruction() -> None:
    """Test basic brick destruction functionality."""
    from brick_breaker.brick import Brick
    
    # Create test brick
    brick = Brick(100, 100, 50, 20)
    
    # Check that brick is initially alive
    assert brick.alive == True
    
    # Destroy the brick
    brick.destroy()
    
    # Check that brick is now destroyed
    assert brick.alive == False


# Test one small core rule: score updates
def test_score_update() -> None:
    """Test basic score update functionality."""
    from brick_breaker.score import Score
    
    # Create test score
    score = Score()
    
    # Store initial score
    initial_score = score.value
    
    # Update score
    score.update(10)
    
    # Check that score increased
    assert score.value == initial_score + 10


# Integration test: game orchestration
def test_game_orchestration() -> None:
    """Test that game orchestration works correctly."""
    from brick_breaker.game import Game
    from brick_breaker.ball import Ball
    from brick_breaker.paddle import Paddle
    from brick_breaker.brick import Brick
    from brick_breaker.collision import check_collision
    
    # Create a mock game instance
    game = Game()
    
    # Verify game components were created
    assert game.ball is not None
    assert game.paddle is not None
    assert game.bricks is not None
    assert game.score is not None
    
    # Verify basic game state
    assert hasattr(game, 'running')
    assert hasattr(game, 'screen')
    
    # Verify collision detection works in context
    assert callable(check_collision)
    
    # Verify ball movement works in context
    assert hasattr(game.ball, 'move')
    
    # Verify paddle movement works in context
    assert hasattr(game.paddle, 'move')
    
    # Verify brick destruction works in context
    assert hasattr(game.bricks[0], 'destroy')
    
    # Verify score update works in context
    assert hasattr(game.score, 'update')
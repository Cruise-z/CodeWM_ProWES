"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure logic functions for detecting collisions
between game entities and determining appropriate responses.
"""

from typing import Tuple
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, other: object) -> bool:
    """
    Check if a ball collides with another object.
    
    Args:
        ball: The ball object to check collision for
        other: The other object (Brick or Paddle) to check collision against
        
    Returns:
        True if collision occurs, False otherwise
    """
    if isinstance(other, Brick):
        return _check_brick_collision(ball, other)
    elif isinstance(other, Paddle):
        return _check_paddle_collision(ball, other)
    else:
        raise TypeError("Unsupported object type for collision check")


def _check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check collision between ball and brick.
    
    Args:
        ball: The ball object
        brick: The brick object
        
    Returns:
        True if collision occurs, False otherwise
    """
    if not brick.exists:
        return False
        
    # Get bounding boxes
    ball_left = ball.x - ball.radius
    ball_top = ball.y - ball.radius
    ball_right = ball.x + ball.radius
    ball_bottom = ball.y + ball.radius
    
    brick_left, brick_top, brick_right, brick_bottom = brick.get_bounds()
    
    # Check for collision
    return (ball_left < brick_right and
            ball_right > brick_left and
            ball_top < brick_bottom and
            ball_bottom > brick_top)


def _check_paddle_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Check collision between ball and paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
        
    Returns:
        True if collision occurs, False otherwise
    """
    # Get bounding boxes
    ball_left = ball.x - ball.radius
    ball_top = ball.y - ball.radius
    ball_right = ball.x + ball.radius
    ball_bottom = ball.y + ball.radius
    
    paddle_left, paddle_top, paddle_right, paddle_bottom = paddle.get_bounds()
    
    # Check for collision
    return (ball_left < paddle_right and
            ball_right > paddle_left and
            ball_top < paddle_bottom and
            ball_bottom > paddle_top)


def handle_collision(ball: Ball, other: object) -> None:
    """
    Handle collision response for the ball.
    
    Args:
        ball: The ball object involved in collision
        other: The other object (Brick or Paddle) that was collided with
    """
    if isinstance(other, Brick):
        _handle_brick_collision(ball, other)
    elif isinstance(other, Paddle):
        _handle_paddle_collision(ball, other)
    else:
        raise TypeError("Unsupported object type for collision handling")


def _handle_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response when ball hits a brick.
    
    Args:
        ball: The ball object
        brick: The brick object that was hit
    """
    if not brick.exists:
        return
        
    # Simple bounce logic - reverse vertical velocity
    ball.bounce('vertical')
    
    # Mark brick as destroyed
    brick.destroy()


def _handle_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response when ball hits the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object that was hit
    """
    # Bounce the ball vertically
    ball.bounce('vertical')
    
    # Optional: Add some horizontal deflection based on where ball hits paddle
    # Calculate relative hit position (0.0 = left edge, 1.0 = right edge)
    paddle_left, _, paddle_right, _ = paddle.get_bounds()
    hit_pos = (ball.x - paddle_left) / (paddle_right - paddle_left)
    
    # Adjust horizontal velocity based on hit position
    # This creates a more dynamic paddle interaction
    max_deflect = 5.0  # Maximum horizontal deflection
    deflect = (hit_pos - 0.5) * max_deflect
    ball.velocity_x += deflect
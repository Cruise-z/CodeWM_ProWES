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
        other: The other object (brick, paddle, or wall) to check against
        
    Returns:
        True if collision occurs, False otherwise
    """
    if isinstance(other, Brick):
        return _check_brick_collision(ball, other)
    elif isinstance(other, Paddle):
        return _check_paddle_collision(ball, other)
    else:
        # For wall collisions or other boundaries
        return _check_wall_collision(ball, other)


def _check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if ball collides with a brick.
    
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
    ball_right = ball.x + ball.radius
    ball_top = ball.y - ball.radius
    ball_bottom = ball.y + ball.radius
    
    brick_left, brick_top, brick_right, brick_bottom = brick.get_bounds()
    
    # Check for collision
    return (ball_left < brick_right and
            ball_right > brick_left and
            ball_top < brick_bottom and
            ball_bottom > brick_top)


def _check_paddle_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Check if ball collides with the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
        
    Returns:
        True if collision occurs, False otherwise
    """
    # Get bounding boxes
    ball_left = ball.x - ball.radius
    ball_right = ball.x + ball.radius
    ball_top = ball.y - ball.radius
    ball_bottom = ball.y + ball.radius
    
    paddle_left, paddle_top, paddle_right, paddle_bottom = paddle.get_bounds()
    
    # Check for collision
    return (ball_left < paddle_right and
            ball_right > paddle_left and
            ball_top < paddle_bottom and
            ball_bottom > paddle_top)


def _check_wall_collision(ball: Ball, wall: object) -> bool:
    """
    Check if ball collides with walls (boundaries).
    
    Args:
        ball: The ball object
        wall: The wall object (not used directly, just for interface consistency)
        
    Returns:
        True if collision with walls occurs, False otherwise
    """
    # Simple boundary checking - assuming screen boundaries
    # This would normally be passed the screen dimensions
    # For now we'll assume some reasonable bounds
    screen_width = 800.0
    screen_height = 600.0
    
    return (ball.x - ball.radius <= 0 or 
            ball.x + ball.radius >= screen_width or
            ball.y - ball.radius <= 0)
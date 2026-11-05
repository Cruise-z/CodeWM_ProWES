"""
Collision detection and response for the Brick Breaker game.

This module provides functions for detecting collisions between game entities
and handling appropriate responses such as ball bouncing.
"""

from typing import Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Check if the ball collides with the paddle.
    
    Args:
        ball: The ball object to check collision for
        paddle: The paddle object to check collision against
        
    Returns:
        True if collision occurs, False otherwise
    """
    # Get paddle bounds
    left, top, right, bottom = paddle.get_bounds()
    
    # Check if ball is within paddle bounds
    return (ball.x + ball.radius > left and 
            ball.x - ball.radius < right and 
            ball.y + ball.radius > top and 
            ball.y - ball.radius < bottom)


def check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if the ball collides with a brick.
    
    Args:
        ball: The ball object to check collision for
        brick: The brick object to check collision against
        
    Returns:
        True if collision occurs, False otherwise
    """
    # Get brick bounds
    left, top, right, bottom = brick.get_bounds()
    
    # Check if ball is within brick bounds
    return (ball.x + ball.radius > left and 
            ball.x - ball.radius < right and 
            ball.y + ball.radius > top and 
            ball.y - ball.radius < bottom)


def handle_collision(ball: Ball, collider) -> None:
    """
    Handle collision response for the ball.
    
    Args:
        ball: The ball object that collided
        collider: The object the ball collided with (paddle, brick, or wall)
    """
    # Simple bounce logic - reverse vertical direction
    ball.dy = -ball.dy
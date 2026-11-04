"""
Collision detection logic for the Brick Breaker game.

This module provides functions to detect collisions between game entities
such as the ball and paddle, or ball and bricks.
"""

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
    # Get paddle boundaries
    left, top, right, bottom = paddle.get_bounds()
    
    # Check if ball is within paddle bounds
    if (left <= ball.x <= right) and (top <= ball.y <= bottom):
        return True
    
    return False


def check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if the ball collides with a brick.
    
    Args:
        ball: The ball object to check collision for
        brick: The brick object to check collision against
        
    Returns:
        True if collision occurs, False otherwise
    """
    # Get brick boundaries
    left, top, right, bottom = brick.get_bounds()
    
    # Check if ball is within brick bounds
    if (left <= ball.x <= right) and (top <= ball.y <= bottom):
        return True
    
    return False
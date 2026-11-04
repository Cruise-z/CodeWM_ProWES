"""
Collision detection logic for the Brick Breaker game.

This module provides functions for detecting collisions between game entities
such as the ball and paddle, or the ball and bricks.
"""

from typing import Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, other: object) -> bool:
    """
    Check if the ball collides with another object.
    
    Args:
        ball: The ball object to check collision for
        other: The other object (paddle or brick) to check collision against
        
    Returns:
        True if collision occurs, False otherwise
    """
    # Get bounds of both objects
    ball_left, ball_top, ball_right, ball_bottom = _get_ball_bounds(ball)
    
    if isinstance(other, Paddle):
        paddle_left, paddle_top, paddle_right, paddle_bottom = other.get_bounds()
    elif isinstance(other, Brick):
        if not other.exists:
            return False
        paddle_left, paddle_top, paddle_right, paddle_bottom = other.get_bounds()
    else:
        raise TypeError("Other object must be either Paddle or Brick")
    
    # Check for collision using axis-aligned bounding box (AABB) method
    return (
        ball_left < paddle_right and
        ball_right > paddle_left and
        ball_top < paddle_bottom and
        ball_bottom > paddle_top
    )


def _get_ball_bounds(ball: Ball) -> Tuple[float, float, float, float]:
    """
    Get the bounding box coordinates of the ball.
    
    Args:
        ball: The ball object
        
    Returns:
        A tuple containing (left, top, right, bottom) coordinates
    """
    left = ball.x - ball.radius
    top = ball.y - ball.radius
    right = ball.x + ball.radius
    bottom = ball.y + ball.radius
    return (left, top, right, bottom)
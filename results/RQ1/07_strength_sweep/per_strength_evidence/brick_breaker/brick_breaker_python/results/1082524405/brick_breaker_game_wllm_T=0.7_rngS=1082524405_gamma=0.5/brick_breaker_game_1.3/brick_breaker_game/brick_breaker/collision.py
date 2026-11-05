"""
Collision detection and response logic for the Brick Breaker game.

This module contains pure rules for detecting collisions between game entities
and determining appropriate responses.
"""

from typing import Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, other: object) -> bool:
    """
    Check if a ball collides with another object.
    
    Args:
        ball: The ball to check collision for
        other: The other object (paddle or brick) to check collision against
        
    Returns:
        True if collision occurs, False otherwise
    """
    # Handle collision with paddle
    if isinstance(other, Paddle):
        paddle_bounds = other.get_bounds()
        ball_bounds = _get_ball_bounds(ball)
        
        return _check_rectangle_collision(ball_bounds, paddle_bounds)
    
    # Handle collision with brick
    elif isinstance(other, Brick) and other.exists:
        brick_bounds = other.get_bounds()
        ball_bounds = _get_ball_bounds(ball)
        
        return _check_rectangle_collision(ball_bounds, brick_bounds)
    
    # No collision for unsupported types
    return False


def _get_ball_bounds(ball: Ball) -> Tuple[float, float, float, float]:
    """
    Get the bounding box coordinates of the ball.
    
    Args:
        ball: The ball to get bounds for
        
    Returns:
        A tuple containing (left, top, right, bottom) coordinates
    """
    left = ball.x - ball.radius
    top = ball.y - ball.radius
    right = ball.x + ball.radius
    bottom = ball.y + ball.radius
    return (left, top, right, bottom)


def _check_rectangle_collision(bounds1: Tuple[float, float, float, float], 
                              bounds2: Tuple[float, float, float, float]) -> bool:
    """
    Check if two rectangles collide.
    
    Args:
        bounds1: Tuple of (left, top, right, bottom) coordinates for first rectangle
        bounds2: Tuple of (left, top, right, bottom) coordinates for second rectangle
        
    Returns:
        True if rectangles overlap, False otherwise
    """
    left1, top1, right1, bottom1 = bounds1
    left2, top2, right2, bottom2 = bounds2
    
    # Check if rectangles don't overlap
    if (right1 <= left2 or 
        left1 >= right2 or 
        bottom1 <= top2 or 
        top1 >= bottom2):
        return False
    
    # Rectangles overlap
    return True
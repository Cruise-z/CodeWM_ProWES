"""
Collision detection and response for the brick breaker game.

This module provides pure collision rules used by the game engine
to determine when objects intersect and how to respond to those collisions.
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
        bool: True if collision occurs, False otherwise
    """
    # Get bounds of both objects
    ball_bounds = _get_ball_bounds(ball)
    other_bounds = _get_object_bounds(other)
    
    # Check if rectangles overlap
    return _rectangles_overlap(ball_bounds, other_bounds)


def _get_ball_bounds(ball: Ball) -> Tuple[float, float, float, float]:
    """
    Get the bounding box coordinates of the ball.
    
    Args:
        ball: The ball object
        
    Returns:
        Tuple of (x_min, y_min, x_max, y_max) representing the ball's bounds
    """
    x_min = ball.x - ball.radius
    y_min = ball.y - ball.radius
    x_max = ball.x + ball.radius
    y_max = ball.y + ball.radius
    
    return (x_min, y_min, x_max, y_max)


def _get_object_bounds(obj: object) -> Tuple[float, float, float, float]:
    """
    Get the bounding box coordinates of an object.
    
    Args:
        obj: The object (Brick or Paddle) to get bounds for
        
    Returns:
        Tuple of (x_min, y_min, x_max, y_max) representing the object's bounds
    """
    if isinstance(obj, Brick):
        return obj.get_bounds()
    elif isinstance(obj, Paddle):
        return obj.get_bounds()
    else:
        raise TypeError("Object must be either Brick or Paddle")


def _rectangles_overlap(rect1: Tuple[float, float, float, float], 
                       rect2: Tuple[float, float, float, float]) -> bool:
    """
    Check if two rectangles overlap.
    
    Args:
        rect1: First rectangle as (x_min, y_min, x_max, y_max)
        rect2: Second rectangle as (x_min, y_min, x_max, y_max)
        
    Returns:
        bool: True if rectangles overlap, False otherwise
    """
    x_min1, y_min1, x_max1, y_max1 = rect1
    x_min2, y_min2, x_max2, y_max2 = rect2
    
    # Check if rectangles don't overlap
    if (x_min1 >= x_max2 or x_min2 >= x_max1 or 
        y_min1 >= y_max2 or y_min2 >= y_max1):
        return False
    
    return True
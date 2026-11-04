"""
Collision detection implementation for the Brick Breaker game.

This module provides functions for detecting collisions between game objects
such as the ball and bricks, or the ball and paddle.
"""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(obj1: Union[Ball, Brick, Paddle], obj2: Union[Ball, Brick, Paddle]) -> bool:
    """
    Check if two objects collide using axis-aligned bounding box (AABB) collision detection.

    Args:
        obj1: First object (Ball, Brick, or Paddle)
        obj2: Second object (Ball, Brick, or Paddle)

    Returns:
        True if the objects collide, False otherwise
    """
    # Get bounding boxes for both objects
    bounds1 = _get_bounds(obj1)
    bounds2 = _get_bounds(obj2)
    
    # Check if the rectangles overlap
    left1, top1, right1, bottom1 = bounds1
    left2, top2, right2, bottom2 = bounds2
    
    # If one rectangle is to the left of the other, no collision
    if right1 <= left2 or right2 <= left1:
        return False
    
    # If one rectangle is above the other, no collision
    if bottom1 <= top2 or bottom2 <= top1:
        return False
    
    # If we reach here, the rectangles overlap
    return True


def _get_bounds(obj: Union[Ball, Brick, Paddle]) -> tuple:
    """
    Get the bounding box coordinates of an object.

    Args:
        obj: Object to get bounds for (Ball, Brick, or Paddle)

    Returns:
        A tuple containing (left, top, right, bottom) coordinates
    """
    if isinstance(obj, Ball):
        # For a ball, we approximate with a circle's bounding box
        left = obj.x - obj.radius
        top = obj.y - obj.radius
        right = obj.x + obj.radius
        bottom = obj.y + obj.radius
        return (left, top, right, bottom)
    else:
        # For bricks and paddles, get their actual bounds
        return obj.get_bounds()
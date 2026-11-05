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
    
    # Check for collision using AABB algorithm
    left1, top1, right1, bottom1 = bounds1
    left2, top2, right2, bottom2 = bounds2
    
    # If any of the sides of one rectangle are outside the other, there's no collision
    if (right1 <= left2 or  # obj1 is to the left of obj2
        right2 <= left1 or  # obj2 is to the left of obj1
        bottom1 <= top2 or  # obj1 is above obj2
        bottom2 <= top1):   # obj2 is above obj1
        return False
    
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
        # For a ball, we approximate with a rectangle centered at the ball
        # with width and height equal to twice the radius
        left = obj.x - obj.radius
        top = obj.y - obj.radius
        right = obj.x + obj.radius
        bottom = obj.y + obj.radius
        return (left, top, right, bottom)
    else:
        # For bricks and paddles, they already have get_bounds method
        return obj.get_bounds()
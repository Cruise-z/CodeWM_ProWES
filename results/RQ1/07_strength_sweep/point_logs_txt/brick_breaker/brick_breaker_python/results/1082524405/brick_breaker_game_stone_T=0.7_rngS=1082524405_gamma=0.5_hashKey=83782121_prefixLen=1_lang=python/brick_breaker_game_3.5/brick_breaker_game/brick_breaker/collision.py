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
    Check if two game objects are colliding.

    This function implements axis-aligned bounding box (AABB) collision detection
    for rectangular objects. For the ball, it uses the ball's radius to determine
    if it's close enough to the other object to be considered colliding.

    Args:
        obj1: First game object (Ball, Brick, or Paddle)
        obj2: Second game object (Ball, Brick, or Paddle)

    Returns:
        True if the objects are colliding, False otherwise
    """
    # Get bounding boxes for both objects
    if isinstance(obj1, Ball):
        # For ball, create a bounding box using its center and radius
        obj1_left = obj1.x - obj1.radius
        obj1_top = obj1.y - obj1.radius
        obj1_right = obj1.x + obj1.radius
        obj1_bottom = obj1.y + obj1.radius
    else:
        # For bricks and paddles, get their actual bounding boxes
        obj1_left, obj1_top, obj1_right, obj1_bottom = obj1.get_bounds()

    if isinstance(obj2, Ball):
        # For ball, create a bounding box using its center and radius
        obj2_left = obj2.x - obj2.radius
        obj2_top = obj2.y - obj2.radius
        obj2_right = obj2.x + obj2.radius
        obj2_bottom = obj2.y + obj2.radius
    else:
        # For bricks and paddles, get their actual bounding boxes
        obj2_left, obj2_top, obj2_right, obj2_bottom = obj2.get_bounds()

    # Check if the rectangles overlap
    return (
        obj1_left < obj2_right and
        obj1_right > obj2_left and
        obj1_top < obj2_bottom and
        obj1_bottom > obj2_top
    )
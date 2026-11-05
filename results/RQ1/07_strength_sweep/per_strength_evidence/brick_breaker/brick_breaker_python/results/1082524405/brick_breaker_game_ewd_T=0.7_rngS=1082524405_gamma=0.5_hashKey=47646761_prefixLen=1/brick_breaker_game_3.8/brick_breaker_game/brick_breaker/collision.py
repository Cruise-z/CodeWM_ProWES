"""
Collision detection module for the Brick Breaker game.

This module provides functions to detect collisions between game objects
such as the ball and bricks, or the ball and paddle.
"""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def detect_collision(obj1: Union[Ball, Brick, Paddle], obj2: Union[Ball, Brick, Paddle]) -> bool:
    """
    Detect if two game objects are colliding.
    
    This function uses axis-aligned bounding box (AABB) collision detection
    to determine if two rectangular objects overlap.
    
    Args:
        obj1: First game object (Ball, Brick, or Paddle)
        obj2: Second game object (Ball, Brick, or Paddle)
        
    Returns:
        True if the objects are colliding, False otherwise
    """
    # Calculate the boundaries of the first object
    obj1_left = obj1.x
    obj1_right = obj1.x + getattr(obj1, 'width', 0) if hasattr(obj1, 'width') else getattr(obj1, 'radius', 0) * 2
    obj1_top = obj1.y
    obj1_bottom = obj1.y + getattr(obj1, 'height', 0) if hasattr(obj1, 'height') else getattr(obj1, 'radius', 0) * 2
    
    # Calculate the boundaries of the second object
    obj2_left = obj2.x
    obj2_right = obj2.x + getattr(obj2, 'width', 0) if hasattr(obj2, 'width') else getattr(obj2, 'radius', 0) * 2
    obj2_top = obj2.y
    obj2_bottom = obj2.y + getattr(obj2, 'height', 0) if hasattr(obj2, 'height') else getattr(obj2, 'radius', 0) * 2
    
    # Check for collision using AABB method
    return (obj1_left < obj2_right and
            obj1_right > obj2_left and
            obj1_top < obj2_bottom and
            obj1_bottom > obj2_top)
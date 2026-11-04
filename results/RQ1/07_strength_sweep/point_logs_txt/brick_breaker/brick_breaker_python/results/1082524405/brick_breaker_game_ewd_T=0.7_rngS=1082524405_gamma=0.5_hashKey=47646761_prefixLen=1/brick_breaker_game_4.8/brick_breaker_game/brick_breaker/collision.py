"""
Collision detection logic for the Brick Breaker game.

This module provides functions to detect collisions between game entities
such as the ball and paddle, ball and bricks, etc.
"""

from typing import Tuple, Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def detect_collision(obj1: Union[Ball, Paddle, Brick], obj2: Union[Ball, Paddle, Brick]) -> bool:
    """
    Detect if two game objects collide.
    
    This function checks if two objects (ball, paddle, or brick) are colliding
    by comparing their bounding boxes.
    
    Args:
        obj1: First game object (Ball, Paddle, or Brick)
        obj2: Second game object (Ball, Paddle, or Brick)
        
    Returns:
        True if the objects are colliding, False otherwise
    """
    # Get bounding boxes for both objects
    bounds1 = _get_bounds(obj1)
    bounds2 = _get_bounds(obj2)
    
    # Extract coordinates
    left1, right1, top1, bottom1 = bounds1
    left2, right2, top2, bottom2 = bounds2
    
    # Check for collision using axis-aligned bounding box (AABB) method
    return (left1 < right2 and
            right1 > left2 and
            top1 < bottom2 and
            bottom1 > top2)


def _get_bounds(obj: Union[Ball, Paddle, Brick]) -> Tuple[float, float, float, float]:
    """
    Get the bounding box coordinates for a game object.
    
    Args:
        obj: Game object (Ball, Paddle, or Brick)
        
    Returns:
        A tuple containing (left, right, top, bottom) coordinates
    """
    if isinstance(obj, Ball):
        # For ball, use circle bounds (approximated as square)
        return (obj.x - obj.radius, obj.x + obj.radius,
                obj.y - obj.radius, obj.y + obj.radius)
    elif isinstance(obj, Paddle):
        # For paddle, use rectangle bounds
        return obj.get_bounds()
    elif isinstance(obj, Brick):
        # For brick, use rectangle bounds
        return obj.get_bounds()
    else:
        # Fallback for unknown object types
        raise TypeError(f"Unsupported object type for collision detection: {type(obj)}")
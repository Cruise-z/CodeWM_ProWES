"""
Collision detection logic for the brick breaker game.

This module provides functions to detect collisions between game entities
and handle appropriate responses.
"""

from typing import Tuple


def check_collision(obj1: object, obj2: object) -> bool:
    """
    Check if two game objects collide based on their bounding boxes.
    
    Args:
        obj1: First game object with 'x', 'y', 'width', and 'height' attributes
        obj2: Second game object with 'x', 'y', 'width', and 'height' attributes
    
    Returns:
        True if the objects collide, False otherwise
        
    Raises:
        AttributeError: If either object lacks required attributes
    """
    # Extract bounding box coordinates for both objects
    left1, top1, right1, bottom1 = _get_bounds(obj1)
    left2, top2, right2, bottom2 = _get_bounds(obj2)
    
    # Check if the rectangles overlap
    return not (right1 <= left2 or right2 <= left1 or bottom1 <= top2 or bottom2 <= top1)


def _get_bounds(obj: object) -> Tuple[float, float, float, float]:
    """
    Helper function to get bounding box coordinates from an object.
    
    Args:
        obj: Object with 'x', 'y', 'width', and 'height' attributes
        
    Returns:
        Tuple of (left, top, right, bottom) coordinates
        
    Raises:
        AttributeError: If object lacks required attributes
    """
    left = obj.x
    top = obj.y
    right = obj.x + obj.width
    bottom = obj.y + obj.height
    return (left, top, right, bottom)
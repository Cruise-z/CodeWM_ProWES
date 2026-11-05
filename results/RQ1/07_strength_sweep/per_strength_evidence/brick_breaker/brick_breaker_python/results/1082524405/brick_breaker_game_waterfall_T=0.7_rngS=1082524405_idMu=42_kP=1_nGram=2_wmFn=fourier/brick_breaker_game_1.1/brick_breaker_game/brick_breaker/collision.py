"""
Collision detection rules for the Brick Breaker game.

This module provides pure collision detection functions used by the game logic.
"""

from typing import Dict, Any


def check_collision(obj1: Dict[str, Any], obj2: Dict[str, Any]) -> bool:
    """
    Check if two rectangular objects collide with each other.
    
    Args:
        obj1 (Dict[str, Any]): First object with 'x', 'y', 'width', and 'height' keys.
        obj2 (Dict[str, Any]): Second object with 'x', 'y', 'width', and 'height' keys.
        
    Returns:
        bool: True if the objects collide, False otherwise.
    """
    # Calculate the boundaries of each object
    left1 = obj1['x']
    right1 = obj1['x'] + obj1['width']
    top1 = obj1['y']
    bottom1 = obj1['y'] + obj1['height']
    
    left2 = obj2['x']
    right2 = obj2['x'] + obj2['width']
    top2 = obj2['y']
    bottom2 = obj2['y'] + obj2['height']
    
    # Check if the rectangles overlap
    return not (right1 <= left2 or  # obj1 is to the left of obj2
                left1 >= right2 or   # obj1 is to the right of obj2
                bottom1 <= top2 or   # obj1 is above obj2
                top1 >= bottom2)     # obj1 is below obj2
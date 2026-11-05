"""
Collision detection rules for the brick breaker game.

This module provides pure collision detection functions used by the game
to determine when objects intersect or collide.
"""

from typing import Tuple


def check_collision(obj1: object, obj2: object) -> bool:
    """
    Check if two objects collide based on their bounding boxes.
    
    Args:
        obj1: First object with 'get_bounding_box()' method
        obj2: Second object with 'get_bounding_box()' method
        
    Returns:
        True if the objects collide, False otherwise
        
    Raises:
        AttributeError: If either object doesn't have a 'get_bounding_box' method
    """
    # Get bounding boxes for both objects
    box1 = obj1.get_bounding_box()
    box2 = obj2.get_bounding_box()
    
    # Extract coordinates from bounding boxes
    # Format: (left, top, right, bottom)
    left1, top1, right1, bottom1 = box1
    left2, top2, right2, bottom2 = box2
    
    # Check if the boxes overlap
    # Two boxes overlap if:
    # - The left edge of box1 is less than the right edge of box2
    # - The right edge of box1 is greater than the left edge of box2
    # - The top edge of box1 is less than the bottom edge of box2
    # - The bottom edge of box1 is greater than the top edge of box2
    return (left1 < right2 and 
            right1 > left2 and 
            top1 < bottom2 and 
            bottom1 > top2)
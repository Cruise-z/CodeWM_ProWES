"""
Collision detection rules for the brick breaker game.

This module provides pure collision detection functions used by the game
to determine when objects intersect or collide.
"""

from typing import Any


def check_collision(obj1: Any, obj2: Any) -> bool:
    """
    Check if two objects collide based on their rectangle representations.
    
    This function performs axis-aligned bounding box (AABB) collision detection
    between two objects that have a 'rect' attribute with 'left', 'right', 
    'top', and 'bottom' properties.
    
    Args:
        obj1: First object with a rect attribute
        obj2: Second object with a rect attribute
        
    Returns:
        True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)
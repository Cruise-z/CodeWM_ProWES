"""
Collision detection rules for the Brick Breaker game.

This module provides pure collision detection functions used by the game logic
to determine when objects intersect or collide with each other.
"""

from typing import Tuple


def check_collision(rect1: Tuple[float, float, float, float], 
                   rect2: Tuple[float, float, float, float]) -> bool:
    """
    Check if two rectangles collide with each other.
    
    Rectangles are represented as tuples of (left, top, width, height).
    This implementation uses the Separating Axis Theorem (SAT) for axis-aligned
    bounding boxes (AABB), which is efficient and commonly used in games.
    
    Args:
        rect1 (Tuple[float, float, float, float]): First rectangle as (left, top, width, height).
        rect2 (Tuple[float, float, float, float]): Second rectangle as (left, top, width, height).
        
    Returns:
        bool: True if the rectangles overlap, False otherwise.
    """
    # Unpack rectangle coordinates
    left1, top1, width1, height1 = rect1
    left2, top2, width2, height2 = rect2
    
    # Calculate right and bottom coordinates for easier comparison
    right1 = left1 + width1
    bottom1 = top1 + height1
    right2 = left2 + width2
    bottom2 = top2 + height2
    
    # Check if rectangles do NOT overlap
    # If any of these conditions is true, they don't collide
    if (left1 >= right2 or  # rect1 is completely to the right of rect2
        left2 >= right1 or  # rect2 is completely to the right of rect1
        top1 >= bottom2 or  # rect1 is completely below rect2
        top2 >= bottom1):   # rect2 is completely below rect1
        return False
    
    # If none of the non-collision conditions are met, they must collide
    return True
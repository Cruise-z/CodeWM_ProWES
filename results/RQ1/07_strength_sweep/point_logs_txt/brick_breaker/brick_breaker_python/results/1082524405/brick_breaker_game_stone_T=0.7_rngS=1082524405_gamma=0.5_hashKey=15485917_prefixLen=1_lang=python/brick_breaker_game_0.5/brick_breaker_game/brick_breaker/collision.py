"""
Collision detection rules for the Brick Breaker game.

This module provides pure collision detection functions used throughout
the game to determine when objects intersect or collide.
"""

from typing import Tuple


def check_collision(rect1: Tuple[float, float, float, float], 
                   rect2: Tuple[float, float, float, float]) -> bool:
    """
    Check if two rectangles overlap (collide).
    
    Args:
        rect1 (Tuple[float, float, float, float]): First rectangle as (x, y, width, height)
        rect2 (Tuple[float, float, float, float]): Second rectangle as (x, y, width, height)
        
    Returns:
        bool: True if the rectangles overlap, False otherwise
    """
    x1, y1, w1, h1 = rect1
    x2, y2, w2, h2 = rect2
    
    # Calculate the edges of each rectangle
    left1, right1 = x1, x1 + w1
    top1, bottom1 = y1, y1 + h1
    
    left2, right2 = x2, x2 + w2
    top2, bottom2 = y2, y2 + h2
    
    # Check if rectangles don't overlap
    if (right1 <= left2 or  # rect1 is to the left of rect2
        right2 <= left1 or  # rect2 is to the left of rect1
        bottom1 <= top2 or  # rect1 is above rect2
        bottom2 <= top1):   # rect2 is above rect1
        return False
        
    return True
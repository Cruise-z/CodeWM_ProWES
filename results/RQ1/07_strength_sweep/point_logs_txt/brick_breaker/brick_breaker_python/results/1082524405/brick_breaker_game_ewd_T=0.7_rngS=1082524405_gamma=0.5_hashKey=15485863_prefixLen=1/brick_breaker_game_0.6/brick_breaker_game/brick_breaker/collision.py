"""
Collision detection rules for the Brick Breaker game.

This module provides pure collision detection functions used by the game logic
to determine when objects intersect or collide with each other.
"""

from typing import Tuple


def check_collision(rect1: Tuple[float, float, float, float], 
                   rect2: Tuple[float, float, float, float]) -> bool:
    """
    Check if two rectangles intersect.
    
    Args:
        rect1 (Tuple[float, float, float, float]): First rectangle as (x, y, width, height)
        rect2 (Tuple[float, float, float, float]): Second rectangle as (x, y, width, height)
        
    Returns:
        bool: True if the rectangles intersect, False otherwise
    """
    x1, y1, w1, h1 = rect1
    x2, y2, w2, h2 = rect2
    
    # Calculate the edges of the rectangles
    left1, right1 = x1, x1 + w1
    top1, bottom1 = y1, y1 + h1
    
    left2, right2 = x2, x2 + w2
    top2, bottom2 = y2, y2 + h2
    
    # Check if rectangles don't overlap
    if right1 <= left2 or right2 <= left1 or bottom1 <= top2 or bottom2 <= top1:
        return False
    
    # If we reach here, the rectangles overlap
    return True
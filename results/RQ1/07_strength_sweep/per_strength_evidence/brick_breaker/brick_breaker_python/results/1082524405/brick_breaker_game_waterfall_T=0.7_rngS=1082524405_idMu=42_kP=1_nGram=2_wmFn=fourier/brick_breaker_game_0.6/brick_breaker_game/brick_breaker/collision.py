"""
Collision detection rules for the Brick Breaker game.

This module provides pure collision detection functions used by the game logic.
"""

from typing import Tuple


def check_collision(rect1: Tuple[float, float, float, float], 
                   rect2: Tuple[float, float, float, float]) -> bool:
    """
    Check if two rectangles intersect.
    
    Args:
        rect1: Tuple representing (x, y, width, height) of the first rectangle
        rect2: Tuple representing (x, y, width, height) of the second rectangle
        
    Returns:
        bool: True if the rectangles intersect, False otherwise
    """
    x1, y1, w1, h1 = rect1
    x2, y2, w2, h2 = rect2
    
    # Check if rectangles don't overlap
    if (x1 + w1 <= x2 or  # rect1 is to the left of rect2
        x2 + w2 <= x1 or  # rect2 is to the left of rect1
        y1 + h1 <= y2 or  # rect1 is above rect2
        y2 + h2 <= y1):   # rect2 is above rect1
        return False
        
    return True
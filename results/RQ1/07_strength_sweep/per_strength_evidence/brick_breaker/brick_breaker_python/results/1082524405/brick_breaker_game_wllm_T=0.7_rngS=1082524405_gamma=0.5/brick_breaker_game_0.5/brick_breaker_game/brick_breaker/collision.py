"""
Collision detection rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between
game entities, following the domain rules without side effects.
"""

from typing import Tuple


def check_collision(rect1: Tuple[float, float, float, float], 
                   rect2: Tuple[float, float, float, float]) -> bool:
    """
    Check if two rectangles collide.
    
    Args:
        rect1: A tuple representing the first rectangle as (x, y, width, height)
        rect2: A tuple representing the second rectangle as (x, y, width, height)
        
    Returns:
        bool: True if the rectangles collide, False otherwise
    """
    x1, y1, w1, h1 = rect1
    x2, y2, w2, h2 = rect2
    
    # Check if rectangles overlap
    return (x1 < x2 + w2 and
            x1 + w1 > x2 and
            y1 < y2 + h2 and
            y1 + h1 > y2)
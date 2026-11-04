"""Collision detection utilities for the Brick Breaker game."""

from typing import Tuple


def check_collision(rect1: Tuple[int, int, int, int], 
                   rect2: Tuple[int, int, int, int]) -> bool:
    """Check if two rectangles collide.

    Args:
        rect1: First rectangle as (x, y, width, height).
        rect2: Second rectangle as (x, y, width, height).

    Returns:
        True if the rectangles overlap, False otherwise.
    """
    x1, y1, w1, h1 = rect1
    x2, y2, w2, h2 = rect2
    
    # Check if rectangles overlap
    return (x1 < x2 + w2 and 
            x1 + w1 > x2 and 
            y1 < y2 + h2 and 
            y1 + h1 > y2)
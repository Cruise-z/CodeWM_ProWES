"""
Collision detection rules for the Brick Breaker game.

This module provides pure functions for detecting collisions between
game objects, used by the game logic and tests.
"""

from typing import Tuple


def check_collision(rect1: Tuple[float, float, float, float], 
                   rect2: Tuple[float, float, float, float]) -> bool:
    """
    Check if two rectangles collide.
    
    Args:
        rect1 (Tuple[float, float, float, float]): First rectangle as (left, top, width, height).
        rect2 (Tuple[float, float, float, float]): Second rectangle as (left, top, width, height).
        
    Returns:
        bool: True if the rectangles collide, False otherwise.
    """
    left1, top1, width1, height1 = rect1
    left2, top2, width2, height2 = rect2
    
    # Calculate the right and bottom edges of each rectangle
    right1 = left1 + width1
    bottom1 = top1 + height1
    right2 = left2 + width2
    bottom2 = top2 + height2
    
    # Check if rectangles overlap
    return (left1 < right2 and 
            right1 > left2 and 
            top1 < bottom2 and 
            bottom1 > top2)
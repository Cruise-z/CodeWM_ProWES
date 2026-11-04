"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between
game objects and determining appropriate responses.
"""

from typing import Tuple


def check_collision(rect1: Tuple[int, int, int, int], rect2: Tuple[int, int, int, int]) -> bool:
    """
    Check if two rectangles collide with each other.
    
    Args:
        rect1 (Tuple[int, int, int, int]): First rectangle as (x, y, width, height).
        rect2 (Tuple[int, int, int, int]): Second rectangle as (x, y, width, height).
        
    Returns:
        bool: True if the rectangles overlap, False otherwise.
    """
    x1, y1, w1, h1 = rect1
    x2, y2, w2, h2 = rect2
    
    # Calculate the edges of each rectangle
    left1, right1 = x1, x1 + w1
    top1, bottom1 = y1, y1 + h1
    left2, right2 = x2, x2 + w2
    top2, bottom2 = y2, y2 + h2
    
    # Check if rectangles don't overlap
    if right1 <= left2 or right2 <= left1 or bottom1 <= top2 or bottom2 <= top1:
        return False
    
    return True


def get_collision_direction(rect1: Tuple[int, int, int, int], rect2: Tuple[int, int, int, int]) -> str:
    """
    Determine the primary direction of collision between two rectangles.
    
    Args:
        rect1 (Tuple[int, int, int, int]): First rectangle as (x, y, width, height).
        rect2 (Tuple[int, int, int, int]): Second rectangle as (x, y, width, height).
        
    Returns:
        str: The primary direction of collision - 'horizontal', 'vertical', or 'none'.
    """
    x1, y1, w1, h1 = rect1
    x2, y2, w2, h2 = rect2
    
    # Calculate centers
    center1_x = x1 + w1 / 2
    center2_x = x2 + w2 / 2
    center1_y = y1 + h1 / 2
    center2_y = y2 + h2 / 2
    
    # Calculate overlap distances
    overlap_x = min(x1 + w1 - x2, x2 + w2 - x1)
    overlap_y = min(y1 + h1 - y2, y2 + h2 - y1)
    
    # Determine primary direction based on smallest overlap
    if overlap_x < overlap_y:
        # Horizontal collision
        return 'horizontal'
    elif overlap_y < overlap_x:
        # Vertical collision
        return 'vertical'
    else:
        # Equal overlap - could be corner collision, default to horizontal
        return 'horizontal'
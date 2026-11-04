"""
Collision detection rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between
game entities and determining appropriate responses.
"""

from typing import Tuple


def check_collision(rect1: Tuple[float, float, float, float], 
                   rect2: Tuple[float, float, float, float]) -> bool:
    """
    Check if two rectangles collide with each other.
    
    Args:
        rect1 (Tuple[float, float, float, float]): First rectangle as (x, y, width, height)
        rect2 (Tuple[float, float, float, float]): Second rectangle as (x, y, width, height)
        
    Returns:
        bool: True if the rectangles overlap, False otherwise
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


def get_collision_direction(ball_rect: Tuple[float, float, float, float],
                          other_rect: Tuple[float, float, float, float]) -> str:
    """
    Determine the direction of collision between ball and another object.
    
    Args:
        ball_rect (Tuple[float, float, float, float]): Ball's bounding rectangle
        other_rect (Tuple[float, float, float, float]): Other object's bounding rectangle
        
    Returns:
        str: The direction of collision ('horizontal', 'vertical', or 'none')
    """
    ball_x, ball_y, ball_w, ball_h = ball_rect
    other_x, other_y, other_w, other_h = other_rect
    
    # Calculate centers
    ball_center_x = ball_x + ball_w / 2
    ball_center_y = ball_y + ball_h / 2
    other_center_x = other_x + other_w / 2
    other_center_y = other_y + other_h / 2
    
    # Calculate overlaps
    horizontal_overlap = min(ball_x + ball_w, other_x + other_w) - max(ball_x, other_x)
    vertical_overlap = min(ball_y + ball_h, other_y + other_h) - max(ball_y, other_y)
    
    # Determine collision direction based on smallest overlap
    if horizontal_overlap > vertical_overlap:
        # Collision is more horizontal
        if ball_center_x < other_center_x:
            return 'horizontal'
        else:
            return 'horizontal'
    else:
        # Collision is more vertical
        if ball_center_y < other_center_y:
            return 'vertical'
        else:
            return 'vertical'
"""
Collision detection rules for the Brick Breaker game.

This module provides pure functions for detecting collisions between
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
                          object_rect: Tuple[float, float, float, float]) -> str:
    """
    Determine the direction of collision between ball and another object.
    
    Args:
        ball_rect (Tuple[float, float, float, float]): Ball's bounding rectangle
        object_rect (Tuple[float, float, float, float]): Object's bounding rectangle
        
    Returns:
        str: The direction of collision ('horizontal', 'vertical', or 'none')
    """
    ball_x, ball_y, ball_w, ball_h = ball_rect
    obj_x, obj_y, obj_w, obj_h = object_rect
    
    # Calculate centers
    ball_center_x = ball_x + ball_w / 2
    ball_center_y = ball_y + ball_h / 2
    obj_center_x = obj_x + obj_w / 2
    obj_center_y = obj_y + obj_h / 2
    
    # Calculate half sizes
    ball_half_width = ball_w / 2
    ball_half_height = ball_h / 2
    obj_half_width = obj_w / 2
    obj_half_height = obj_h / 2
    
    # Calculate overlap distances
    dx = abs(ball_center_x - obj_center_x)
    dy = abs(ball_center_y - obj_center_y)
    
    # Calculate collision depths
    overlap_x = ball_half_width + obj_half_width - dx
    overlap_y = ball_half_height + obj_half_height - dy
    
    # Determine collision direction based on smallest overlap
    if overlap_x >= overlap_y:
        # Collision from top or bottom
        if ball_center_y < obj_center_y:
            return 'vertical'  # Ball hit top of object
        else:
            return 'vertical'  # Ball hit bottom of object
    else:
        # Collision from left or right
        if ball_center_x < obj_center_x:
            return 'horizontal'  # Ball hit left side of object
        else:
            return 'horizontal'  # Ball hit right side of object
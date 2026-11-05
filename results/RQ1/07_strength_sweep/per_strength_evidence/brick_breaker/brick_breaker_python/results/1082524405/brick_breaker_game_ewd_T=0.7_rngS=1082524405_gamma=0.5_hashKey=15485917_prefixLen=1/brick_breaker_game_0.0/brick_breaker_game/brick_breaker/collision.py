"""
Collision detection rules for the Brick Breaker game.

This module provides pure functions for detecting collisions between
game entities and handling collision responses.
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
        bool: True if the rectangles collide, False otherwise
    """
    x1, y1, w1, h1 = rect1
    x2, y2, w2, h2 = rect2
    
    # Check if rectangles overlap
    return (x1 < x2 + w2 and 
            x1 + w1 > x2 and 
            y1 < y2 + h2 and 
            y1 + h1 > y2)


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
    
    # Calculate overlaps
    overlap_x = (ball_w + obj_w) / 2 - abs(ball_center_x - obj_center_x)
    overlap_y = (ball_h + obj_h) / 2 - abs(ball_center_y - obj_center_y)
    
    # Determine collision direction based on smaller overlap
    if overlap_x >= overlap_y:
        # Collision on horizontal axis
        return 'horizontal'
    else:
        # Collision on vertical axis
        return 'vertical'
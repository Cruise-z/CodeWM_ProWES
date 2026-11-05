"""
Collision detection rules for the Brick Breaker game.

This module provides pure collision detection functions used throughout the game.
"""

from typing import Dict, Tuple


def check_collision(rect1: Tuple[float, float, float, float], 
                   rect2: Tuple[float, float, float, float]) -> bool:
    """
    Check if two rectangles overlap (collide).
    
    Args:
        rect1: A tuple representing (x, y, width, height) of the first rectangle
        rect2: A tuple representing (x, y, width, height) of the second rectangle
        
    Returns:
        True if the rectangles overlap, False otherwise
    """
    x1, y1, w1, h1 = rect1
    x2, y2, w2, h2 = rect2
    
    # Check if rectangles don't overlap
    if (x1 + w1 <= x2 or  # rect1 is left of rect2
        x2 + w2 <= x1 or  # rect2 is left of rect1
        y1 + h1 <= y2 or  # rect1 is above rect2
        y2 + h2 <= y1):   # rect2 is above rect1
        return False
        
    return True


def get_collision_direction(ball_rect: Tuple[float, float, float, float],
                          other_rect: Tuple[float, float, float, float]) -> str:
    """
    Determine the direction of collision between a ball and another object.
    
    Args:
        ball_rect: A tuple representing (x, y, width, height) of the ball
        other_rect: A tuple representing (x, y, width, height) of the other object
        
    Returns:
        String indicating the collision direction ('horizontal', 'vertical', or 'none')
    """
    ball_x, ball_y, ball_w, ball_h = ball_rect
    other_x, other_y, other_w, other_h = other_rect
    
    # Calculate centers
    ball_center_x = ball_x + ball_w / 2
    ball_center_y = ball_y + ball_h / 2
    other_center_x = other_x + other_w / 2
    other_center_y = other_y + other_h / 2
    
    # Calculate overlaps
    overlap_x = (ball_w + other_w) / 2 - abs(ball_center_x - other_center_x)
    overlap_y = (ball_h + other_h) / 2 - abs(ball_center_y - other_center_y)
    
    # Determine collision direction based on smallest overlap
    if overlap_x >= overlap_y:
        # Vertical collision (top or bottom)
        if ball_center_y < other_center_y:
            return 'vertical'  # Ball hit from top
        else:
            return 'vertical'  # Ball hit from bottom
    else:
        # Horizontal collision (left or right)
        if ball_center_x < other_center_x:
            return 'horizontal'  # Ball hit from left
        else:
            return 'horizontal'  # Ball hit from right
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
        rect1: Tuple representing (x, y, width, height) of the first rectangle
        rect2: Tuple representing (x, y, width, height) of the second rectangle
        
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
                          other_rect: Tuple[float, float, float, float]) -> str:
    """
    Determine the direction of collision between the ball and another object.
    
    Args:
        ball_rect: Tuple representing (x, y, width, height) of the ball
        other_rect: Tuple representing (x, y, width, height) of the other object
        
    Returns:
        str: Direction of collision ('horizontal', 'vertical', or 'none')
    """
    ball_x, ball_y, ball_w, ball_h = ball_rect
    other_x, other_y, other_w, other_h = other_rect
    
    # Calculate centers
    ball_center_x = ball_x + ball_w / 2
    ball_center_y = ball_y + ball_h / 2
    other_center_x = other_x + other_w / 2
    other_center_y = other_y + other_h / 2
    
    # Calculate half sizes
    ball_half_w = ball_w / 2
    ball_half_h = ball_h / 2
    other_half_w = other_w / 2
    other_half_h = other_h / 2
    
    # Calculate overlap distances
    overlap_x = ball_half_w + other_half_w - abs(ball_center_x - other_center_x)
    overlap_y = ball_half_h + other_half_h - abs(ball_center_y - other_center_y)
    
    # Determine collision direction based on smallest overlap
    if overlap_x >= overlap_y:
        # Collision from left or right
        if ball_center_x < other_center_x:
            return 'horizontal'
        else:
            return 'horizontal'
    else:
        # Collision from top or bottom
        if ball_center_y < other_center_y:
            return 'vertical'
        else:
            return 'vertical'
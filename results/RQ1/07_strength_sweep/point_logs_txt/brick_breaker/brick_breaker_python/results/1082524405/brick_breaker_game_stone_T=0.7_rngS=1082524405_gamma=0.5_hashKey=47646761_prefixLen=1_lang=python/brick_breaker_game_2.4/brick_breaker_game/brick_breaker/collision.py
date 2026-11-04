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
    
    # Calculate the edges of the rectangles
    left1, right1 = x1, x1 + w1
    top1, bottom1 = y1, y1 + h1
    
    left2, right2 = x2, x2 + w2
    top2, bottom2 = y2, y2 + h2
    
    # Check if rectangles overlap
    return not (right1 <= left2 or 
                left1 >= right2 or 
                bottom1 <= top2 or 
                top1 >= bottom2)


def get_collision_direction(ball_rect: Tuple[int, int, int, int], 
                          other_rect: Tuple[int, int, int, int]) -> str:
    """
    Determine the direction of collision between a ball and another object.
    
    Args:
        ball_rect (Tuple[int, int, int, int]): Rectangle of the ball.
        other_rect (Tuple[int, int, int, int]): Rectangle of the other object.
        
    Returns:
        str: The direction of collision - 'horizontal', 'vertical', or 'unknown'.
    """
    ball_left, ball_top, ball_w, ball_h = ball_rect
    ball_right = ball_left + ball_w
    ball_bottom = ball_top + ball_h
    
    other_left, other_top, other_w, other_h = other_rect
    other_right = other_left + other_w
    other_bottom = other_top + other_h
    
    # Calculate overlap amounts
    overlap_left = ball_right - other_left
    overlap_right = other_right - ball_left
    overlap_top = ball_bottom - other_top
    overlap_bottom = other_bottom - ball_top
    
    # Find the smallest overlap
    min_overlap = min(overlap_left, overlap_right, overlap_top, overlap_bottom)
    
    # Determine collision direction based on minimum overlap
    if min_overlap == overlap_left or min_overlap == overlap_right:
        return 'horizontal'
    elif min_overlap == overlap_top or min_overlap == overlap_bottom:
        return 'vertical'
    else:
        # Fallback - if we can't determine a clear direction, return unknown
        return 'unknown'
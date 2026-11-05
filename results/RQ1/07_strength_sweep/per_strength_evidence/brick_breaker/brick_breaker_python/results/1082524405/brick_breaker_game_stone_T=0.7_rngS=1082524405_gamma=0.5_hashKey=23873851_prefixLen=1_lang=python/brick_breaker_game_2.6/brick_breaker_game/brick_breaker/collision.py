"""Collision detection and response rules for the Brick Breaker game."""

from typing import Tuple


def check_collision(rect1: Tuple[int, int, int, int], 
                   rect2: Tuple[int, int, int, int]) -> bool:
    """Check if two rectangles collide.
    
    Args:
        rect1: Tuple of (x, y, width, height) for the first rectangle
        rect2: Tuple of (x, y, width, height) for the second rectangle
        
    Returns:
        bool: True if the rectangles overlap, False otherwise
    """
    x1, y1, w1, h1 = rect1
    x2, y2, w2, h2 = rect2
    
    # Check if rectangles overlap
    return (x1 < x2 + w2 and
            x1 + w1 > x2 and
            y1 < y2 + h2 and
            y1 + h1 > y2)


def calculate_bounce_direction(ball_rect: Tuple[int, int, int, int],
                             brick_rect: Tuple[int, int, int, int]) -> str:
    """Determine the direction to bounce the ball based on collision.
    
    Args:
        ball_rect: Tuple of (x, y, width, height) for the ball
        brick_rect: Tuple of (x, y, width, height) for the brick
        
    Returns:
        str: Either 'horizontal' or 'vertical' depending on collision side
    """
    bx, by, bw, bh = ball_rect
    rx, ry, rw, rh = brick_rect
    
    # Calculate centers
    ball_center_x = bx + bw // 2
    ball_center_y = by + bh // 2
    brick_center_x = rx + rw // 2
    brick_center_y = ry + rh // 2
    
    # Calculate overlaps on both axes
    overlap_x = min(bx + bw - rx, rx + rw - bx)
    overlap_y = min(by + bh - ry, ry + rh - by)
    
    # Determine bounce direction based on smaller overlap
    if overlap_x < overlap_y:
        # Horizontal collision
        return 'horizontal'
    else:
        # Vertical collision
        return 'vertical'
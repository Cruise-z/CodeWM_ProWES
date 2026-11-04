"""Collision detection and response rules for the Brick Breaker game."""

from typing import Tuple


def check_collision(rect1: Tuple[float, float, float, float], 
                   rect2: Tuple[float, float, float, float]) -> bool:
    """Check if two rectangles collide.
    
    Args:
        rect1: Tuple of (x, y, width, height) representing the first rectangle
        rect2: Tuple of (x, y, width, height) representing the second rectangle
        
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


def handle_ball_paddle_collision(ball_rect: Tuple[float, float, float, float],
                               paddle_rect: Tuple[float, float, float, float]) -> str:
    """Determine the direction of ball bounce off the paddle.
    
    Args:
        ball_rect: Tuple of (x, y, width, height) representing the ball
        paddle_rect: Tuple of (x, y, width, height) representing the paddle
        
    Returns:
        str: Either 'horizontal' or 'vertical' depending on where the ball hit the paddle
    """
    bx, by, bw, bh = ball_rect
    px, py, pw, ph = paddle_rect
    
    # Calculate centers
    ball_center_x = bx + bw / 2
    ball_center_y = by + bh / 2
    paddle_center_x = px + pw / 2
    paddle_center_y = py + ph / 2
    
    # Determine collision side based on relative positions
    if abs(ball_center_x - paddle_center_x) > abs(ball_center_y - paddle_center_y):
        # Horizontal collision (side hit)
        return 'horizontal'
    else:
        # Vertical collision (top/bottom hit)
        return 'vertical'


def handle_ball_brick_collision(ball_rect: Tuple[float, float, float, float],
                              brick_rect: Tuple[float, float, float, float]) -> str:
    """Determine the direction of ball bounce off a brick.
    
    Args:
        ball_rect: Tuple of (x, y, width, height) representing the ball
        brick_rect: Tuple of (x, y, width, height) representing the brick
        
    Returns:
        str: Either 'horizontal' or 'vertical' depending on where the ball hit the brick
    """
    bx, by, bw, bh = ball_rect
    rx, ry, rw, rh = brick_rect
    
    # Calculate centers
    ball_center_x = bx + bw / 2
    ball_center_y = by + bh / 2
    brick_center_x = rx + rw / 2
    brick_center_y = ry + rh / 2
    
    # Calculate overlap distances
    overlap_x = min(bx + bw - rx, rx + rw - bx)
    overlap_y = min(by + bh - ry, ry + rh - by)
    
    # Determine collision side based on which axis has less overlap
    if overlap_x < overlap_y:
        # Horizontal collision (side hit)
        return 'horizontal'
    else:
        # Vertical collision (top/bottom hit)
        return 'vertical'
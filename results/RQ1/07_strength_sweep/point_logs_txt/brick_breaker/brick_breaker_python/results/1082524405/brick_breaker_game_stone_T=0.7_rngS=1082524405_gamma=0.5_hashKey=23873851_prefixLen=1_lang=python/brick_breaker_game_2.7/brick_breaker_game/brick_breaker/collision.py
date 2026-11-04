"""Collision detection and response rules for the Brick Breaker game."""

from typing import Tuple


def check_collision(rect1: Tuple[float, float, float, float], 
                   rect2: Tuple[float, float, float, float]) -> bool:
    """Check if two rectangles collide.
    
    Args:
        rect1: Tuple of (x, y, width, height) for the first rectangle
        rect2: Tuple of (x, y, width, height) for the second rectangle
        
    Returns:
        True if the rectangles overlap, False otherwise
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
        ball_rect: Tuple of (x, y, width, height) for the ball
        paddle_rect: Tuple of (x, y, width, height) for the paddle
        
    Returns:
        String indicating bounce direction ('horizontal' or 'vertical')
    """
    ball_left, ball_top, ball_width, ball_height = ball_rect
    paddle_left, paddle_top, paddle_width, paddle_height = paddle_rect
    
    # Calculate centers
    ball_center_x = ball_left + ball_width / 2
    ball_center_y = ball_top + ball_height / 2
    paddle_center_x = paddle_left + paddle_width / 2
    
    # Simple vertical bounce when hitting paddle
    return 'vertical'


def handle_ball_brick_collision(ball_rect: Tuple[float, float, float, float],
                              brick_rect: Tuple[float, float, float, float]) -> str:
    """Determine the direction of ball bounce off a brick.
    
    Args:
        ball_rect: Tuple of (x, y, width, height) for the ball
        brick_rect: Tuple of (x, y, width, height) for the brick
        
    Returns:
        String indicating bounce direction ('horizontal' or 'vertical')
    """
    ball_left, ball_top, ball_width, ball_height = ball_rect
    brick_left, brick_top, brick_width, brick_height = brick_rect
    
    # Calculate centers
    ball_center_x = ball_left + ball_width / 2
    ball_center_y = ball_top + ball_height / 2
    brick_center_x = brick_left + brick_width / 2
    brick_center_y = brick_top + brick_height / 2
    
    # Calculate overlaps
    overlap_x = min(ball_left + ball_width - brick_left, brick_left + brick_width - ball_left)
    overlap_y = min(ball_top + ball_height - brick_top, brick_top + brick_height - ball_top)
    
    # Determine bounce direction based on which axis has smaller overlap
    if overlap_x < overlap_y:
        return 'horizontal'
    else:
        return 'vertical'
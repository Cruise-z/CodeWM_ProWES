"""
Collision detection and response rules for the Brick Breaker game.

This module provides pure functions for detecting collisions between
game entities and determining appropriate responses.
"""

from typing import Tuple


def check_collision(rect1: Tuple[float, float, float, float], 
                   rect2: Tuple[float, float, float, float]) -> bool:
    """
    Check if two rectangles intersect.

    Args:
        rect1 (Tuple[float, float, float, float]): First rectangle as (x, y, width, height).
        rect2 (Tuple[float, float, float, float]): Second rectangle as (x, y, width, height).

    Returns:
        bool: True if the rectangles intersect, False otherwise.
    """
    x1, y1, w1, h1 = rect1
    x2, y2, w2, h2 = rect2
    
    # Calculate the edges of the rectangles
    left1, right1 = x1, x1 + w1
    top1, bottom1 = y1, y1 + h1
    
    left2, right2 = x2, x2 + w2
    top2, bottom2 = y2, y2 + h2
    
    # Check if rectangles don't overlap
    if right1 <= left2 or right2 <= left1 or bottom1 <= top2 or bottom2 <= top1:
        return False
    
    return True


def handle_ball_paddle_collision(ball_rect: Tuple[float, float, float, float],
                               paddle_rect: Tuple[float, float, float, float]) -> Tuple[bool, bool]:
    """
    Determine the bounce direction when the ball collides with the paddle.

    Args:
        ball_rect (Tuple[float, float, float, float]): The ball's bounding rectangle.
        paddle_rect (Tuple[float, float, float, float]): The paddle's bounding rectangle.

    Returns:
        Tuple[bool, bool]: A tuple of (horizontal_bounce, vertical_bounce) indicating
                          which directions to reverse the ball's velocity.
    """
    # Get the centers of both rectangles
    ball_center_x = ball_rect[0] + ball_rect[2] / 2
    ball_center_y = ball_rect[1] + ball_rect[3] / 2
    
    paddle_center_x = paddle_rect[0] + paddle_rect[2] / 2
    paddle_center_y = paddle_rect[1] + paddle_rect[3] / 2
    
    # Check if collision is from top (vertical bounce)
    # This happens when ball is below paddle and moving downward
    if (ball_center_y > paddle_center_y and 
        ball_rect[1] + ball_rect[3] >= paddle_rect[1] and 
        ball_rect[1] <= paddle_rect[1] + paddle_rect[3]):
        return False, True
    
    # Otherwise, it's a side collision (horizontal bounce)
    return True, False


def handle_ball_brick_collision(ball_rect: Tuple[float, float, float, float],
                              brick_rect: Tuple[float, float, float, float]) -> Tuple[bool, bool]:
    """
    Determine the bounce direction when the ball collides with a brick.

    Args:
        ball_rect (Tuple[float, float, float, float]): The ball's bounding rectangle.
        brick_rect (Tuple[float, float, float, float]): The brick's bounding rectangle.

    Returns:
        Tuple[bool, bool]: A tuple of (horizontal_bounce, vertical_bounce) indicating
                          which directions to reverse the ball's velocity.
    """
    # Calculate the overlap on each axis
    ball_left, ball_top, ball_width, ball_height = ball_rect
    brick_left, brick_top, brick_width, brick_height = brick_rect
    
    ball_right = ball_left + ball_width
    ball_bottom = ball_top + ball_height
    brick_right = brick_left + brick_width
    brick_bottom = brick_top + brick_height
    
    # Calculate overlap amounts
    overlap_left = ball_right - brick_left
    overlap_right = brick_right - ball_left
    overlap_top = ball_bottom - brick_top
    overlap_bottom = brick_bottom - ball_top
    
    # Find the smallest overlap
    min_overlap = min(overlap_left, overlap_right, overlap_top, overlap_bottom)
    
    # Determine bounce direction based on minimum overlap
    if min_overlap == overlap_left or min_overlap == overlap_right:
        # Horizontal collision (left or right side of brick)
        return True, False
    else:
        # Vertical collision (top or bottom of brick)
        return False, True
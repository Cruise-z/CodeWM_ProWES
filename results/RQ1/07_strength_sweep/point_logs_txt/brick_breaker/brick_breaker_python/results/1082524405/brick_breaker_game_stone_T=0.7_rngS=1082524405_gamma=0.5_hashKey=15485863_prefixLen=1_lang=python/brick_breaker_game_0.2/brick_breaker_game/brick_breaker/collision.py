"""
Collision detection rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between
game objects and determining appropriate responses.
"""

from typing import Tuple


def check_collision(rect1: Tuple[float, float, float, float], 
                   rect2: Tuple[float, float, float, float]) -> bool:
    """
    Check if two rectangles intersect.
    
    Args:
        rect1 (Tuple[float, float, float, float]): First rectangle as (x, y, width, height)
        rect2 (Tuple[float, float, float, float]): Second rectangle as (x, y, width, height)
        
    Returns:
        bool: True if the rectangles intersect, False otherwise
    """
    x1, y1, w1, h1 = rect1
    x2, y2, w2, h2 = rect2
    
    # Calculate the edges of each rectangle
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
    Determine how to handle a collision between ball and paddle.
    
    Args:
        ball_rect (Tuple[float, float, float, float]): Ball's bounding rectangle
        paddle_rect (Tuple[float, float, float, float]): Paddle's bounding rectangle
        
    Returns:
        Tuple[bool, bool]: (horizontal_bounce, vertical_bounce) indicating
                           which directions to bounce the ball
    """
    # Get the centers of both objects
    ball_center_x = ball_rect[0] + ball_rect[2] / 2
    ball_center_y = ball_rect[1] + ball_rect[3] / 2
    
    paddle_center_x = paddle_rect[0] + paddle_rect[2] / 2
    paddle_center_y = paddle_rect[1] + paddle_rect[3] / 2
    
    # Determine which side of the paddle was hit
    # Calculate distances from ball center to paddle edges
    left_dist = abs(ball_center_x - paddle_rect[0])
    right_dist = abs(ball_center_x - (paddle_rect[0] + paddle_rect[2]))
    top_dist = abs(ball_center_y - paddle_rect[1])
    bottom_dist = abs(ball_center_y - (paddle_rect[1] + paddle_rect[3]))
    
    # Find the minimum distance to determine which edge was hit
    min_dist = min(left_dist, right_dist, top_dist, bottom_dist)
    
    # If ball hits top or bottom of paddle, bounce vertically
    if min_dist == top_dist or min_dist == bottom_dist:
        return False, True  # Vertical bounce only
        
    # If ball hits left or right of paddle, bounce horizontally
    return True, False  # Horizontal bounce only


def handle_ball_brick_collision(ball_rect: Tuple[float, float, float, float],
                              brick_rect: Tuple[float, float, float, float]) -> Tuple[bool, bool]:
    """
    Determine how to handle a collision between ball and brick.
    
    Args:
        ball_rect (Tuple[float, float, float, float]): Ball's bounding rectangle
        brick_rect (Tuple[float, float, float, float]): Brick's bounding rectangle
        
    Returns:
        Tuple[bool, bool]: (horizontal_bounce, vertical_bounce) indicating
                           which directions to bounce the ball
    """
    # Get the centers of both objects
    ball_center_x = ball_rect[0] + ball_rect[2] / 2
    ball_center_y = ball_rect[1] + ball_rect[3] / 2
    
    brick_center_x = brick_rect[0] + brick_rect[2] / 2
    brick_center_y = brick_rect[1] + brick_rect[3] / 2
    
    # Calculate distances from ball center to brick edges
    left_dist = abs(ball_center_x - brick_rect[0])
    right_dist = abs(ball_center_x - (brick_rect[0] + brick_rect[2]))
    top_dist = abs(ball_center_y - brick_rect[1])
    bottom_dist = abs(ball_center_y - (brick_rect[1] + brick_rect[3]))
    
    # Find the minimum distance to determine which edge was hit
    min_dist = min(left_dist, right_dist, top_dist, bottom_dist)
    
    # If ball hits top or bottom of brick, bounce vertically
    if min_dist == top_dist or min_dist == bottom_dist:
        return False, True  # Vertical bounce only
        
    # If ball hits left or right of brick, bounce horizontally
    return True, False  # Horizontal bounce only
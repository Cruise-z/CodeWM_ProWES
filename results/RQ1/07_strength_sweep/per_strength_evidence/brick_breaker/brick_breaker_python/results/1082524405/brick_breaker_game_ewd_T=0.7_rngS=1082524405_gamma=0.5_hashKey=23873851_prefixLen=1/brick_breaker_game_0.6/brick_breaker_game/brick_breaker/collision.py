"""
Collision detection rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between
different game entities without side effects.
"""

from typing import Tuple


def check_collision(rect1: Tuple[int, int, int, int], rect2: Tuple[int, int, int, int]) -> bool:
    """
    Check if two rectangles overlap (collide).
    
    Args:
        rect1: A tuple representing the first rectangle as (x, y, width, height)
        rect2: A tuple representing the second rectangle as (x, y, width, height)
        
    Returns:
        True if the rectangles overlap, False otherwise
        
    Example:
        >>> check_collision((0, 0, 10, 10), (5, 5, 10, 10))
        True
        >>> check_collision((0, 0, 10, 10), (20, 20, 10, 10))
        False
    """
    x1, y1, w1, h1 = rect1
    x2, y2, w2, h2 = rect2
    
    # Calculate the boundaries of each rectangle
    left1, right1 = x1, x1 + w1
    top1, bottom1 = y1, y1 + h1
    
    left2, right2 = x2, x2 + w2
    top2, bottom2 = y2, y2 + h2
    
    # Check if rectangles overlap
    return not (right1 <= left2 or 
                left1 >= right2 or 
                bottom1 <= top2 or 
                top1 >= bottom2)


def check_ball_paddle_collision(ball_rect: Tuple[int, int, int, int], 
                              paddle_rect: Tuple[int, int, int, int]) -> bool:
    """
    Check if the ball collides with the paddle.
    
    Args:
        ball_rect: A tuple representing the ball rectangle as (x, y, width, height)
        paddle_rect: A tuple representing the paddle rectangle as (x, y, width, height)
        
    Returns:
        True if the ball and paddle collide, False otherwise
    """
    return check_collision(ball_rect, paddle_rect)


def check_ball_brick_collision(ball_rect: Tuple[int, int, int, int], 
                             brick_rect: Tuple[int, int, int, int]) -> bool:
    """
    Check if the ball collides with a brick.
    
    Args:
        ball_rect: A tuple representing the ball rectangle as (x, y, width, height)
        brick_rect: A tuple representing the brick rectangle as (x, y, width, height)
        
    Returns:
        True if the ball and brick collide, False otherwise
    """
    return check_collision(ball_rect, brick_rect)


def check_wall_collision(ball_rect: Tuple[int, int, int, int], 
                        screen_width: int, screen_height: int) -> Tuple[bool, bool, bool]:
    """
    Check if the ball collides with the screen walls.
    
    Args:
        ball_rect: A tuple representing the ball rectangle as (x, y, width, height)
        screen_width: The width of the game screen
        screen_height: The height of the game screen
        
    Returns:
        A tuple of (left_collision, right_collision, top_collision, bottom_collision)
        where each boolean indicates if that wall was hit
    """
    x, y, w, h = ball_rect
    
    left_collision = x <= 0
    right_collision = x + w >= screen_width
    top_collision = y <= 0
    bottom_collision = y + h >= screen_height
    
    return (left_collision, right_collision, top_collision, bottom_collision)
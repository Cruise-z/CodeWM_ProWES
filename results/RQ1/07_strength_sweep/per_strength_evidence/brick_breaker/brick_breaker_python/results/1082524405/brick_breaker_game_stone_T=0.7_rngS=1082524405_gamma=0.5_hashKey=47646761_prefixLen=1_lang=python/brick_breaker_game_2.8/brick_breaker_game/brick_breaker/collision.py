"""
Collision detection implementation for the Brick Breaker game.

This module provides pure collision detection functions used to determine
when game objects intersect with each other.
"""

import pygame
from typing import Union


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """
    Check if two rectangles collide with each other.
    
    Args:
        rect1: First rectangle to check
        rect2: Second rectangle to check
        
    Returns:
        bool: True if the rectangles overlap, False otherwise
    """
    return rect1.colliderect(rect2)


def ball_paddle_collision(ball_rect: pygame.Rect, paddle_rect: pygame.Rect) -> str:
    """
    Determine the type of collision between ball and paddle.
    
    Args:
        ball_rect: Rectangle representing the ball
        paddle_rect: Rectangle representing the paddle
        
    Returns:
        str: Collision type - 'top', 'side', or 'none'
    """
    # Check if ball is above the paddle
    if ball_rect.bottom <= paddle_rect.top and ball_rect.top <= paddle_rect.top:
        return 'top'
    
    # Check if ball hits the side of the paddle
    if (ball_rect.right >= paddle_rect.left and 
        ball_rect.left <= paddle_rect.right and
        ball_rect.bottom > paddle_rect.top):
        return 'side'
    
    return 'none'


def ball_brick_collision(ball_rect: pygame.Rect, brick_rect: pygame.Rect) -> str:
    """
    Determine which side of a brick was hit by the ball.
    
    Args:
        ball_rect: Rectangle representing the ball
        brick_rect: Rectangle representing the brick
        
    Returns:
        str: Collision side - 'top', 'bottom', 'left', 'right', or 'none'
    """
    # Calculate the overlap on each axis
    left_overlap = ball_rect.right - brick_rect.left
    right_overlap = brick_rect.right - ball_rect.left
    top_overlap = ball_rect.bottom - brick_rect.top
    bottom_overlap = brick_rect.bottom - ball_rect.top
    
    # Find the smallest overlap
    min_overlap = min(left_overlap, right_overlap, top_overlap, bottom_overlap)
    
    if min_overlap == top_overlap:
        return 'top'
    elif min_overlap == bottom_overlap:
        return 'bottom'
    elif min_overlap == left_overlap:
        return 'left'
    elif min_overlap == right_overlap:
        return 'right'
    
    return 'none'
"""
Collision detection and response for the brick breaker game.

This module provides pure collision rules used by the game engine
to determine when objects intersect and how to respond.
"""

import pygame
from typing import Union


def check_collision(obj1: pygame.Rect, obj2: pygame.Rect) -> bool:
    """
    Check if two rectangular objects collide with each other.
    
    Args:
        obj1: First object's rectangle (pygame.Rect)
        obj2: Second object's rectangle (pygame.Rect)
        
    Returns:
        bool: True if the rectangles intersect, False otherwise
    """
    return obj1.colliderect(obj2)


def handle_ball_paddle_collision(ball: pygame.Rect, paddle: pygame.Rect) -> str:
    """
    Determine the collision response when ball hits paddle.
    
    Args:
        ball: Ball's rectangle (pygame.Rect)
        paddle: Paddle's rectangle (pygame.Rect)
        
    Returns:
        str: Direction of bounce ('horizontal', 'vertical', or 'both')
    """
    # Calculate overlap amounts
    left_overlap = ball.right - paddle.left
    right_overlap = paddle.right - ball.left
    top_overlap = ball.bottom - paddle.top
    bottom_overlap = paddle.bottom - ball.top
    
    # Find the smallest overlap
    min_overlap = min(left_overlap, right_overlap, top_overlap, bottom_overlap)
    
    # Determine collision side based on minimum overlap
    if min_overlap == top_overlap or min_overlap == bottom_overlap:
        return 'vertical'
    else:
        return 'horizontal'


def handle_ball_brick_collision(ball: pygame.Rect, brick: pygame.Rect) -> str:
    """
    Determine the collision response when ball hits a brick.
    
    Args:
        ball: Ball's rectangle (pygame.Rect)
        brick: Brick's rectangle (pygame.Rect)
        
    Returns:
        str: Direction of bounce ('horizontal', 'vertical', or 'both')
    """
    # Calculate overlap amounts
    left_overlap = ball.right - brick.left
    right_overlap = brick.right - ball.left
    top_overlap = ball.bottom - brick.top
    bottom_overlap = brick.bottom - ball.top
    
    # Find the smallest overlap
    min_overlap = min(left_overlap, right_overlap, top_overlap, bottom_overlap)
    
    # Determine collision side based on minimum overlap
    if min_overlap == top_overlap or min_overlap == bottom_overlap:
        return 'vertical'
    else:
        return 'horizontal'
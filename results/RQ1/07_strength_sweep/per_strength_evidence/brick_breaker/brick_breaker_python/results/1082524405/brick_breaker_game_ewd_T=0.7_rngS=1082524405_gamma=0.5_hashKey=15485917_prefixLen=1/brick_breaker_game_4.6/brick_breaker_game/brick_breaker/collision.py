"""
Collision detection and response rules for the brick breaker game.

This module provides pure functions for detecting collisions between
game entities and determining appropriate responses.
"""

import pygame
from typing import Tuple


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """
    Check if two rectangles overlap (collide).
    
    Args:
        rect1: First rectangle to check
        rect2: Second rectangle to check
        
    Returns:
        True if the rectangles overlap, False otherwise
    """
    return rect1.colliderect(rect2)


def handle_ball_paddle_collision(ball_rect: pygame.Rect, paddle_rect: pygame.Rect) -> Tuple[bool, bool]:
    """
    Determine collision response between ball and paddle.
    
    Args:
        ball_rect: Rectangle representing the ball's position and size
        paddle_rect: Rectangle representing the paddle's position and size
        
    Returns:
        Tuple of (horizontal_bounce, vertical_bounce) indicating which axes to bounce
    """
    # Check if ball hits paddle from above
    if ball_rect.bottom >= paddle_rect.top and \
       ball_rect.top <= paddle_rect.top and \
       ball_rect.right > paddle_rect.left and \
       ball_rect.left < paddle_rect.right:
        return False, True  # Vertical bounce only
    
    # Default case - no collision
    return False, False


def handle_ball_brick_collision(ball_rect: pygame.Rect, brick_rect: pygame.Rect) -> Tuple[bool, bool]:
    """
    Determine collision response between ball and brick.
    
    Args:
        ball_rect: Rectangle representing the ball's position and size
        brick_rect: Rectangle representing the brick's position and size
        
    Returns:
        Tuple of (horizontal_bounce, vertical_bounce) indicating which axes to bounce
    """
    # Calculate overlap amounts on each axis
    dx = min(ball_rect.right - brick_rect.left, brick_rect.right - ball_rect.left)
    dy = min(ball_rect.bottom - brick_rect.top, brick_rect.bottom - ball_rect.top)
    
    # Determine which axis had less overlap
    if dx >= dy:
        # Vertical collision (ball hit top or bottom of brick)
        return False, True
    else:
        # Horizontal collision (ball hit side of brick)
        return True, False
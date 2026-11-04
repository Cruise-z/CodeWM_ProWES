"""
Collision detection and response rules for the brick breaker game.

This module contains pure logic functions for detecting collisions between
game entities and determining appropriate responses.
"""

from typing import Union
from pygame import Rect


def check_collision(rect1: Union[Rect, object], rect2: Union[Rect, object]) -> bool:
    """
    Check if two rectangles collide.
    
    Args:
        rect1: First rectangle (or object with colliderect method)
        rect2: Second rectangle (or object with colliderect method)
        
    Returns:
        True if the rectangles intersect, False otherwise
    """
    # Handle cases where objects might not have colliderect method
    if hasattr(rect1, 'colliderect') and hasattr(rect2, 'colliderect'):
        return rect1.colliderect(rect2)
    else:
        # Fallback: try direct rect intersection
        return rect1.colliderect(rect2) if isinstance(rect1, Rect) and isinstance(rect2, Rect) else False


def handle_ball_paddle_collision(ball_rect: Rect, paddle_rect: Rect) -> tuple:
    """
    Determine the response when ball collides with paddle.
    
    Args:
        ball_rect: Rectangle representing the ball's position and size
        paddle_rect: Rectangle representing the paddle's position and size
        
    Returns:
        Tuple of (horizontal_bounce, vertical_bounce) indicating which directions to reverse
    """
    # Simple collision response - bounce vertically on hit
    return False, True


def handle_ball_brick_collision(ball_rect: Rect, brick_rect: Rect) -> tuple:
    """
    Determine the response when ball collides with a brick.
    
    Args:
        ball_rect: Rectangle representing the ball's position and size
        brick_rect: Rectangle representing the brick's position and size
        
    Returns:
        Tuple of (horizontal_bounce, vertical_bounce) indicating which directions to reverse
    """
    # Calculate overlap in both dimensions
    dx = ball_rect.centerx - brick_rect.centerx
    dy = ball_rect.centery - brick_rect.centery
    
    # Determine collision side based on overlap
    if abs(dx) > abs(dy):
        # Horizontal collision (left/right)
        return True, False
    else:
        # Vertical collision (top/bottom)
        return False, True
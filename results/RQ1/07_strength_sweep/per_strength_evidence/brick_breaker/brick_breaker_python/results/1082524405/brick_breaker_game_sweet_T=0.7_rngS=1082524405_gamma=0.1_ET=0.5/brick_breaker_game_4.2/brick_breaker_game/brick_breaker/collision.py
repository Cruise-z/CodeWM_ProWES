"""
Collision detection rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between
game entities and determining appropriate responses.
"""

import pygame
from typing import Any


def check_collision(obj1: Any, obj2: Any) -> bool:
    """
    Check if two objects collide based on their rectangular bounds.
    
    This function determines if two pygame.Rect-based objects are overlapping.
    It uses pygame's built-in collide_rect method for accurate collision detection.
    
    Args:
        obj1: First object with a rect attribute (pygame.Rect)
        obj2: Second object with a rect attribute (pygame.Rect)
        
    Returns:
        True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_paddle_collision(ball: Any, paddle: Any) -> str:
    """
    Determine the appropriate bounce direction when the ball hits the paddle.
    
    Args:
        ball: The ball object with a rect attribute
        paddle: The paddle object with a rect attribute
        
    Returns:
        String indicating bounce direction ('horizontal' or 'vertical')
    """
    # Check if ball is hitting the paddle from above (bounce vertically)
    if ball.rect.bottom >= paddle.rect.top and ball.rect.top <= paddle.rect.top:
        return 'vertical'
    
    # Otherwise, assume horizontal bounce (side hit)
    return 'horizontal'


def handle_ball_brick_collision(ball: Any, brick: Any) -> str:
    """
    Determine the appropriate bounce direction when the ball hits a brick.
    
    Args:
        ball: The ball object with a rect attribute
        brick: The brick object with a rect attribute
        
    Returns:
        String indicating bounce direction ('horizontal' or 'vertical')
    """
    # Calculate the overlap on each axis
    overlap_x = min(ball.rect.right - brick.rect.left, brick.rect.right - ball.rect.left)
    overlap_y = min(ball.rect.bottom - brick.rect.top, brick.rect.bottom - ball.rect.top)
    
    # Determine which axis had less overlap - that's the primary collision axis
    if overlap_x < overlap_y:
        return 'horizontal'
    else:
        return 'vertical'
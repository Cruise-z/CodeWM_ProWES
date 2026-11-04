"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure logic functions for detecting collisions
between game entities and determining appropriate responses.
"""

import pygame
from typing import Any


def check_collision(obj1: Any, obj2: Any) -> bool:
    """
    Check if two game objects collide based on their rectangular bounds.
    
    This function performs a simple axis-aligned bounding box (AABB) collision
    detection between two objects that have a 'rect' attribute with 'left',
    'right', 'top', and 'bottom' properties.
    
    Args:
        obj1: First game object with a rect attribute
        obj2: Second game object with a rect attribute
        
    Returns:
        bool: True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_paddle_collision(ball: Any, paddle: Any) -> str:
    """
    Determine the bounce direction when the ball hits the paddle.
    
    Args:
        ball: The ball object with a rect attribute
        paddle: The paddle object with a rect attribute
        
    Returns:
        str: Direction of bounce ('horizontal' or 'vertical')
    """
    # Check if ball hits paddle from above (vertical bounce)
    if ball.rect.bottom >= paddle.rect.top and ball.rect.top <= paddle.rect.top:
        return 'vertical'
    
    # Otherwise, assume horizontal bounce (side hit)
    return 'horizontal'


def handle_ball_brick_collision(ball: Any, brick: Any) -> str:
    """
    Determine the bounce direction when the ball hits a brick.
    
    Args:
        ball: The ball object with a rect attribute
        brick: The brick object with a rect attribute
        
    Returns:
        str: Direction of bounce ('horizontal' or 'vertical')
    """
    # Calculate overlap on both axes
    dx = (ball.rect.centerx - brick.rect.centerx)
    dy = (ball.rect.centery - brick.rect.centery)
    
    # Determine which side was hit based on overlap
    if abs(dx) > abs(dy):
        # Horizontal collision (left/right side of brick)
        return 'horizontal'
    else:
        # Vertical collision (top/bottom of brick)
        return 'vertical'
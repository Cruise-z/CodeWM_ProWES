"""
Collision detection and response for the Brick Breaker game.

This module provides functions for detecting collisions between game entities
and determining appropriate responses.
"""

import pygame
from typing import Union


def check_collision(entity1: Union[pygame.Rect, object], entity2: Union[pygame.Rect, object]) -> bool:
    """
    Check if two entities collide with each other.
    
    Args:
        entity1: First entity (either a pygame.Rect or an object with a rect attribute).
        entity2: Second entity (either a pygame.Rect or an object with a rect attribute).
        
    Returns:
        bool: True if the entities collide, False otherwise.
    """
    # Get the rect attribute from objects that have it, or use the object directly if it's a Rect
    rect1 = getattr(entity1, 'rect', entity1)
    rect2 = getattr(entity2, 'rect', entity2)
    
    # Use pygame's colliderect method to check for collision
    return rect1.colliderect(rect2)


def get_collision_direction(ball: object, brick: object) -> str:
    """
    Determine the direction of collision between the ball and a brick.
    
    Args:
        ball: The ball object with a rect attribute.
        brick: The brick object with a rect attribute.
        
    Returns:
        str: The direction of collision ('horizontal' or 'vertical').
    """
    ball_rect = ball.rect
    brick_rect = brick.rect
    
    # Calculate the overlap in both directions
    dx = ball_rect.centerx - brick_rect.centerx
    dy = ball_rect.centery - brick_rect.centery
    
    # Get the absolute values of overlaps
    abs_dx = abs(dx)
    abs_dy = abs(dy)
    
    # Determine which axis had the smaller overlap
    if abs_dx > abs_dy:
        # Collision occurred on the horizontal axis
        return 'horizontal'
    else:
        # Collision occurred on the vertical axis
        return 'vertical'
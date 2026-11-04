"""
Collision detection and response for the Brick Breaker game.

This module provides functions for detecting collisions between game entities
and determining appropriate responses.
"""

import pygame
from typing import Union


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """
    Check if two rectangles collide with each other.
    
    Args:
        rect1 (pygame.Rect): First rectangle to check.
        rect2 (pygame.Rect): Second rectangle to check.
        
    Returns:
        bool: True if the rectangles collide, False otherwise.
    """
    return rect1.colliderect(rect2)


def calculate_bounce_direction(ball_rect: pygame.Rect, obj_rect: pygame.Rect) -> str:
    """
    Determine the direction of bounce based on how the ball hits an object.
    
    Args:
        ball_rect (pygame.Rect): Rectangle representing the ball's position and size.
        obj_rect (pygame.Rect): Rectangle representing the object's position and size.
        
    Returns:
        str: Direction of the bounce ('horizontal', 'vertical', or 'both').
    """
    # Calculate the center points of both rectangles
    ball_center_x = ball_rect.centerx
    ball_center_y = ball_rect.centery
    obj_center_x = obj_rect.centerx
    obj_center_y = obj_rect.centery
    
    # Calculate the overlap in x and y directions
    overlap_x = min(ball_rect.right - obj_rect.left, obj_rect.right - ball_rect.left)
    overlap_y = min(ball_rect.bottom - obj_rect.top, obj_rect.bottom - ball_rect.top)
    
    # Determine which axis has less overlap
    if overlap_x < overlap_y:
        # Horizontal collision
        return 'horizontal'
    elif overlap_y < overlap_x:
        # Vertical collision
        return 'vertical'
    else:
        # Both overlaps are equal, treat as both directions
        return 'both'
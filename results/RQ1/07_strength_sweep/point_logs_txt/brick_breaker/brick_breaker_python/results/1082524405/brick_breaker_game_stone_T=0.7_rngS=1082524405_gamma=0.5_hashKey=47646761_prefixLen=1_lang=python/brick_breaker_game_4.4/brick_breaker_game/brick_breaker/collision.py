"""
Collision detection rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between
game entities and determining appropriate responses.
"""

import pygame
from typing import Union


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """
    Check if two rectangles collide with each other.
    
    This function determines whether two rectangular areas overlap,
    including cases where they touch at edges or corners.
    
    Args:
        rect1: First rectangle to check
        rect2: Second rectangle to check
        
    Returns:
        bool: True if the rectangles collide, False otherwise
    """
    return rect1.colliderect(rect2)


def calculate_bounce_direction(ball_rect: pygame.Rect, object_rect: pygame.Rect) -> str:
    """
    Determine the direction to bounce the ball based on collision.
    
    This function calculates whether the ball should bounce horizontally
    or vertically based on how it collided with another object.
    
    Args:
        ball_rect: Rectangle representing the ball's position and size
        object_rect: Rectangle representing the object's position and size
        
    Returns:
        str: The bounce direction - "horizontal" or "vertical"
    """
    # Calculate the relative positions
    ball_center_x = ball_rect.centerx
    ball_center_y = ball_rect.centery
    object_center_x = object_rect.centerx
    object_center_y = object_rect.centery
    
    # Calculate the differences
    dx = ball_center_x - object_center_x
    dy = ball_center_y - object_center_y
    
    # Determine which axis has the larger difference
    if abs(dx) > abs(dy):
        return "horizontal"
    else:
        return "vertical"
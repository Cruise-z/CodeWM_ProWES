"""Collision detection and response rules for the brick breaker game."""

import pygame


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """Check if two rectangles collide.
    
    Args:
        rect1: First rectangle to check.
        rect2: Second rectangle to check.
        
    Returns:
        True if the rectangles overlap, False otherwise.
    """
    return rect1.colliderect(rect2)
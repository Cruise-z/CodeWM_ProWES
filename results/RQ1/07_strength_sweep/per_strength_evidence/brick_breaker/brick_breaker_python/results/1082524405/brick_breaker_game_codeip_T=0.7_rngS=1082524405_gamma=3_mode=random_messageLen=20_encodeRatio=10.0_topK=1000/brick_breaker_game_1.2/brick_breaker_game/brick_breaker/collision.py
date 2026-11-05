"""
Collision detection rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between
game entities without any side effects or dependencies on game state.
"""

import pygame
from typing import Any


def check_collision(obj1: Any, obj2: Any) -> bool:
    """
    Check if two objects collide based on their rectangular bounds.
    
    This function performs axis-aligned bounding box (AABB) collision
    detection between two objects that have a 'rect' attribute containing
    a pygame.Rect object.
    
    Args:
        obj1: First object with a rect attribute.
        obj2: Second object with a rect attribute.
        
    Returns:
        bool: True if the objects collide, False otherwise.
    """
    return obj1.rect.colliderect(obj2.rect)
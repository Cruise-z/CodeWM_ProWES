"""
Collision detection rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between
game entities, following the game's physics and rules.
"""

import pygame
from typing import Any


def check_collision(obj1: Any, obj2: Any) -> bool:
    """
    Check if two objects collide based on their rectangular boundaries.
    
    This function implements axis-aligned bounding box (AABB) collision
    detection. Two objects are considered to be colliding if their
    rectangular representations overlap.
    
    Args:
        obj1: First object with a rect attribute (pygame.Rect)
        obj2: Second object with a rect attribute (pygame.Rect)
        
    Returns:
        True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)
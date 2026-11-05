"""
Collision detection module for the Brick Breaker game.

This module provides pure collision detection functions used throughout the game.
"""

from typing import Any


def check_collision(obj1: Any, obj2: Any) -> bool:
    """
    Check if two objects collide based on their rect attributes.
    
    Args:
        obj1: First object with a rect attribute (pygame.Rect).
        obj2: Second object with a rect attribute (pygame.Rect).
        
    Returns:
        bool: True if the objects collide, False otherwise.
    """
    return obj1.rect.colliderect(obj2.rect)
"""
Collision detection rules for the Brick Breaker game.

This module contains pure collision detection functions that determine
when game entities intersect with each other.
"""

import pygame
from typing import Any


def check_collision(obj1: Any, obj2: Any) -> bool:
    """
    Check if two game objects collide with each other.
    
    This function uses pygame's built-in rectangle collision detection
    to determine if two objects with rect attributes overlap.
    
    Args:
        obj1: First game object with a rect attribute.
        obj2: Second game object with a rect attribute.
        
    Returns:
        bool: True if the objects collide, False otherwise.
    """
    return obj1.rect.colliderect(obj2.rect)
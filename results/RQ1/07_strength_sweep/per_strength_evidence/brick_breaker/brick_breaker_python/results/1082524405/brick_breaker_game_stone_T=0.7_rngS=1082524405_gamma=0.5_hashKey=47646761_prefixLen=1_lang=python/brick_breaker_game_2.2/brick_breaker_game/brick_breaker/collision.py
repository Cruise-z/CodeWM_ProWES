"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between
game entities and determining appropriate responses.
"""

from typing import Any


def check_collision(entity1: Any, entity2: Any) -> bool:
    """
    Check if two rectangular entities collide with each other.
    
    This function determines if two entities (with x, y, width, and height attributes)
    overlap or touch each other.
    
    Args:
        entity1: First entity with x, y, width, and height attributes
        entity2: Second entity with x, y, width, and height attributes
        
    Returns:
        bool: True if the entities collide or touch, False otherwise
    """
    # Check if entities overlap or touch
    return (
        entity1.x < entity2.x + entity2.width and
        entity1.x + entity1.width > entity2.x and
        entity1.y < entity2.y + entity2.height and
        entity1.y + entity1.height > entity2.y
    )
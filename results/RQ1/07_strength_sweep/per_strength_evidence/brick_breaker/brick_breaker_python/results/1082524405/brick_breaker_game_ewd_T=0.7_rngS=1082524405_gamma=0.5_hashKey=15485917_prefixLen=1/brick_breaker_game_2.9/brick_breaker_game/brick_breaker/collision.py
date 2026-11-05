"""
Collision detection logic for the brick breaker game.

This module provides functions to detect collisions between game entities
such as the ball, paddle, and bricks.
"""

from typing import Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(entity1: object, entity2: object) -> bool:
    """
    Check if two entities collide based on their bounding boxes.

    Args:
        entity1: First entity with a get_bounds() method returning (x, y, width, height).
        entity2: Second entity with a get_bounds() method returning (x, y, width, height).

    Returns:
        True if the entities collide, False otherwise.
    """
    # Get bounding boxes for both entities
    bounds1 = entity1.get_bounds()
    bounds2 = entity2.get_bounds()
    
    # Extract coordinates and dimensions
    x1, y1, w1, h1 = bounds1
    x2, y2, w2, h2 = bounds2
    
    # Check for collision using axis-aligned bounding box (AABB) method
    return (x1 < x2 + w2 and
            x1 + w1 > x2 and
            y1 < y2 + h2 and
            y1 + h1 > y2)
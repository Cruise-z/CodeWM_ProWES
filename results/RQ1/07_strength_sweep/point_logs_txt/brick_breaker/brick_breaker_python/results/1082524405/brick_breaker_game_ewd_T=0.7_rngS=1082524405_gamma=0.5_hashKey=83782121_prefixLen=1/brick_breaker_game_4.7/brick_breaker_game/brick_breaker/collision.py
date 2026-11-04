"""
Collision detection and response rules for the Brick Breaker game.

This module provides pure collision detection functions used by the game
to determine when entities interact with each other.
"""

from typing import Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(entity1: Union[Ball, Paddle, Brick], 
                   entity2: Union[Ball, Paddle, Brick]) -> bool:
    """
    Check if two entities collide with each other.

    This function implements simple axis-aligned bounding box (AABB) collision
    detection between two rectangular entities.

    Args:
        entity1: First entity (Ball, Paddle, or Brick)
        entity2: Second entity (Ball, Paddle, or Brick)

    Returns:
        True if the entities collide, False otherwise
    """
    # Get bounding boxes for both entities
    # For simplicity, we assume all entities have x, y, width, and height attributes
    # Ball is treated as a point for collision purposes
    
    # Check if entity1 is a Ball
    if isinstance(entity1, Ball):
        # Treat ball as a point for collision with paddle/brick
        # Check if ball is within entity2's rectangle
        return (entity1.x >= entity2.x and 
                entity1.x <= entity2.x + entity2.width and
                entity1.y >= entity2.y and 
                entity1.y <= entity2.y + entity2.height)
    
    # Check if entity2 is a Ball
    elif isinstance(entity2, Ball):
        # Treat ball as a point for collision with paddle/brick
        # Check if ball is within entity1's rectangle
        return (entity2.x >= entity1.x and 
                entity2.x <= entity1.x + entity1.width and
                entity2.y >= entity1.y and 
                entity2.y <= entity1.y + entity1.height)
    
    # Both entities are not balls, perform standard AABB collision
    else:
        # Check if rectangles overlap
        return (entity1.x < entity2.x + entity2.width and
                entity1.x + entity1.width > entity2.x and
                entity1.y < entity2.y + entity2.height and
                entity1.y + entity1.height > entity2.y)
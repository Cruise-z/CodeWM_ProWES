"""
Collision detection logic for the brick breaker game.

This module provides functions to detect collisions between game entities
such as the ball and paddle, or the ball and bricks.
"""

from typing import Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(entity1: Union[Ball, Paddle, Brick], 
                   entity2: Union[Ball, Paddle, Brick]) -> bool:
    """
    Check if two entities are colliding.
    
    This function determines whether two game entities (ball, paddle, or brick)
    are overlapping or touching each other based on their rectangular bounds.
    
    Args:
        entity1: First game entity (Ball, Paddle, or Brick)
        entity2: Second game entity (Ball, Paddle, or Brick)
        
    Returns:
        True if the entities are colliding, False otherwise
    """
    # Check if entities are of compatible types for collision detection
    if isinstance(entity1, Ball) and isinstance(entity2, (Paddle, Brick)):
        # For ball vs paddle/brick, we check axis-aligned bounding box collision
        return (entity1.x - entity1.radius < entity2.x + entity2.width and
                entity1.x + entity1.radius > entity2.x and
                entity1.y - entity1.radius < entity2.y + entity2.height and
                entity1.y + entity1.radius > entity2.y)
    
    elif isinstance(entity2, Ball) and isinstance(entity1, (Paddle, Brick)):
        # For paddle/brick vs ball, we check axis-aligned bounding box collision
        return (entity2.x - entity2.radius < entity1.x + entity1.width and
                entity2.x + entity2.radius > entity1.x and
                entity2.y - entity2.radius < entity1.y + entity1.height and
                entity2.y + entity2.radius > entity1.y)
    
    else:
        # For paddle vs brick or other combinations, we check axis-aligned bounding box
        return (entity1.x < entity2.x + entity2.width and
                entity1.x + entity1.width > entity2.x and
                entity1.y < entity2.y + entity2.height and
                entity1.y + entity1.height > entity2.y)
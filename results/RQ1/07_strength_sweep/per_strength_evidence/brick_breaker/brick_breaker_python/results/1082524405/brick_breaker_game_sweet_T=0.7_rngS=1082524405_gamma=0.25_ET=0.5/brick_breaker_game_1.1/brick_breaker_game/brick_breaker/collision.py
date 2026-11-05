"""
Collision detection logic for the Brick Breaker game.

This module provides functions for detecting collisions between game entities
such as balls, paddles, and bricks.
"""

from typing import Tuple, Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(entity1: Union[Ball, Paddle, Brick], 
                   entity2: Union[Ball, Paddle, Brick]) -> bool:
    """
    Check if two entities collide based on their bounding boxes.

    Args:
        entity1: First entity (Ball, Paddle, or Brick).
        entity2: Second entity (Ball, Paddle, or Brick).

    Returns:
        True if the entities collide, False otherwise.
    """
    # Get bounding boxes for both entities
    bounds1 = _get_bounds(entity1)
    bounds2 = _get_bounds(entity2)
    
    # Check if the rectangles overlap
    return (bounds1[0] < bounds2[2] and 
            bounds1[2] > bounds2[0] and 
            bounds1[1] < bounds2[3] and 
            bounds1[3] > bounds2[1])


def _get_bounds(entity: Union[Ball, Paddle, Brick]) -> Tuple[float, float, float, float]:
    """
    Get the bounding box coordinates of an entity.

    Args:
        entity: The entity to get bounds for (Ball, Paddle, or Brick).

    Returns:
        A tuple containing (left, top, right, bottom) coordinates.
    """
    if isinstance(entity, Ball):
        # For a ball, we consider its center and radius
        return (
            entity.x - entity.radius,
            entity.y - entity.radius,
            entity.x + entity.radius,
            entity.y + entity.radius
        )
    else:
        # For paddles and bricks, use their defined bounds method
        return entity.get_bounds()
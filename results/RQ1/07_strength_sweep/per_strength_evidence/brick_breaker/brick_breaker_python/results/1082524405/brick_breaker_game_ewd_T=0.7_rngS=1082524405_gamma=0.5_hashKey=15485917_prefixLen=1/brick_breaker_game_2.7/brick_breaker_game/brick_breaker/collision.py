"""Collision detection logic for the brick breaker game."""

from typing import Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(obj1: Union[Ball, Paddle, Brick], obj2: Union[Ball, Paddle, Brick]) -> bool:
    """Check if two game objects collide.

    Args:
        obj1: First game object (Ball, Paddle, or Brick).
        obj2: Second game object (Ball, Paddle, or Brick).

    Returns:
        True if the objects collide, False otherwise.
    """
    # Check if objects are of compatible types
    if not isinstance(obj1, (Ball, Paddle, Brick)) or not isinstance(obj2, (Ball, Paddle, Brick)):
        return False
    
    # Simple rectangle collision detection
    return (
        obj1.x < obj2.x + obj2.width and
        obj1.x + obj1.width > obj2.x and
        obj1.y < obj2.y + obj2.height and
        obj1.y + obj1.height > obj2.y
    )
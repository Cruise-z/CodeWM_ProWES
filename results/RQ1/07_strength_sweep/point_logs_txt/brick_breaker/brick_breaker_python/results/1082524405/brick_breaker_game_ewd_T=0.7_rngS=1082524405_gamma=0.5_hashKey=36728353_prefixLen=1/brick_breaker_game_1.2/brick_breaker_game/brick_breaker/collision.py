"""
Collision detection rules for the brick breaker game.

This module contains pure collision detection logic used by the game engine
to determine when the ball collides with other game entities.
"""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, entity: Union[Brick, Paddle]) -> bool:
    """
    Check if the ball collides with a brick or paddle.

    Args:
        ball: The ball object to check collision for
        entity: The brick or paddle object to check collision against

    Returns:
        True if there is a collision, False otherwise
    """
    return ball.rect.colliderect(entity.rect)


def get_collision_direction(ball: Ball, entity: Union[Brick, Paddle]) -> str:
    """
    Determine the direction of collision between the ball and an entity.

    Args:
        ball: The ball object involved in the collision
        entity: The brick or paddle object involved in the collision

    Returns:
        String indicating collision direction ('horizontal' or 'vertical')
    """
    # Calculate the overlap in both directions
    dx = ball.rect.centerx - entity.rect.centerx
    dy = ball.rect.centery - entity.rect.centery
    
    # Calculate half sizes
    ball_half_width = ball.rect.width / 2
    ball_half_height = ball.rect.height / 2
    entity_half_width = entity.rect.width / 2
    entity_half_height = entity.rect.height / 2
    
    # Calculate overlap distances
    overlap_x = ball_half_width + entity_half_width - abs(dx)
    overlap_y = ball_half_height + entity_half_height - abs(dy)
    
    # Determine which axis has less overlap
    if overlap_x >= overlap_y:
        # Collision occurred on vertical axis
        return 'vertical'
    else:
        # Collision occurred on horizontal axis
        return 'horizontal'
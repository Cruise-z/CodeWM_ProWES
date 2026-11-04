"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between game entities
and determining appropriate responses.
"""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(entity1: Union[Ball, Brick, Paddle], entity2: Union[Ball, Brick, Paddle]) -> bool:
    """
    Check if two game entities collide with each other.

    Args:
        entity1: First game entity (Ball, Brick, or Paddle)
        entity2: Second game entity (Ball, Brick, or Paddle)

    Returns:
        True if the entities collide, False otherwise
    """
    return entity1.rect.colliderect(entity2.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.

    Args:
        ball: The ball entity
        paddle: The paddle entity
    """
    # Simple bounce off paddle - reverse vertical direction
    ball.bounce('vertical')


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response between ball and brick.

    Args:
        ball: The ball entity
        brick: The brick entity
    """
    # Destroy the brick when hit
    brick.destroy()
    
    # Reverse ball direction
    ball.bounce('both')
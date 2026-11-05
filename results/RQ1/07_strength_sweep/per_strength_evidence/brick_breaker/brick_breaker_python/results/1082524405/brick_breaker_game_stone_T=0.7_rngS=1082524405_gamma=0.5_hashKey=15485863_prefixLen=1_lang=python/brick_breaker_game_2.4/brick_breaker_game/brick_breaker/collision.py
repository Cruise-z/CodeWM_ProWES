"""
Collision detection implementation for the brick breaker game.

This module provides pure collision detection logic used by the game
to determine when objects intersect or collide with each other.
"""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(obj1: Union[Ball, Paddle, Brick], obj2: Union[Ball, Paddle, Brick]) -> bool:
    """
    Check if two game objects collide with each other.

    This function determines whether two game objects (ball, paddle, or brick)
    are currently colliding based on their rectangular bounds.

    Args:
        obj1: First game object (Ball, Paddle, or Brick)
        obj2: Second game object (Ball, Paddle, or Brick)

    Returns:
        True if the objects are colliding, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def ball_paddle_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Check for collision between ball and paddle.

    Args:
        ball: The game ball
        paddle: The game paddle

    Returns:
        True if ball and paddle are colliding, False otherwise
    """
    return check_collision(ball, paddle)


def ball_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check for collision between ball and brick.

    Args:
        ball: The game ball
        brick: The game brick

    Returns:
        True if ball and brick are colliding, False otherwise
    """
    return check_collision(ball, brick)
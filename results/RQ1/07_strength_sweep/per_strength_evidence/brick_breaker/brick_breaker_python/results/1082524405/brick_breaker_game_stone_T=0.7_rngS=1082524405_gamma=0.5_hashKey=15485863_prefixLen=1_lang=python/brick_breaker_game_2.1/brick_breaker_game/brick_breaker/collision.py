"""
Collision detection rules for the brick breaker game.

This module contains pure collision detection logic used by the game engine
to determine when game objects interact with each other.
"""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(obj1: Union[Ball, Brick, Paddle], obj2: Union[Ball, Brick, Paddle]) -> bool:
    """
    Check if two game objects collide with each other.

    Args:
        obj1: First game object (Ball, Brick, or Paddle)
        obj2: Second game object (Ball, Brick, or Paddle)

    Returns:
        True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def ball_paddle_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Check if the ball collides with the paddle.

    Args:
        ball: The game ball
        paddle: The game paddle

    Returns:
        True if ball and paddle collide, False otherwise
    """
    return check_collision(ball, paddle)


def ball_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if the ball collides with a brick.

    Args:
        ball: The game ball
        brick: The game brick

    Returns:
        True if ball and brick collide, False otherwise
    """
    return check_collision(ball, brick)
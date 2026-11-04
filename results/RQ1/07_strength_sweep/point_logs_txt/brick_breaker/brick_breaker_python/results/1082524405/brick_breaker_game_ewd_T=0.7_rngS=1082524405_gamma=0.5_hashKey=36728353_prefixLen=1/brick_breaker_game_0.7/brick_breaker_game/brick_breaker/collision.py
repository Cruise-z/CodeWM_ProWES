"""
Collision detection rules for the brick breaker game.

This module contains pure collision detection logic used by the game
to determine when objects intersect or collide.
"""

from typing import Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(obj1: Union[Ball, Paddle, Brick], obj2: Union[Ball, Paddle, Brick]) -> bool:
    """
    Check if two game objects collide with each other.

    Args:
        obj1: First game object (Ball, Paddle, or Brick)
        obj2: Second game object (Ball, Paddle, or Brick)

    Returns:
        True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def ball_paddle_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Check if the ball collides with the paddle.

    Args:
        ball: The ball object
        paddle: The paddle object

    Returns:
        True if ball and paddle collide, False otherwise
    """
    return check_collision(ball, paddle)


def ball_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if the ball collides with a brick.

    Args:
        ball: The ball object
        brick: The brick object

    Returns:
        True if ball and brick collide, False otherwise
    """
    return check_collision(ball, brick)


def paddle_wall_collision(paddle: Paddle, screen_width: int) -> bool:
    """
    Check if the paddle hits the screen walls.

    Args:
        paddle: The paddle object
        screen_width: Width of the game screen

    Returns:
        True if paddle hits the wall, False otherwise
    """
    return paddle.x <= 0 or paddle.x >= screen_width - paddle.width
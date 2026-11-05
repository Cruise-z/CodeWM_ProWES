"""
Collision detection and response rules for the brick breaker game.

This module contains pure logic functions for detecting collisions between
game entities and determining appropriate responses.
"""

import pygame
from typing import Union

from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(entity1: Union[Ball, Paddle, Brick], entity2: Union[Ball, Paddle, Brick]) -> bool:
    """
    Check if two entities collide.

    Args:
        entity1: First entity (Ball, Paddle, or Brick)
        entity2: Second entity (Ball, Paddle, or Brick)

    Returns:
        True if the entities collide, False otherwise
    """
    return entity1.rect.colliderect(entity2.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision between ball and paddle.

    Changes the ball's vertical direction when it hits the paddle.

    Args:
        ball: The ball entity
        paddle: The paddle entity
    """
    ball.bounce(vertical=True)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision between ball and brick.

    Destroys the brick and bounces the ball in the appropriate direction.

    Args:
        ball: The ball entity
        brick: The brick entity
    """
    brick.destroy()
    ball.bounce(vertical=True)
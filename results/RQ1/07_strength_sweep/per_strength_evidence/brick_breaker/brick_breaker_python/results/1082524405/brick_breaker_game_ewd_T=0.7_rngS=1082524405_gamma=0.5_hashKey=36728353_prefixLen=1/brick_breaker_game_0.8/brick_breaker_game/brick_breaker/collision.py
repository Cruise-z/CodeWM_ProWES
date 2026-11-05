"""
Collision detection and response rules for the brick breaker game.

This module contains pure collision detection logic used by the game engine
to determine when entities interact with each other.
"""

from typing import Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(entity1: Union[Ball, Paddle, Brick], entity2: Union[Ball, Paddle, Brick]) -> bool:
    """
    Check if two entities collide with each other.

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

    Args:
        ball: The ball entity
        paddle: The paddle entity
    """
    # Reverse vertical direction when ball hits paddle
    ball.bounce(vertical=True)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision between ball and brick.

    Args:
        ball: The ball entity
        brick: The brick entity
    """
    # Destroy the brick when hit
    brick.destroy()
    
    # Reverse ball direction (simple bounce)
    ball.bounce(horizontal=True, vertical=True)
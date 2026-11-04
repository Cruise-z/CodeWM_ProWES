"""
Collision detection and response rules for the brick breaker game.

This module contains pure functions for detecting collisions between game entities
and handling the appropriate responses.
"""

import pygame
from typing import Tuple, Union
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


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision between ball and paddle.

    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Reverse the vertical direction of the ball
    ball.bounce(vertical=True)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision between ball and brick.

    Args:
        ball: The ball object
        brick: The brick object
    """
    # Mark the brick as destroyed
    brick.destroy()
    
    # Reverse the vertical direction of the ball
    ball.bounce(vertical=True)
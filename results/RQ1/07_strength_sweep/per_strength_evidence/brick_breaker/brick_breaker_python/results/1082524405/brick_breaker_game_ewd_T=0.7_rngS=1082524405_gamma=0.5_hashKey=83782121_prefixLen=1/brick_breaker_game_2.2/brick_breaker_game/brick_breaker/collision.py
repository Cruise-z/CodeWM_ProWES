"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure collision rules that determine when objects
interact and how they respond to each other.
"""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, other: Union[Brick, Paddle]) -> bool:
    """
    Check if the ball collides with a brick or paddle.

    Args:
        ball: The ball object
        other: The brick or paddle object to check collision with

    Returns:
        True if collision occurs, False otherwise
    """
    return ball.rect.colliderect(other.rect)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle the collision response between ball and brick.

    Args:
        ball: The ball object
        brick: The brick object
    """
    # Mark brick as destroyed
    brick.destroy()
    
    # Reverse ball's vertical direction
    ball.bounce('vertical')


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle the collision response between ball and paddle.

    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Reverse ball's vertical direction
    ball.bounce('vertical')
"""
Collision detection rules for the Brick Breaker game.

This module contains pure collision detection functions that determine
whether game entities have collided and how to respond to those collisions.
"""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, other: Union[Brick, Paddle]) -> bool:
    """
    Check if the ball collides with a brick or paddle.

    Args:
        ball: The ball object to check collision for
        other: The brick or paddle object to check collision against

    Returns:
        True if collision occurred, False otherwise
    """
    return ball.rect.colliderect(other.rect)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle the collision response between ball and brick.

    Args:
        ball: The ball object
        brick: The brick object that was hit
    """
    # Mark brick as destroyed
    brick.destroy()
    
    # Bounce the ball vertically
    ball.bounce('vertical')


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle the collision response between ball and paddle.

    Args:
        ball: The ball object
        paddle: The paddle object that was hit
    """
    # Bounce the ball vertically
    ball.bounce('vertical')
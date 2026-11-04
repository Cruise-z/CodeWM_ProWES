"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure logic functions for detecting collisions
between game entities and determining appropriate responses.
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


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle the collision response when the ball hits a brick.

    Args:
        ball: The ball object involved in collision
        brick: The brick object involved in collision
    """
    if not brick.destroyed:
        brick.destroy()
        # Reverse vertical direction on brick collision
        ball.bounce('vertical')


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle the collision response when the ball hits the paddle.

    Args:
        ball: The ball object involved in collision
        paddle: The paddle object involved in collision
    """
    # Reverse vertical direction on paddle collision
    ball.bounce('vertical')
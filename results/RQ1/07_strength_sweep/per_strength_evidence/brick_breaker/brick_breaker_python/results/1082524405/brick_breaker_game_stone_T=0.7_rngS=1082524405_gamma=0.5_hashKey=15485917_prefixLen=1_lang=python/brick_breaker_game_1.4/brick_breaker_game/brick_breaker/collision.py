"""
Collision detection and response rules for the brick breaker game.

This module contains pure collision rules used by the game engine
to determine interactions between game entities.
"""

from typing import Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Check if the ball collides with the paddle.

    Args:
        ball: The ball object to check collision for
        paddle: The paddle object to check collision against

    Returns:
        True if collision occurs, False otherwise
    """
    return ball.rect.colliderect(paddle.rect)


def check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if the ball collides with a brick.

    Args:
        ball: The ball object to check collision for
        brick: The brick object to check collision against

    Returns:
        True if collision occurs, False otherwise
    """
    return ball.rect.colliderect(brick.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle the collision response when ball hits the paddle.

    Args:
        ball: The ball object involved in collision
        paddle: The paddle object involved in collision
    """
    # Bounce vertically when hitting the paddle
    ball.bounce(vertical=True)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle the collision response when ball hits a brick.

    Args:
        ball: The ball object involved in collision
        brick: The brick object involved in collision
    """
    # Destroy the brick
    brick.destroy()
    
    # Bounce the ball (simple bounce in both directions)
    ball.bounce(horizontal=True, vertical=True)
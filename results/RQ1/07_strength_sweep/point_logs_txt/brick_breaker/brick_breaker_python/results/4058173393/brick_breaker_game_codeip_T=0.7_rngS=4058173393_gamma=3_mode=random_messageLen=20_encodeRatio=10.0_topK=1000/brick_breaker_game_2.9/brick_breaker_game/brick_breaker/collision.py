"""Collision detection and response module for the Brick Breaker game."""

from typing import Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, paddle: Paddle) -> bool:
    """Check if the ball collides with the paddle.

    Args:
        ball: The ball object.
        paddle: The paddle object.

    Returns:
        bool: True if collision occurs, False otherwise.
    """
    return ball.rect.colliderect(paddle.rect)


def check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """Check if the ball collides with a brick.

    Args:
        ball: The ball object.
        brick: The brick object.

    Returns:
        bool: True if collision occurs, False otherwise.
    """
    return ball.rect.colliderect(brick.rect) and not brick.destroyed


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """Handle collision response between ball and paddle.

    Args:
        ball: The ball object.
        paddle: The paddle object.
    """
    # Reverse vertical direction on paddle hit
    ball.bounce(vertical=True)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """Handle collision response between ball and brick.

    Args:
        ball: The ball object.
        brick: The brick object.
    """
    # Reverse vertical direction on brick hit
    ball.bounce(vertical=True)
    # Destroy the brick
    brick.destroy()
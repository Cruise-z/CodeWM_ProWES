"""Collision detection and response logic for the Brick Breaker game."""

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
        True if there is a collision, False otherwise.
    """
    return ball.rect.colliderect(paddle.rect)


def check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """Check if the ball collides with a brick.

    Args:
        ball: The ball object.
        brick: The brick object.

    Returns:
        True if there is a collision, False otherwise.
    """
    if brick.is_destroyed():
        return False
    return ball.rect.colliderect(brick.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """Handle the collision response between the ball and the paddle.

    Args:
        ball: The ball object.
        paddle: The paddle object.
    """
    # Simple bounce off the paddle
    ball.bounce(vertical=True)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """Handle the collision response between the ball and a brick.

    Args:
        ball: The ball object.
        brick: The brick object.
    """
    # Destroy the brick
    brick.destroy()
    
    # Bounce the ball (simple vertical bounce)
    ball.bounce(vertical=True)
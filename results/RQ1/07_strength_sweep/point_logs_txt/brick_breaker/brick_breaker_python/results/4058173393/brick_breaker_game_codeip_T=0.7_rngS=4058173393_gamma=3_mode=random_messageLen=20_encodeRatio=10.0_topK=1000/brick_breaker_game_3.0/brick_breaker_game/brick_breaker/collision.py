"""Collision detection and response logic for the Brick Breaker game."""

from typing import Tuple
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick


def check_collision(ball: Ball, paddle: Paddle) -> bool:
    """Check if the ball collides with the paddle.

    Args:
        ball: The ball object
        paddle: The paddle object

    Returns:
        True if collision occurs, False otherwise
    """
    return ball.rect.colliderect(paddle.rect)


def check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """Check if the ball collides with a brick.

    Args:
        ball: The ball object
        brick: The brick object

    Returns:
        True if collision occurs, False otherwise
    """
    return ball.rect.colliderect(brick.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """Handle collision response between ball and paddle.

    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Simple vertical bounce when hitting the paddle
    ball.bounce(vertical=True)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """Handle collision response between ball and brick.

    Args:
        ball: The ball object
        brick: The brick object
    """
    # For simplicity, just bounce the ball vertically
    # In a more complex version, you might want to check which side was hit
    ball.bounce(vertical=True)
    brick.destroy()
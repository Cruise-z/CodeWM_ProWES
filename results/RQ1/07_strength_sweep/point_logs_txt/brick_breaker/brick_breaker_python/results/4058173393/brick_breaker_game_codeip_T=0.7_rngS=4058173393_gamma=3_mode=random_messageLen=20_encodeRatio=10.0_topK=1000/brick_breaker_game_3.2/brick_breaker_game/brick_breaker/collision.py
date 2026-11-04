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
    return ball.rect.colliderect(brick.rect) and not brick.is_destroyed()


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """Handle the collision response between ball and paddle.

    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Simple bounce off the paddle
    ball.bounce(vertical=True)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """Handle the collision response between ball and brick.

    Args:
        ball: The ball object
        brick: The brick object
    """
    # Destroy the brick
    brick.destroy()
    
    # Bounce the ball (simple bounce)
    ball.bounce(vertical=True)
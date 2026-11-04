"""Collision detection and response rules for the Brick Breaker game."""

from typing import Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, other: object) -> bool:
    """Check if the ball collides with another object.

    Args:
        ball: The ball object.
        other: The other object (paddle or brick).

    Returns:
        True if there is a collision, False otherwise.
    """
    if isinstance(other, Paddle):
        return ball.rect.colliderect(other.rect)
    elif isinstance(other, Brick):
        return ball.rect.colliderect(other.rect) and not other.destroyed
    return False


def handle_ball_collision(ball: Ball, other: object) -> None:
    """Handle collision response for the ball.

    Args:
        ball: The ball object.
        other: The object the ball collided with (paddle or brick).
    """
    if isinstance(other, Paddle):
        # Simple vertical bounce off the paddle
        ball.bounce(vertical=True)
    elif isinstance(other, Brick):
        if not other.destroyed:
            # Bounce off the brick and destroy it
            ball.bounce(vertical=True)
            other.destroy()
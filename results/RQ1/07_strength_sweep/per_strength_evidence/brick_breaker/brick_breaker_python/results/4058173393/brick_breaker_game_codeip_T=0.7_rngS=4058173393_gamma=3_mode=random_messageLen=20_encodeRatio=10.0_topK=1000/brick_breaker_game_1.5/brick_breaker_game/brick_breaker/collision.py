"""Collision detection and response logic for the brick breaker game."""

from typing import Tuple
from .ball import Ball
from .brick import Brick


def check_collision(ball: Ball, brick: Brick) -> bool:
    """Check if the ball collides with a brick.

    Args:
        ball: The ball object to check collision for.
        brick: The brick object to check collision with.

    Returns:
        True if the ball and brick collide, False otherwise.
    """
    if brick.destroyed:
        return False
    return ball.rect.colliderect(brick.rect)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """Handle the collision response between ball and brick.

    This function updates the ball's direction based on which side of the brick was hit,
    and marks the brick as destroyed.

    Args:
        ball: The ball object involved in the collision.
        brick: The brick object involved in the collision.
    """
    # Mark brick as destroyed
    brick.destroy()
    
    # Simple collision response - bounce in both directions
    # In a more complex implementation, this could be smarter
    # about which side was hit and adjust accordingly
    ball.bounce(horizontal=True, vertical=True)
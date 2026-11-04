"""Collision detection and response rules for the brick breaker game."""

from typing import Union
from .ball import Ball
from .brick import Brick


def check_collision(ball: Ball, brick: Brick) -> bool:
    """Check if the ball collides with a brick.

    Args:
        ball: The ball object to check collision for.
        brick: The brick object to check collision with.

    Returns:
        True if there is a collision, False otherwise.
    """
    if brick.destroyed:
        return False
    
    return ball.rect.colliderect(brick.rect)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """Handle the collision response between ball and brick.

    This function updates the ball's direction and marks the brick as destroyed.

    Args:
        ball: The ball involved in the collision.
        brick: The brick involved in the collision.
    """
    # Mark the brick as destroyed
    brick.destroy()
    
    # Simple bounce logic - reverse both directions
    ball.bounce(horizontal=True, vertical=True)
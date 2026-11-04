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
        True if there is a collision, False otherwise.
    """
    if brick.destroyed:
        return False
    
    return ball.rect.colliderect(brick.rect)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """Handle the collision response between ball and brick.

    This function modifies the ball's direction based on which side of the
    brick was hit.

    Args:
        ball: The ball object involved in the collision.
        brick: The brick object involved in the collision.
    """
    if brick.destroyed:
        return
    
    # Get the rectangles for easier calculations
    ball_rect = ball.rect
    brick_rect = brick.rect
    
    # Calculate the overlap on each axis
    dx = ball_rect.centerx - brick_rect.centerx
    dy = ball_rect.centery - brick_rect.centery
    
    # Determine which side was hit based on the overlap
    if abs(dx) > abs(dy):
        # Horizontal collision (left or right side)
        ball.bounce(horizontal=True)
    else:
        # Vertical collision (top or bottom side)
        ball.bounce(vertical=True)
    
    # Destroy the brick after collision
    brick.destroy()
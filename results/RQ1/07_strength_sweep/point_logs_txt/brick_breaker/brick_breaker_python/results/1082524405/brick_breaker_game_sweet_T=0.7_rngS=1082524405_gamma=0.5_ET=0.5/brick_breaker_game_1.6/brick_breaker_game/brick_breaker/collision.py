"""
Collision detection rules for the Brick Breaker game.

This module contains pure collision detection functions that determine
whether game entities intersect and how they should respond.
"""

from typing import Union
from .ball import Ball
from .brick import Brick


def check_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if the ball collides with a brick.

    Args:
        ball: The ball object to check collision for
        brick: The brick object to check collision against

    Returns:
        True if the ball and brick intersect, False otherwise
    """
    if brick.destroyed:
        return False
    
    return ball.rect.colliderect(brick.rect)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle the collision response between ball and brick.

    This function updates the ball's direction based on which side of the
    brick was hit, and marks the brick as destroyed.

    Args:
        ball: The ball object involved in collision
        brick: The brick object involved in collision
    """
    if brick.destroyed:
        return
    
    # Get the rectangles for collision calculations
    ball_rect = ball.rect
    brick_rect = brick.rect
    
    # Calculate overlap on both axes
    dx = ball_rect.centerx - brick_rect.centerx
    dy = ball_rect.centery - brick_rect.centery
    
    # Determine which side was hit based on the overlap
    if abs(dx) > abs(dy):
        # Horizontal collision (left or right side)
        ball.bounce('horizontal')
    else:
        # Vertical collision (top or bottom side)
        ball.bounce('vertical')
    
    # Destroy the brick after collision
    brick.destroy()
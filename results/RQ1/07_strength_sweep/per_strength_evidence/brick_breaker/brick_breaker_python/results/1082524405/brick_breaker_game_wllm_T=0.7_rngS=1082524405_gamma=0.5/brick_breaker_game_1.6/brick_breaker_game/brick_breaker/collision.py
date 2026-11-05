"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure logic functions for detecting collisions
between game entities and determining appropriate responses.
"""

from typing import Union
from .ball import Ball
from .brick import Brick


def check_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if the ball collides with a brick.

    Args:
        ball: The ball object to check collision for
        brick: The brick object to check collision with

    Returns:
        True if there is a collision, False otherwise
    """
    if brick.destroyed:
        return False
    
    return ball.rect.colliderect(brick.rect)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle the collision response between ball and brick.

    This function updates the ball's direction based on how it hit the brick
    and marks the brick as destroyed.

    Args:
        ball: The ball object involved in collision
        brick: The brick object involved in collision
    """
    if brick.destroyed:
        return
        
    # Mark brick as destroyed
    brick.destroy()
    
    # Simple collision response - bounce vertically
    # In a more complex implementation, this could be smarter
    # about how the ball bounces based on where it hit the brick
    ball.bounce('vertical')
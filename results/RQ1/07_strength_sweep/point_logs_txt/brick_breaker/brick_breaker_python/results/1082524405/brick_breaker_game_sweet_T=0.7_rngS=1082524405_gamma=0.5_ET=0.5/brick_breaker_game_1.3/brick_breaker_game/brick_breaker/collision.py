"""
Collision detection rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between
game entities such as ball and bricks.
"""

from .ball import Ball
from .brick import Brick


def check_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if the ball collides with the brick.
    
    Args:
        ball: The ball object to check collision for
        brick: The brick object to check collision with
        
    Returns:
        True if the ball and brick are colliding, False otherwise
    """
    # Check if the ball's bounding box intersects with the brick's bounding box
    return (ball.x < brick.x + brick.width and
            ball.x + 10 > brick.x and  # Assuming ball width is 10
            ball.y < brick.y + brick.height and
            ball.y + 10 > brick.y)     # Assuming ball height is 10
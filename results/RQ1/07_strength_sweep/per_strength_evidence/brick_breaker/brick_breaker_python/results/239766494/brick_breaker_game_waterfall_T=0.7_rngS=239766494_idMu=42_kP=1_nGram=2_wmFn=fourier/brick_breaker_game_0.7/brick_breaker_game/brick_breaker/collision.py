"""Collision detection and response rules for the brick breaker game."""

from typing import Tuple
from brick_breaker.ball import Ball
from brick_breaker.brick import Brick


def check_collision(ball: Ball, brick: Brick) -> bool:
    """Check if the ball collides with the brick.
    
    Args:
        ball: The ball object to check collision for.
        brick: The brick object to check collision with.
        
    Returns:
        True if there is a collision, False otherwise.
    """
    # Check if ball's x-coordinate is within brick's x-range
    if ball.x + 5 >= brick.x and ball.x <= brick.x + brick.width:
        # Check if ball's y-coordinate is within brick's y-range
        if ball.y + 5 >= brick.y and ball.y <= brick.y + brick.height:
            return True
    return False
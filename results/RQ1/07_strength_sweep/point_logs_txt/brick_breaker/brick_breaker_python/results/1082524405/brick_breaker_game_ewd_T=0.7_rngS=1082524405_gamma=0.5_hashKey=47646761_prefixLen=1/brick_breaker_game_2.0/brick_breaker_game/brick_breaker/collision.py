"""
Collision detection rules for the Brick Breaker game.

This module contains pure collision detection functions used to determine
when game entities intersect with each other.
"""

from typing import Tuple
from .ball import Ball
from .brick import Brick


def check_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if a ball collides with a brick.
    
    This function determines whether the ball's bounding circle intersects
    with the brick's bounding rectangle.
    
    Args:
        ball: The ball object to check collision for
        brick: The brick object to check collision against
        
    Returns:
        True if collision occurs, False otherwise
    """
    # Get ball bounds (circle bounding box)
    ball_left = ball.x - ball.radius
    ball_right = ball.x + ball.radius
    ball_top = ball.y - ball.radius
    ball_bottom = ball.y + ball.radius
    
    # Get brick bounds
    brick_left, brick_top, brick_right, brick_bottom = brick.get_bounds()
    
    # Check if rectangles overlap
    if (ball_left < brick_right and
        ball_right > brick_left and
        ball_top < brick_bottom and
        ball_bottom > brick_top):
        
        # Calculate closest point on brick to ball center
        closest_x = max(brick_left, min(ball.x, brick_right))
        closest_y = max(brick_top, min(ball.y, brick_bottom))
        
        # Calculate distance between ball center and closest point
        distance_x = ball.x - closest_x
        distance_y = ball.y - closest_y
        
        # Check if distance is less than ball radius
        return (distance_x ** 2 + distance_y ** 2) <= (ball.radius ** 2)
    
    return False
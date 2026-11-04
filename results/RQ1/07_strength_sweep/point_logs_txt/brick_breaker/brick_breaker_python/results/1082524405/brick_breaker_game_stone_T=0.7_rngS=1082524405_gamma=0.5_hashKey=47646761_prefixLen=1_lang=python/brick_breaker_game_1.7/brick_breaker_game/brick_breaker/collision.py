"""
Collision detection rules for the Brick Breaker game.

This module contains pure logic functions for detecting collisions
between game entities such as ball and bricks.
"""

from typing import Union
from .ball import Ball
from .brick import Brick


def check_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if a ball collides with a brick.
    
    This function determines whether the ball and brick overlap
    by checking their bounding boxes and considering the ball's radius.
    
    Args:
        ball: The ball object to check collision for
        brick: The brick object to check collision with
        
    Returns:
        bool: True if collision occurs, False otherwise
    """
    # Calculate the closest point on the brick to the ball's center
    closest_x = max(brick.x, min(ball.x, brick.x + brick.width))
    closest_y = max(brick.y, min(ball.y, brick.y + brick.height))
    
    # Calculate the distance between the ball's center and this closest point
    distance_x = ball.x - closest_x
    distance_y = ball.y - closest_y
    
    # Check if the distance is less than the ball's radius
    distance_squared = (distance_x ** 2) + (distance_y ** 2)
    radius_squared = ball.radius ** 2
    
    return distance_squared < radius_squared
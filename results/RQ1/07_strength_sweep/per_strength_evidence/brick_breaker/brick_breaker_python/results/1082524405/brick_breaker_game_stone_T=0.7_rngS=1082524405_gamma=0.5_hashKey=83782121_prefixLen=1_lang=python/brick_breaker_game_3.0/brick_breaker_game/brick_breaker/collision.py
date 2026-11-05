"""
Collision detection rules for the Brick Breaker game.

This module contains pure collision detection functions that determine
whether two game objects are colliding.
"""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, other: Union[Brick, Paddle]) -> bool:
    """
    Check if a ball collides with a brick or paddle.
    
    This function implements simple circle-rectangle collision detection
    for the ball against rectangular game objects.
    
    Args:
        ball (Ball): The ball object to check collision for.
        other (Union[Brick, Paddle]): The brick or paddle object to check collision with.
        
    Returns:
        bool: True if the ball collides with the other object, False otherwise.
    """
    # Get the bounds of the other object
    left, top, right, bottom = other.get_bounds()
    
    # Find the closest point on the rectangle to the ball
    closest_x = max(left, min(ball.x, right))
    closest_y = max(top, min(ball.y, bottom))
    
    # Calculate the distance between the ball's center and this closest point
    distance_x = ball.x - closest_x
    distance_y = ball.y - closest_y
    
    # If the distance is less than the ball's radius, they are colliding
    distance_squared = (distance_x ** 2) + (distance_y ** 2)
    return distance_squared < (ball.radius ** 2)
"""
Collision detection rules for the Brick Breaker game.

This module provides pure collision detection functions used by the game logic.
"""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, other: Union[Brick, Paddle]) -> bool:
    """
    Check if the ball collides with a brick or paddle.
    
    This function implements simple circle-rectangle collision detection.
    It determines if the ball (represented as a circle) intersects with
    the rectangular bounds of a brick or paddle.
    
    Args:
        ball (Ball): The ball object to check collision for.
        other (Union[Brick, Paddle]): The brick or paddle to check collision against.
        
    Returns:
        bool: True if there is a collision, False otherwise.
    """
    # Get the bounds of the other object
    left, top, right, bottom = other.get_bounds()
    
    # Find the closest point on the rectangle to the center of the ball
    closest_x = max(left, min(ball.x, right))
    closest_y = max(top, min(ball.y, bottom))
    
    # Calculate the distance between the ball's center and this closest point
    distance_x = ball.x - closest_x
    distance_y = ball.y - closest_y
    
    # If the distance is less than the ball's radius, there's a collision
    return (distance_x ** 2 + distance_y ** 2) <= (ball.radius ** 2)
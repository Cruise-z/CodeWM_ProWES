"""
Collision detection rules for the brick breaker game.

This module implements the core collision detection logic used by the game,
including ball-paddle collisions and ball-brick collisions.
"""

from typing import Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, other: Union[Paddle, Brick]) -> bool:
    """
    Check if a ball collides with another object (paddle or brick).
    
    This function determines whether the ball has collided with the given
    paddle or brick by checking their bounding boxes.
    
    Args:
        ball: The ball object to check collision for
        other: The paddle or brick object to check collision against
        
    Returns:
        True if there is a collision, False otherwise
    """
    # Check if the ball's center is within the other object's bounds
    # For paddle or brick, we consider a collision if the ball touches
    # any side of the object
    
    # Calculate the closest point on the rectangle to the ball's center
    closest_x = max(other.x, min(ball.x, other.x + other.width))
    closest_y = max(other.y, min(ball.y, other.y + other.height))
    
    # Calculate the distance between the ball's center and this closest point
    distance_x = ball.x - closest_x
    distance_y = ball.y - closest_y
    
    # If the distance is less than the ball's radius, there's a collision
    return (distance_x ** 2 + distance_y ** 2) < (ball.radius ** 2)
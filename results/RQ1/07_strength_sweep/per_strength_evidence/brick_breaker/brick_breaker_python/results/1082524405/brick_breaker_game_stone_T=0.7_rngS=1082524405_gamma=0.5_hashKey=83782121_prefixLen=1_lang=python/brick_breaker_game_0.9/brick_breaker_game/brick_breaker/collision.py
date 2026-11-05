"""
Collision detection rules for the Brick Breaker game.

This module contains pure collision detection functions that determine
whether two game objects are colliding and how to respond to those collisions.
"""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, other: Union[Brick, Paddle]) -> bool:
    """
    Check if a ball collides with a brick or paddle.
    
    This function implements axis-aligned bounding box (AABB) collision
    detection between the ball and the other object.
    
    Args:
        ball (Ball): The ball object to check collision for.
        other (Union[Brick, Paddle]): The brick or paddle to check collision with.
        
    Returns:
        bool: True if there is a collision, False otherwise.
    """
    # Calculate the closest point on the rectangle to the circle
    closest_x = max(other.x, min(ball.x, other.x + other.width))
    closest_y = max(other.y, min(ball.y, other.y + other.height))
    
    # Calculate the distance between the circle's center and this closest point
    distance_x = ball.x - closest_x
    distance_y = ball.y - closest_y
    
    # If the distance is less than the ball's radius, there's a collision
    distance_squared = (distance_x ** 2) + (distance_y ** 2)
    return distance_squared < (ball.radius ** 2)


def handle_ball_collision(ball: Ball, other: Union[Brick, Paddle]) -> str:
    """
    Determine the bounce direction when a ball collides with an object.
    
    This function calculates the appropriate bounce direction based on
    where the ball hits the object.
    
    Args:
        ball (Ball): The ball that collided.
        other (Union[Brick, Paddle]): The object the ball collided with.
        
    Returns:
        str: The direction of the bounce ('horizontal', 'vertical', or 'both').
    """
    # Calculate the relative position of the ball to the object
    relative_x = ball.x - other.x
    relative_y = ball.y - other.y
    
    # Calculate the relative position within the object
    rel_x = relative_x / other.width
    rel_y = relative_y / other.height
    
    # Determine collision side based on relative position
    # If the ball hits the sides, bounce horizontally
    if rel_x <= 0 or rel_x >= 1:
        return 'horizontal'
    # If the ball hits the top or bottom, bounce vertically
    elif rel_y <= 0 or rel_y >= 1:
        return 'vertical'
    # Otherwise, it's a corner collision - bounce in both directions
    else:
        return 'both'
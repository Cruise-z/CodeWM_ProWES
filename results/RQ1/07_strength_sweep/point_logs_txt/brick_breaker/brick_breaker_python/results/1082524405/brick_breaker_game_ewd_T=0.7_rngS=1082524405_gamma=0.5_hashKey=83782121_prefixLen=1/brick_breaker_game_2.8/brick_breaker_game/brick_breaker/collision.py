"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure collision rules that determine when objects
interact and how they should respond to each other.
"""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, other: Union[Brick, Paddle]) -> bool:
    """
    Check if a ball collides with a brick or paddle.

    Args:
        ball: The ball object to check collision for
        other: The brick or paddle object to check collision against

    Returns:
        True if collision occurs, False otherwise
    """
    # Calculate the closest point on the rectangle to the circle
    closest_x = max(other.x, min(ball.x, other.x + other.width))
    closest_y = max(other.y, min(ball.y, other.y + other.height))

    # Calculate the distance between the circle's center and this closest point
    distance_x = ball.x - closest_x
    distance_y = ball.y - closest_y

    # If the distance is less than the circle's radius, an intersection occurs
    distance_squared = (distance_x ** 2) + (distance_y ** 2)
    return distance_squared < (ball.radius ** 2)


def resolve_collision(ball: Ball, other: Union[Brick, Paddle]) -> None:
    """
    Resolve the collision response between ball and another object.

    Args:
        ball: The ball object involved in the collision
        other: The brick or paddle object involved in the collision
    """
    # Simple collision response - reverse the appropriate velocity component
    # For simplicity, we'll just bounce off the first side that was hit
    # In a more complex implementation, this could be smarter about which sides
    # to bounce off of based on relative velocities and positions
    
    # Determine collision side (simplified approach)
    # Calculate centers
    ball_center_x = ball.x
    ball_center_y = ball.y
    other_center_x = other.x + other.width / 2
    other_center_y = other.y + other.height / 2
    
    # Calculate relative positions
    dx = ball_center_x - other_center_x
    dy = ball_center_y - other_center_y
    
    # Determine which axis had the smaller overlap
    # This gives us a simple way to determine which side was hit
    abs_dx = abs(dx)
    abs_dy = abs(dy)
    
    if abs_dx > abs_dy:
        # Horizontal collision (left/right)
        ball.bounce('horizontal')
    else:
        # Vertical collision (top/bottom)
        ball.bounce('vertical')
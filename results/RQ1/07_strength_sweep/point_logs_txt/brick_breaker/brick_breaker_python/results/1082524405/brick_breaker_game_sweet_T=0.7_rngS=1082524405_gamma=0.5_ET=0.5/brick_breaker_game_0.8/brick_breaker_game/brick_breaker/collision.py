"""
Collision detection and response for the Brick Breaker game.

This module provides functions for detecting collisions between game entities
and determining appropriate responses.
"""

from typing import Tuple, Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, other: Union[Paddle, Brick]) -> bool:
    """
    Check if the ball collides with a paddle or brick.

    Args:
        ball: The ball object to check collision for
        other: The paddle or brick to check collision against

    Returns:
        True if there is a collision, False otherwise
    """
    # Get ball bounds
    ball_x, ball_y = ball.get_position()
    ball_radius = ball.radius
    
    # Get other object bounds
    other_x, other_y, other_width, other_height = other.get_bounds()
    
    # Calculate closest point on the rectangle to the circle
    closest_x = max(other_x, min(ball_x, other_x + other_width))
    closest_y = max(other_y, min(ball_y, other_y + other_height))
    
    # Calculate distance between circle center and closest point
    distance_x = ball_x - closest_x
    distance_y = ball_y - closest_y
    
    # Check if distance is less than radius (collision)
    distance_squared = (distance_x ** 2) + (distance_y ** 2)
    return distance_squared < (ball_radius ** 2)


def handle_ball_collision(ball: Ball, other: Union[Paddle, Brick]) -> None:
    """
    Handle collision response for the ball with a paddle or brick.

    Args:
        ball: The ball object that collided
        other: The paddle or brick that was collided with
    """
    # Get ball bounds
    ball_x, ball_y = ball.get_position()
    ball_radius = ball.radius
    
    # Get other object bounds
    other_x, other_y, other_width, other_height = other.get_bounds()
    
    # Determine which side of the object was hit
    # Calculate center positions
    ball_center_x = ball_x
    ball_center_y = ball_y
    other_center_x = other_x + other_width / 2
    other_center_y = other_y + other_height / 2
    
    # Calculate relative positions
    rel_x = ball_center_x - other_center_x
    rel_y = ball_center_y - other_center_y
    
    # Calculate half sizes
    half_width = other_width / 2
    half_height = other_height / 2
    
    # Determine collision side based on relative positions
    if abs(rel_x) > abs(rel_y):
        # Collision on left or right side
        if rel_x > 0:
            # Hit from left
            ball.bounce(horizontal=True)
        else:
            # Hit from right
            ball.bounce(horizontal=True)
    else:
        # Collision on top or bottom side
        if rel_y > 0:
            # Hit from top
            ball.bounce(vertical=True)
        else:
            # Hit from bottom
            ball.bounce(vertical=True)
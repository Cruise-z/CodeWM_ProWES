"""
Collision detection and response for the Brick Breaker game.

This module provides functions for detecting collisions between
game entities and determining appropriate responses.
"""

from typing import Union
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
        True if collision occurs, False otherwise
    """
    # Check if the ball's bounding box intersects with the other object's bounding box
    return (ball.x < other.x + other.width and
            ball.x + 10 > other.x and  # Assuming ball width is 10
            ball.y < other.y + other.height and
            ball.y + 10 > other.y)  # Assuming ball height is 10


def handle_ball_collision(ball: Ball, other: Union[Paddle, Brick]) -> None:
    """
    Handle collision response for the ball with a paddle or brick.

    Args:
        ball: The ball object involved in the collision
        other: The paddle or brick involved in the collision
    """
    # Simple collision response - bounce off the collided object
    # Determine which side of the object was hit based on relative positions
    # For simplicity, we'll just reverse the ball's direction
    
    # Calculate centers for easier comparison
    ball_center_x = ball.x + 5  # Half of ball width (assuming 10px width)
    ball_center_y = ball.y + 5  # Half of ball height (assuming 10px height)
    
    other_center_x = other.x + other.width / 2
    other_center_y = other.y + other.height / 2
    
    # Calculate differences
    diff_x = ball_center_x - other_center_x
    diff_y = ball_center_y - other_center_y
    
    # Determine which axis to bounce based on which difference is larger
    if abs(diff_x) > abs(diff_y):
        # Horizontal collision
        ball.bounce(horizontal=True)
    else:
        # Vertical collision
        ball.bounce(vertical=True)
"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between game
entities and determining appropriate responses.
"""

from typing import Tuple, Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, other: Union[Paddle, Brick]) -> bool:
    """
    Check if the ball collides with another object (paddle or brick).
    
    Args:
        ball: The ball object to check collision for
        other: The paddle or brick object to check collision against
        
    Returns:
        True if the ball collides with the other object, False otherwise
    """
    # Get the bounding rectangles for both objects
    ball_rect = (ball.x, ball.y, 10, 10)  # Assuming ball size is 10x10
    other_rect = other.get_rect()
    
    # Simple rectangle collision detection
    return (
        ball_rect[0] < other_rect[0] + other_rect[2] and
        ball_rect[0] + ball_rect[2] > other_rect[0] and
        ball_rect[1] < other_rect[1] + other_rect[3] and
        ball_rect[1] + ball_rect[3] > other_rect[1]
    )


def handle_ball_collision(ball: Ball, other: Union[Paddle, Brick]) -> None:
    """
    Handle collision response for the ball with another object.
    
    Args:
        ball: The ball object that collided
        other: The paddle or brick object that was collided with
    """
    # For simplicity, we'll just bounce the ball vertically when hitting a paddle
    # and horizontally when hitting a brick (this could be more sophisticated)
    
    # Get the bounding rectangles for both objects
    ball_rect = (ball.x, ball.y, 10, 10)  # Assuming ball size is 10x10
    other_rect = other.get_rect()
    
    # Calculate overlap on each axis
    left_overlap = ball_rect[0] + ball_rect[2] - other_rect[0]
    right_overlap = other_rect[0] + other_rect[2] - ball_rect[0]
    top_overlap = ball_rect[1] + ball_rect[3] - other_rect[1]
    bottom_overlap = other_rect[1] + other_rect[3] - ball_rect[1]
    
    # Find minimum overlap to determine collision side
    min_horizontal = min(left_overlap, right_overlap)
    min_vertical = min(top_overlap, bottom_overlap)
    
    # Determine collision side and bounce accordingly
    if min_horizontal < min_vertical:
        # Horizontal collision (left or right)
        if left_overlap < right_overlap:
            # Collision on the left side of the object
            ball.bounce(horizontal=True)
        else:
            # Collision on the right side of the object
            ball.bounce(horizontal=True)
    else:
        # Vertical collision (top or bottom)
        if top_overlap < bottom_overlap:
            # Collision on the top side of the object
            ball.bounce(vertical=True)
        else:
            # Collision on the bottom side of the object
            ball.bounce(vertical=True)
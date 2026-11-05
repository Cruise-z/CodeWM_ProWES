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
        True if collision occurs, False otherwise
    """
    # Get ball bounds
    ball_left = ball.x - ball.radius
    ball_right = ball.x + ball.radius
    ball_top = ball.y - ball.radius
    ball_bottom = ball.y + ball.radius

    # Get other object bounds
    other_left, other_top, other_right, other_bottom = other.get_bounds()

    # Check if rectangles overlap
    return (
        ball_left < other_right and
        ball_right > other_left and
        ball_top < other_bottom and
        ball_bottom > other_top
    )


def handle_ball_collision(ball: Ball, other: Union[Paddle, Brick]) -> None:
    """
    Handle collision response for the ball with a paddle or brick.

    Args:
        ball: The ball object that collided
        other: The paddle or brick that was collided with
    """
    # Get ball bounds
    ball_left = ball.x - ball.radius
    ball_right = ball.x + ball.radius
    ball_top = ball.y - ball.radius
    ball_bottom = ball.y + ball.radius

    # Get other object bounds
    other_left, other_top, other_right, other_bottom = other.get_bounds()

    # Calculate collision sides
    left_collision = abs(ball_right - other_left)
    right_collision = abs(ball_left - other_right)
    top_collision = abs(ball_bottom - other_top)
    bottom_collision = abs(ball_top - other_bottom)

    # Find minimum collision side
    min_collision = min(left_collision, right_collision, top_collision, bottom_collision)

    # Determine bounce direction based on minimum collision side
    if min_collision == left_collision or min_collision == right_collision:
        ball.bounce(horizontal=True)
    elif min_collision == top_collision or min_collision == bottom_collision:
        ball.bounce(vertical=True)
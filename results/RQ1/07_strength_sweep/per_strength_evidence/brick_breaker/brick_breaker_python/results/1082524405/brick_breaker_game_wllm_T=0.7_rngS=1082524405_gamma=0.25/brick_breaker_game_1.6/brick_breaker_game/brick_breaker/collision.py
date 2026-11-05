"""
Collision detection rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between
game entities and determining appropriate responses.
"""

from typing import Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, paddle_or_brick) -> bool:
    """
    Check if the ball collides with a paddle or brick.

    Args:
        ball: The ball object
        paddle_or_brick: The paddle or brick to check collision against

    Returns:
        True if collision occurs, False otherwise
    """
    # Get ball bounds
    ball_left = ball.x - ball.radius
    ball_right = ball.x + ball.radius
    ball_top = ball.y - ball.radius
    ball_bottom = ball.y + ball.radius

    # Get object bounds
    if isinstance(paddle_or_brick, Paddle):
        obj_left, obj_top, obj_right, obj_bottom = paddle_or_brick.get_bounds()
    elif isinstance(paddle_or_brick, Brick):
        obj_left, obj_top, obj_right, obj_bottom = paddle_or_brick.get_bounds()
    else:
        raise TypeError("paddle_or_brick must be either Paddle or Brick")

    # Check for collision
    return (
        ball_left < obj_right and
        ball_right > obj_left and
        ball_top < obj_bottom and
        ball_bottom > obj_top
    )


def handle_ball_collision(ball: Ball, paddle_or_brick) -> None:
    """
    Handle the collision response for the ball.

    Args:
        ball: The ball object
        paddle_or_brick: The paddle or brick that was hit
    """
    # Simple vertical bounce
    ball.dy = -ball.dy
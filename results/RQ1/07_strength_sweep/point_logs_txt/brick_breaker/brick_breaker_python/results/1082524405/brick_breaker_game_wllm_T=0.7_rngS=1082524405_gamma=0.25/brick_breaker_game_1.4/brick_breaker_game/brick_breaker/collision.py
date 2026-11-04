"""
Collision detection rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between
game entities and handling collision responses.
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
    # Get bounds of the ball (considering its radius)
    ball_left = ball.x - ball.radius
    ball_right = ball.x + ball.radius
    ball_top = ball.y - ball.radius
    ball_bottom = ball.y + ball.radius

    # Get bounds of the paddle or brick
    if isinstance(paddle_or_brick, Paddle):
        paddle_left, paddle_top, paddle_right, paddle_bottom = paddle_or_brick.get_bounds()
    elif isinstance(paddle_or_brick, Brick):
        paddle_left, paddle_top, paddle_right, paddle_bottom = paddle_or_brick.get_bounds()
    else:
        raise TypeError("paddle_or_brick must be either Paddle or Brick")

    # Check for collision
    return (
        ball_left < paddle_right and
        ball_right > paddle_left and
        ball_top < paddle_bottom and
        ball_bottom > paddle_top
    )


def handle_ball_collision(ball: Ball, paddle_or_brick) -> None:
    """
    Handle collision response for the ball.

    Args:
        ball: The ball object
        paddle_or_brick: The paddle or brick the ball collided with
    """
    # Simple vertical bounce
    ball.dy = -ball.dy
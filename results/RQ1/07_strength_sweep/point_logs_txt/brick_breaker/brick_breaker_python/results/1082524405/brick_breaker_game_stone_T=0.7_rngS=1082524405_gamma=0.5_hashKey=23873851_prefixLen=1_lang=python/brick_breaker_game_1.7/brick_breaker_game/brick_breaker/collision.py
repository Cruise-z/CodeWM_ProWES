"""Collision detection and response rules for the Brick Breaker game."""

from typing import Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, paddle: Paddle) -> bool:
    """Check if the ball collides with the paddle.

    Args:
        ball: The ball object
        paddle: The paddle object

    Returns:
        True if collision occurs, False otherwise
    """
    # Check if ball's x-coordinate is within paddle's x-range
    if ball.x + ball.radius > paddle.x and ball.x - ball.radius < paddle.x + paddle.width:
        # Check if ball's y-coordinate is within paddle's y-range
        if ball.y + ball.radius > paddle.y and ball.y - ball.radius < paddle.y + paddle.height:
            return True
    return False


def check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """Check if the ball collides with a brick.

    Args:
        ball: The ball object
        brick: The brick object

    Returns:
        True if collision occurs, False otherwise
    """
    # Check if ball's x-coordinate is within brick's x-range
    if ball.x + ball.radius > brick.x and ball.x - ball.radius < brick.x + brick.width:
        # Check if ball's y-coordinate is within brick's y-range
        if ball.y + ball.radius > brick.y and ball.y - ball.radius < brick.y + brick.height:
            return True
    return False


def handle_collision(ball: Ball, paddle: Paddle, brick: Brick = None) -> None:
    """Handle collision response between ball and paddle or brick.

    Args:
        ball: The ball object
        paddle: The paddle object
        brick: The brick object (optional)
    """
    if brick is not None and not brick.destroyed:
        # Handle brick collision
        ball.bounce('vertical')
        brick.destroy()
    elif paddle is not None:
        # Handle paddle collision
        ball.bounce('vertical')
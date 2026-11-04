"""
Collision detection rules for the brick breaker game.

This module contains pure collision detection functions used by the game logic.
"""

from typing import Tuple, Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, other: Union[Brick, Paddle]) -> bool:
    """
    Check if the ball collides with a brick or paddle.

    Args:
        ball: The ball object
        other: The brick or paddle object to check collision against

    Returns:
        True if collision occurs, False otherwise
    """
    # Get bounding boxes for both objects
    ball_left = ball.x - ball.radius
    ball_top = ball.y - ball.radius
    ball_right = ball.x + ball.radius
    ball_bottom = ball.y + ball.radius
    
    other_left, other_top, other_right, other_bottom = other.get_bounds()
    
    # Check if rectangles overlap
    return (
        ball_left < other_right and
        ball_right > other_left and
        ball_top < other_bottom and
        ball_bottom > other_top
    )


def resolve_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Resolve collision between ball and brick.

    Args:
        ball: The ball object
        brick: The brick object
    """
    # Simple collision response - bounce off the brick
    # In a real implementation, this might be more sophisticated
    ball.bounce(horizontal=False, vertical=True)
    brick.destroy()


def resolve_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Resolve collision between ball and paddle.

    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Simple collision response - bounce off the paddle
    ball.bounce(horizontal=False, vertical=True)
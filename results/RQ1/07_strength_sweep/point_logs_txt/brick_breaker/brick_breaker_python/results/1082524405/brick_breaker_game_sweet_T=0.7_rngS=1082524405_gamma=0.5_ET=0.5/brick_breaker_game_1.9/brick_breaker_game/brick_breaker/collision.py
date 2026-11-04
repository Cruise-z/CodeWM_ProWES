"""
Collision detection rules for the Brick Breaker game.

This module contains pure collision detection functions that determine
whether game entities intersect and how they should respond.
"""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, other: Union[Brick, Paddle]) -> bool:
    """
    Check if the ball collides with a brick or paddle.

    Args:
        ball: The ball object to check collision for
        other: The brick or paddle object to check collision against

    Returns:
        True if there is a collision, False otherwise
    """
    return ball.rect.colliderect(other.rect)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle the collision response between ball and brick.

    When a collision occurs, the ball bounces and the brick is marked as destroyed.

    Args:
        ball: The ball object involved in collision
        brick: The brick object involved in collision
    """
    # Mark brick as destroyed
    brick.destroy()
    
    # Simple bounce logic - in a real implementation, this might be more sophisticated
    # For now, we'll just reverse the vertical direction
    ball.bounce('vertical')


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle the collision response between ball and paddle.

    When a collision occurs, the ball bounces off the paddle.

    Args:
        ball: The ball object involved in collision
        paddle: The paddle object involved in collision
    """
    # Simple bounce logic - reverse vertical direction
    ball.bounce('vertical')
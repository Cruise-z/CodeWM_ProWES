"""
Collision detection and response for the brick breaker game.

This module contains pure rule functions for detecting collisions between
game entities and determining appropriate responses.
"""

from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, other: object) -> bool:
    """
    Check if the ball collides with another object.

    Args:
        ball: The ball object to check collision for
        other: The other object (brick, paddle, etc.) to check collision against

    Returns:
        True if there is a collision, False otherwise
    """
    if hasattr(other, 'rect'):
        return ball.rect.colliderect(other.rect)
    return False


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.

    This function modifies the ball's trajectory when it hits the paddle.

    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Simple bounce off the paddle
    ball.bounce(vertical=True)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response between ball and brick.

    This function destroys the brick and reverses the ball's direction.

    Args:
        ball: The ball object
        brick: The brick object
    """
    brick.destroy()
    ball.bounce(vertical=True)
"""Collision detection and response logic for the brick breaker game."""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, obj: Union[Brick, Paddle]) -> bool:
    """Check if the ball collides with a brick or paddle.

    Args:
        ball: The ball object to check collision for.
        obj: The brick or paddle object to check collision against.

    Returns:
        True if there is a collision, False otherwise.
    """
    return ball.rect.colliderect(obj.rect)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """Handle collision response between ball and brick.

    Args:
        ball: The ball object.
        brick: The brick object.
    """
    # Simple collision response - bounce in opposite direction
    ball.bounce(horizontal=False, vertical=True)
    brick.destroy()


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """Handle collision response between ball and paddle.

    Args:
        ball: The ball object.
        paddle: The paddle object.
    """
    # Bounce the ball off the paddle
    ball.bounce(horizontal=False, vertical=True)
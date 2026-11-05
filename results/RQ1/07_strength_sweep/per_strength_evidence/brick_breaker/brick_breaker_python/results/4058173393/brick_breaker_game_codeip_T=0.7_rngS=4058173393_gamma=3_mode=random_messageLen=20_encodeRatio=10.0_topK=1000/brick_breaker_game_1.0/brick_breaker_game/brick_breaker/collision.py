"""Collision detection and response logic for the brick breaker game."""

from typing import Union
from brick_breaker.ball import Ball
from brick_breaker.brick import Brick
from brick_breaker.paddle import Paddle


def check_collision(obj1: Union[Ball, Brick, Paddle], obj2: Union[Ball, Brick, Paddle]) -> bool:
    """Check if two objects collide.

    Args:
        obj1: First object to check collision for.
        obj2: Second object to check collision for.

    Returns:
        True if the objects collide, False otherwise.
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> bool:
    """Handle collision between ball and brick.

    Args:
        ball: The ball object.
        brick: The brick object.

    Returns:
        True if the brick was destroyed, False otherwise.
    """
    if check_collision(ball, brick) and not brick.destroyed:
        # Simple bounce logic - reverse ball's vertical direction
        ball.bounce(vertical=True)
        brick.destroy()
        return True
    return False


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """Handle collision between ball and paddle.

    Args:
        ball: The ball object.
        paddle: The paddle object.
    """
    if check_collision(ball, paddle):
        # Bounce the ball upward when hitting the paddle
        ball.bounce(vertical=True)
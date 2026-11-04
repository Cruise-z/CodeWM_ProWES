"""Collision detection and response logic for the brick breaker game."""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(obj1: Union[Ball, Brick, Paddle], obj2: Union[Ball, Brick, Paddle]) -> bool:
    """Check if two game objects collide.

    Args:
        obj1: First game object (Ball, Brick, or Paddle).
        obj2: Second game object (Ball, Brick, or Paddle).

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
    if check_collision(ball, brick):
        # Simple bounce logic - reverse vertical direction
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
        # Bounce the ball off the paddle
        ball.bounce(vertical=True)
        
        # Add some horizontal movement based on where the ball hits the paddle
        # Calculate the relative position of the ball on the paddle (from -1 to 1)
        relative_intersect_x = (paddle.rect.centerx - ball.rect.centerx) / (paddle.width / 2)
        
        # Modify the bounce angle based on where the ball hits the paddle
        ball.speed[0] = -relative_intersect_x * 5
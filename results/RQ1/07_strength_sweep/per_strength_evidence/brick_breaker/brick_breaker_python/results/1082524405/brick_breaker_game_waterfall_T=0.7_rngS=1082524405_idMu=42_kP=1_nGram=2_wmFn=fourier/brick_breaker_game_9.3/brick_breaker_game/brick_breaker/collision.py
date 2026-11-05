"""Collision detection and response rules for the brick breaker game."""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, other: Union[Brick, Paddle]) -> bool:
    """Check if the ball collides with a brick or paddle.
    
    Args:
        ball: The ball object to check collision for.
        other: The brick or paddle object to check collision against.
        
    Returns:
        True if there is a collision, False otherwise.
    """
    return ball.rect.colliderect(other.rect)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> bool:
    """Handle collision between ball and brick.
    
    Args:
        ball: The ball object.
        brick: The brick object.
        
    Returns:
        True if the brick was destroyed, False otherwise.
    """
    if check_collision(ball, brick):
        # Simple bounce logic - reverse vertical velocity
        ball.bounce(vertical=True)
        return brick.destroy()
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
"""Collision detection and response rules for the brick breaker game."""

from typing import Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(obj1: Union[Ball, Paddle, Brick], obj2: Union[Ball, Paddle, Brick]) -> bool:
    """Check if two game objects collide.
    
    Args:
        obj1: First game object (Ball, Paddle, or Brick)
        obj2: Second game object (Ball, Paddle, or Brick)
        
    Returns:
        True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """Handle collision between ball and paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    if check_collision(ball, paddle):
        # Bounce vertically when hitting the paddle
        ball.bounce('vertical')


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """Handle collision between ball and brick.
    
    Args:
        ball: The ball object
        brick: The brick object
    """
    if check_collision(ball, brick) and not brick.is_destroyed():
        # Destroy the brick
        brick.destroy()
        # Bounce the ball
        ball.bounce('vertical')
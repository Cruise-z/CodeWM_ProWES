"""
Collision detection and response for the brick breaker game.

This module contains pure collision rules used to detect and respond to
interactions between game entities.
"""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(obj1: Union[Ball, Brick, Paddle], obj2: Union[Ball, Brick, Paddle]) -> bool:
    """
    Check if two game objects collide with each other.

    Args:
        obj1: First game object (Ball, Brick, or Paddle)
        obj2: Second game object (Ball, Brick, or Paddle)

    Returns:
        True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response between ball and brick.

    When a ball hits a brick, the brick is destroyed and the ball bounces.
    The bounce direction depends on which side of the brick was hit.

    Args:
        ball: The ball object
        brick: The brick object that was hit
    """
    if brick.destroyed:
        return
        
    # Determine which side of the brick was hit
    # Get the intersection rectangle
    intersection = ball.rect.clip(brick.rect)
    
    # Determine the side based on the smallest overlap
    if intersection.width < intersection.height:
        # Hit from left or right
        ball.bounce(horizontal=True)
    else:
        # Hit from top or bottom
        ball.bounce(vertical=True)
    
    # Destroy the brick
    brick.destroy()


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.

    When a ball hits the paddle, it bounces upward.
    The bounce angle depends on where the ball hits the paddle.

    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Simple vertical bounce
    ball.bounce(vertical=True)
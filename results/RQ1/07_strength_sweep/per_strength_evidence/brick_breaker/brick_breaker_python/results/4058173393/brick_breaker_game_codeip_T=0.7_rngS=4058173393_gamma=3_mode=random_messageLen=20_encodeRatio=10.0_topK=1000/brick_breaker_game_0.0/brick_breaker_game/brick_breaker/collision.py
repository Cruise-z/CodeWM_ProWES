"""
Collision detection and response for the brick breaker game.

This module contains pure collision rules used to detect when game entities
interact with each other and determine appropriate responses.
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


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision between ball and paddle.
    
    Changes the ball's vertical direction when it hits the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Reverse vertical direction when ball hits paddle
    ball.bounce(vertical=True)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision between ball and brick.
    
    Destroys the brick and reverses ball direction when it hits a brick.
    
    Args:
        ball: The ball object
        brick: The brick object
    """
    # Destroy the brick
    brick.destroy()
    
    # Reverse ball direction
    ball.bounce(horizontal=True, vertical=True)
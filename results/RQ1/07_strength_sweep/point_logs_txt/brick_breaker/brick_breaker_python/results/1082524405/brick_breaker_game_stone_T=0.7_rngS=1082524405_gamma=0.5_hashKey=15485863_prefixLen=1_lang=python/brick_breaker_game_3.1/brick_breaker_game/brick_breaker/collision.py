"""
Collision detection and response for the brick breaker game.

This module contains pure collision rules used to detect collisions
between game entities and respond appropriately.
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
    
    This function modifies the ball's trajectory when it hits the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Simple bounce logic - reverse vertical direction when hitting paddle
    ball.bounce(vertical=True)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision between ball and brick.
    
    This function destroys the brick and reverses the ball's direction.
    
    Args:
        ball: The ball object
        brick: The brick object to be destroyed
    """
    # Destroy the brick
    brick.destroy()
    
    # Reverse ball direction - simple bounce
    ball.bounce(vertical=True)
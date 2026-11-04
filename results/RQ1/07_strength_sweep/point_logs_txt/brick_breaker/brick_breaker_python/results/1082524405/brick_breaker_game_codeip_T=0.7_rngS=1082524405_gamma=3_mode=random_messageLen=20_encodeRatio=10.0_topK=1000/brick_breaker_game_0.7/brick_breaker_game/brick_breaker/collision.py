"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure collision rules that determine when objects
interact with each other and how they respond.
"""

from typing import Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(obj1: Union[Ball, Paddle, Brick], obj2: Union[Ball, Paddle, Brick]) -> bool:
    """
    Check if two game objects collide with each other.
    
    Args:
        obj1: First game object (Ball, Paddle, or Brick)
        obj2: Second game object (Ball, Paddle, or Brick)
        
    Returns:
        bool: True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.
    
    This function modifies the ball's trajectory when it hits the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Simple bounce logic - reverse vertical direction
    ball.bounce('vertical')


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Handle collision response between ball and brick.
    
    This function destroys the brick and reverses the ball's vertical direction.
    
    Args:
        ball: The ball object
        brick: The brick object
        
    Returns:
        bool: True if brick was destroyed, False otherwise
    """
    # Destroy the brick
    destroyed = brick.destroy()
    
    # Reverse ball's vertical direction
    ball.bounce('vertical')
    
    return destroyed
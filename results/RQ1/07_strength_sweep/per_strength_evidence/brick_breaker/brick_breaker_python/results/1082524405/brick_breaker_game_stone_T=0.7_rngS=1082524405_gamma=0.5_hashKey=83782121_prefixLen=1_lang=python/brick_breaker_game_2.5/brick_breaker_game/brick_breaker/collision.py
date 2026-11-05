"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure collision rules that determine when objects
interact with each other and how they should respond.
"""

from typing import Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(obj1: Union[Ball, Paddle, Brick], obj2: Union[Ball, Paddle, Brick]) -> bool:
    """
    Check if two objects collide with each other.
    
    Args:
        obj1: First object (Ball, Paddle, or Brick)
        obj2: Second object (Ball, Paddle, or Brick)
        
    Returns:
        bool: True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision between ball and paddle.
    
    This function changes the ball's vertical direction when it hits the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Reverse the ball's vertical direction
    ball.bounce('vertical')


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision between ball and brick.
    
    This function destroys the brick and reverses the ball's direction.
    
    Args:
        ball: The ball object
        brick: The brick object
    """
    # Destroy the brick
    brick.destroy()
    
    # Reverse the ball's direction
    ball.bounce('vertical')
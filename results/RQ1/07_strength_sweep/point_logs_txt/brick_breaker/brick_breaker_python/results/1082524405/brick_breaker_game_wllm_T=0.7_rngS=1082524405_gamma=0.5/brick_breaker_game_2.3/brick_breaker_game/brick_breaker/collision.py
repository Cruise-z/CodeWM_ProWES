"""
Collision detection and response logic for the Brick Breaker game.

This module contains pure collision rules that determine when game entities
interact with each other, such as ball-brick collisions or ball-paddle collisions.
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
        True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between the ball and the paddle.
    
    Args:
        ball: The game ball object
        paddle: The game paddle object
    """
    # Bounce the ball vertically when it hits the paddle
    ball.bounce('vertical')


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response between the ball and a brick.
    
    Args:
        ball: The game ball object
        brick: The brick object that was hit
    """
    # Destroy the brick
    brick.destroy()
    
    # Bounce the ball in the opposite direction
    ball.bounce('both')
"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure collision rules that determine when objects
interact and how they should respond to each other.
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
    Handle the collision response between the ball and a brick.
    
    When the ball hits a brick, the brick is destroyed and the ball bounces.
    
    Args:
        ball: The ball object
        brick: The brick object
    """
    if not brick.destroyed:
        brick.destroy()
        # Simple bounce - reverse vertical direction
        ball.bounce(vertical=True)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle the collision response between the ball and the paddle.
    
    When the ball hits the paddle, it bounces off with potential angle change
    based on where it hit the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Simple bounce - reverse vertical direction
    ball.bounce(vertical=True)
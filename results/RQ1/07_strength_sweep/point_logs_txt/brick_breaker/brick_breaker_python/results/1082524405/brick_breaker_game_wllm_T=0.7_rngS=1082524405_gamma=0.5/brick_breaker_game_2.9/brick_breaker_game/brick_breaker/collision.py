"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure collision rules that determine when game entities
interact with each other and how they should respond.
"""

from typing import Tuple, Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(rect1: Union[Ball, Paddle, Brick], rect2: Union[Ball, Paddle, Brick]) -> bool:
    """
    Check if two rectangles collide with each other.
    
    Args:
        rect1: First rectangle (could be Ball, Paddle, or Brick)
        rect2: Second rectangle (could be Ball, Paddle, or Brick)
        
    Returns:
        True if the rectangles collide, False otherwise
    """
    return rect1.rect.colliderect(rect2.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Simple vertical bounce when hitting the paddle
    ball.bounce('vertical')


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response between ball and brick.
    
    Args:
        ball: The ball object
        brick: The brick object
    """
    # Destroy the brick when hit
    brick.destroy()
    
    # Bounce the ball (simple bounce in both directions)
    ball.bounce('both')
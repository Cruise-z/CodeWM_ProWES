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
        True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Simple bounce based on where the ball hits the paddle
    # Calculate the relative position of the ball to the paddle center
    paddle_center = paddle.get_position()[0]
    ball_center = ball.get_position()[0]
    
    # Determine bounce direction based on where the ball hits the paddle
    if ball_center < paddle_center - paddle.width / 4:
        # Ball hits left side of paddle
        ball.bounce('horizontal')
    elif ball_center > paddle_center + paddle.width / 4:
        # Ball hits right side of paddle
        ball.bounce('horizontal')
    else:
        # Ball hits center of paddle
        ball.bounce('vertical')


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response between ball and brick.
    
    Args:
        ball: The ball object
        brick: The brick object
    """
    # For simplicity, we'll just bounce the ball vertically
    # In a more complex implementation, we could check which side was hit
    ball.bounce('vertical')
    brick.destroy()
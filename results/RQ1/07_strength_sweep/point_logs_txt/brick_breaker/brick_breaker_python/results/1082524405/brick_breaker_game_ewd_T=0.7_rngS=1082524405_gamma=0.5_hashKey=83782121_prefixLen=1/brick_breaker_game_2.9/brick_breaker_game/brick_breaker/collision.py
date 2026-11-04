"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure collision logic functions that determine
when game objects intersect and how they should respond.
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
    Handle collision response between ball and paddle.
    
    This function changes the ball's vertical velocity when it hits the paddle,
    and optionally adjusts horizontal velocity based on where it hits the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Reverse vertical direction when ball hits paddle
    ball.bounce('vertical')
    
    # Optional: Add some horizontal movement based on where ball hits paddle
    # Calculate relative hit position (0.0 = left edge, 1.0 = right edge)
    relative_intersect_x = (paddle.rect.centerx - ball.rect.centerx) / (paddle.width / 2)
    # Adjust ball's horizontal speed based on hit position
    ball.speed_x = -relative_intersect_x * abs(ball.speed_x)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response between ball and brick.
    
    This function marks the brick as destroyed and reverses the ball's direction.
    
    Args:
        ball: The ball object
        brick: The brick object
    """
    # Destroy the brick
    brick.destroy()
    
    # Determine bounce direction based on which side was hit
    # Simple approach: reverse both directions when hit
    ball.bounce('horizontal')
    ball.bounce('vertical')
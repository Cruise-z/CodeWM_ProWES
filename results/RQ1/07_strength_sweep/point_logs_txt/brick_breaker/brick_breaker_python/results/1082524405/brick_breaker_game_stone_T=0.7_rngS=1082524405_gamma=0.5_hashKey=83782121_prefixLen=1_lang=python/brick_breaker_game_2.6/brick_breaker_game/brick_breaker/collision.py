"""
Collision detection and response logic for the Brick Breaker game.

This module provides pure collision rules used by the game engine
to determine when objects interact with each other.
"""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(obj1: Union[Ball, Brick, Paddle], obj2: Union[Ball, Brick, Paddle]) -> bool:
    """
    Check if two game objects collide with each other.
    
    This function performs rectangle-based collision detection between
    two objects that have a rect attribute.
    
    Args:
        obj1: First game object with a rect attribute
        obj2: Second game object with a rect attribute
        
    Returns:
        bool: True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.
    
    This function changes the ball's vertical velocity when it hits the paddle,
    providing a realistic bouncing effect.
    
    Args:
        ball: The ball object involved in the collision
        paddle: The paddle object involved in the collision
    """
    # Reverse the ball's vertical direction
    ball.bounce('vertical')


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response between ball and brick.
    
    This function destroys the brick and reverses the ball's direction
    when the ball hits a brick.
    
    Args:
        ball: The ball object involved in the collision
        brick: The brick object involved in the collision
    """
    # Destroy the brick
    brick.destroy()
    
    # Reverse the ball's direction
    ball.bounce('both')
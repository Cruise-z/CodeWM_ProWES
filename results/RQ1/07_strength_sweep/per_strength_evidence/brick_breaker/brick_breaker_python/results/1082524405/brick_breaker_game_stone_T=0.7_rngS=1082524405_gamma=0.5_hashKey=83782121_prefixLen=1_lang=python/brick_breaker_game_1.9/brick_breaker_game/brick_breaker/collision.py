"""
Collision detection and response for the Brick Breaker game.

This module provides pure collision rules used by the game engine
to determine interactions between game entities.
"""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(entity1: Union[Ball, Brick, Paddle], entity2: Union[Ball, Brick, Paddle]) -> bool:
    """
    Check if two game entities collide with each other.
    
    Args:
        entity1: First game entity (Ball, Brick, or Paddle)
        entity2: Second game entity (Ball, Brick, or Paddle)
        
    Returns:
        bool: True if the entities collide, False otherwise
    """
    return entity1.rect.colliderect(entity2.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.
    
    This function changes the ball's vertical direction when it hits the paddle.
    
    Args:
        ball: The ball entity
        paddle: The paddle entity
    """
    # Reverse the ball's vertical direction on paddle hit
    ball.bounce("vertical")


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response between ball and brick.
    
    This function destroys the brick and reverses the ball's vertical direction.
    
    Args:
        ball: The ball entity
        brick: The brick entity
    """
    # Destroy the brick
    brick.destroy()
    
    # Reverse the ball's vertical direction
    ball.bounce("vertical")
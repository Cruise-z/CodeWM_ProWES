"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure logic functions for detecting collisions
between game entities and determining appropriate responses.
"""

from typing import Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(entity_a: Union[Ball, Paddle, Brick], entity_b: Union[Ball, Paddle, Brick]) -> bool:
    """
    Check if two game entities collide with each other.
    
    Args:
        entity_a: First game entity (Ball, Paddle, or Brick)
        entity_b: Second game entity (Ball, Paddle, or Brick)
        
    Returns:
        True if the entities collide, False otherwise
    """
    return entity_a.rect.colliderect(entity_b.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.
    
    This function modifies the ball's direction based on where it hits the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Simple bounce logic - reverse vertical direction on hit
    ball.bounce('y')


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response between ball and brick.
    
    This function destroys the brick and reverses the ball's direction.
    
    Args:
        ball: The ball object
        brick: The brick object to be destroyed
    """
    brick.destroy()
    ball.bounce('both')
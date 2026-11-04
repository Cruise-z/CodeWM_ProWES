"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure collision detection functions that determine
when game entities intersect and how they should respond.
"""

import pygame
from typing import Union

from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(entity1: Union[Ball, Paddle, Brick], entity2: Union[Ball, Paddle, Brick]) -> bool:
    """
    Check if two entities collide with each other.
    
    Args:
        entity1: First entity (Ball, Paddle, or Brick).
        entity2: Second entity (Ball, Paddle, or Brick).
        
    Returns:
        bool: True if the entities collide, False otherwise.
    """
    return entity1.rect.colliderect(entity2.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision between the ball and the paddle.
    
    This function modifies the ball's trajectory when it hits the paddle.
    
    Args:
        ball: The ball object.
        paddle: The paddle object.
    """
    # Simple bounce off the paddle
    ball.bounce(vertical=True)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision between the ball and a brick.
    
    This function destroys the brick and bounces the ball.
    
    Args:
        ball: The ball object.
        brick: The brick object.
    """
    brick.destroy()
    ball.bounce(vertical=True)
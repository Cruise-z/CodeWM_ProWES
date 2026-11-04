"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between
game entities and determining appropriate responses.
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
        entity1: First game entity (Ball, Paddle, or Brick)
        entity2: Second game entity (Ball, Paddle, or Brick)
        
    Returns:
        bool: True if entities collide, False otherwise
    """
    return entity1.rect.colliderect(entity2.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.
    
    This function modifies the ball's direction based on where it hits the paddle.
    
    Args:
        ball: The ball entity
        paddle: The paddle entity
    """
    # Simple bounce based on paddle hit position
    ball.bounce('vertical')


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response between ball and brick.
    
    This function destroys the brick and bounces the ball.
    
    Args:
        ball: The ball entity
        brick: The brick entity
    """
    brick.destroy()
    ball.bounce('both')
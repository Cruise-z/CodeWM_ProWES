"""
Collision detection and response for the brick breaker game.

This module provides functions for detecting collisions between game entities
and determining appropriate responses.
"""

import pygame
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
    
    Changes the ball's vertical direction when it hits the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Reverse vertical direction on paddle hit
    ball.bounce(vertical=True)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response between ball and brick.
    
    Destroys the brick and reverses ball direction on collision.
    
    Args:
        ball: The ball object
        brick: The brick object
    """
    # Destroy the brick
    brick.destroy()
    
    # Reverse both directions on brick hit
    ball.bounce(horizontal=True, vertical=True)
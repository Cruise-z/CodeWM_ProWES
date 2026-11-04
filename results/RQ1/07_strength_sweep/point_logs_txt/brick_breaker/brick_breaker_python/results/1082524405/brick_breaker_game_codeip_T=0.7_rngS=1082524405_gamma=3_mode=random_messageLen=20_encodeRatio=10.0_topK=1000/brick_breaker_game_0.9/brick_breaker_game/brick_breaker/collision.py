"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure logic functions for detecting collisions
between game entities and determining appropriate responses.
"""

import pygame
from typing import Tuple, Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(obj1: Union[Ball, Paddle, Brick], obj2: Union[Ball, Paddle, Brick]) -> bool:
    """
    Check if two game objects collide with each other.
    
    Args:
        obj1: First game object (Ball, Paddle, or Brick).
        obj2: Second game object (Ball, Paddle, or Brick).
        
    Returns:
        bool: True if the objects collide, False otherwise.
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.
    
    This function modifies the ball's trajectory when it hits the paddle.
    It reverses the vertical direction and adjusts horizontal speed based on where
    the ball hits the paddle.
    
    Args:
        ball: The ball object.
        paddle: The paddle object.
    """
    # Calculate the relative position of the ball on the paddle (from -1 to 1)
    # This affects the angle of bounce
    relative_x = (ball.x - paddle.x) / (paddle.width / 2)
    
    # Adjust bounce angle based on where the ball hits the paddle
    # The closer to the edge, the sharper the angle
    ball.speed_x = relative_x * 5.0
    
    # Reverse vertical direction
    ball.speed_y = -abs(ball.speed_y)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response between ball and brick.
    
    This function destroys the brick and reverses the ball's direction
    upon collision.
    
    Args:
        ball: The ball object.
        brick: The brick object.
    """
    # Destroy the brick
    brick.destroy()
    
    # Reverse ball direction
    ball.bounce(horizontal=False, vertical=True)
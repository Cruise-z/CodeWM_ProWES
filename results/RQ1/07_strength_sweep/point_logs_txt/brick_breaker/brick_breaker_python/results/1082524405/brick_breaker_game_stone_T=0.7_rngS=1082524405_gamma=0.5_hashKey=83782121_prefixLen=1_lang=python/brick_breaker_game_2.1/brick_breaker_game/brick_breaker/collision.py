"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between
game entities and determining appropriate responses.
"""

import pygame
from typing import Tuple, Union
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
        bool: True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.
    
    This function modifies the ball's direction based on where it hits the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Simple bounce based on where the ball hits the paddle
    # Calculate the relative position of the ball to the paddle center
    paddle_center = paddle.rect.centerx
    ball_center = ball.rect.centerx
    
    # Determine bounce direction based on hit position
    if ball_center < paddle_center - paddle.width // 4:
        # Ball hit left side of paddle
        ball.bounce('horizontal')
    elif ball_center > paddle_center + paddle.width // 4:
        # Ball hit right side of paddle
        ball.bounce('horizontal')
    else:
        # Ball hit center of paddle
        ball.bounce('vertical')


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response between ball and brick.
    
    This function destroys the brick and changes the ball's direction.
    
    Args:
        ball: The ball object
        brick: The brick object
    """
    # Destroy the brick
    brick.destroy()
    
    # Change ball direction - in a real implementation this could be more sophisticated
    # For now we'll just bounce vertically
    ball.bounce('vertical')
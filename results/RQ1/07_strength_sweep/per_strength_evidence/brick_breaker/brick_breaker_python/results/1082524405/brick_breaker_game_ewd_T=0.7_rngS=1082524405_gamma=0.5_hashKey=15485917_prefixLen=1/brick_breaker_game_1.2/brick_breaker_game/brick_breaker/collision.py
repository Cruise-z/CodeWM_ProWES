"""
Collision detection rules for the brick breaker game.

This module contains pure collision detection functions that determine
when game entities intersect and how they should respond.
"""

from typing import Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Check if the ball collides with the paddle.
    
    Args:
        ball: The ball object to check collision for
        paddle: The paddle object to check collision against
        
    Returns:
        bool: True if collision occurs, False otherwise
    """
    return ball.rect.colliderect(paddle.rect)


def check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if the ball collides with a brick.
    
    Args:
        ball: The ball object to check collision for
        brick: The brick object to check collision against
        
    Returns:
        bool: True if collision occurs, False otherwise
    """
    return ball.rect.colliderect(brick.rect)


def check_wall_collision(ball: Ball, screen_width: int, screen_height: int) -> dict:
    """
    Check if the ball collides with the game walls.
    
    Args:
        ball: The ball object to check collision for
        screen_width: The width of the game screen
        screen_height: The height of the game screen
        
    Returns:
        dict: A dictionary indicating which walls were hit (left, right, top, bottom)
    """
    collisions = {
        'left': ball.rect.left <= 0,
        'right': ball.rect.right >= screen_width,
        'top': ball.rect.top <= 0,
        'bottom': ball.rect.bottom >= screen_height
    }
    return collisions
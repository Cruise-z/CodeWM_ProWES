"""
Collision detection rules for the Brick Breaker game.

This module contains pure collision detection functions used to determine
when game entities intersect with each other.
"""

from typing import Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Check if the ball collides with the paddle.
    
    Args:
        ball (Ball): The ball object to check collision for.
        paddle (Paddle): The paddle object to check collision with.
        
    Returns:
        bool: True if collision occurs, False otherwise.
    """
    return ball.rect.colliderect(paddle.rect)


def check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if the ball collides with a brick.
    
    Args:
        ball (Ball): The ball object to check collision for.
        brick (Brick): The brick object to check collision with.
        
    Returns:
        bool: True if collision occurs, False otherwise.
    """
    if brick.destroyed:
        return False
    return ball.rect.colliderect(brick.rect)


def check_wall_collision(ball: Ball, screen_width: int, screen_height: int) -> dict:
    """
    Check if the ball collides with the screen walls.
    
    Args:
        ball (Ball): The ball object to check collision for.
        screen_width (int): Width of the game screen.
        screen_height (int): Height of the game screen.
        
    Returns:
        dict: Dictionary indicating which walls were hit (left, right, top, bottom).
    """
    collisions = {
        'left': ball.x - ball.radius <= 0,
        'right': ball.x + ball.radius >= screen_width,
        'top': ball.y - ball.radius <= 0,
        'bottom': ball.y + ball.radius >= screen_height
    }
    return collisions
"""
Collision detection rules for the brick breaker game.

This module contains pure collision detection logic used by the game
to determine when objects interact with each other.
"""

import pygame
from typing import Union


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """
    Check if two rectangles collide.
    
    Args:
        rect1: First rectangle to check
        rect2: Second rectangle to check
        
    Returns:
        True if the rectangles overlap, False otherwise
    """
    return rect1.colliderect(rect2)


def ball_paddle_collision(ball: 'Ball', paddle: 'Paddle') -> bool:
    """
    Check if the ball collides with the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
        
    Returns:
        True if collision occurs, False otherwise
    """
    return check_collision(ball.rect, paddle.rect)


def ball_brick_collision(ball: 'Ball', brick: 'Brick') -> bool:
    """
    Check if the ball collides with a brick.
    
    Args:
        ball: The ball object
        brick: The brick object
        
    Returns:
        True if collision occurs, False otherwise
    """
    return check_collision(ball.rect, brick.rect) and not brick.destroyed


def wall_collision(ball: 'Ball', screen_width: int, screen_height: int) -> dict:
    """
    Check for collisions with the screen boundaries (walls).
    
    Args:
        ball: The ball object
        screen_width: Width of the game screen
        screen_height: Height of the game screen
        
    Returns:
        Dictionary with collision flags for left, right, top, and bottom walls
    """
    collisions = {
        'left': ball.rect.left <= 0,
        'right': ball.rect.right >= screen_width,
        'top': ball.rect.top <= 0,
        'bottom': ball.rect.bottom >= screen_height
    }
    return collisions
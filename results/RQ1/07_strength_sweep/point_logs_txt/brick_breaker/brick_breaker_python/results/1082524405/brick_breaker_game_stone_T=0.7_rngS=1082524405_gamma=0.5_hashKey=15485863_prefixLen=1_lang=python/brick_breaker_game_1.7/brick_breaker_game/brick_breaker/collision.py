"""
Collision detection rules for the brick breaker game.

This module contains pure collision detection logic used by the game
to determine when objects interact with each other.
"""

import pygame
from typing import Union


def check_collision(obj1: pygame.Rect, obj2: pygame.Rect) -> bool:
    """
    Check if two rectangular objects collide with each other.
    
    Args:
        obj1: First object's rectangle (pygame.Rect)
        obj2: Second object's rectangle (pygame.Rect)
        
    Returns:
        bool: True if the rectangles overlap, False otherwise
    """
    return obj1.colliderect(obj2)


def ball_paddle_collision(ball: pygame.Rect, paddle: pygame.Rect) -> bool:
    """
    Check if the ball collides with the paddle.
    
    Args:
        ball: Ball's rectangle (pygame.Rect)
        paddle: Paddle's rectangle (pygame.Rect)
        
    Returns:
        bool: True if collision occurs, False otherwise
    """
    return check_collision(ball, paddle)


def ball_brick_collision(ball: pygame.Rect, brick: pygame.Rect) -> bool:
    """
    Check if the ball collides with a brick.
    
    Args:
        ball: Ball's rectangle (pygame.Rect)
        brick: Brick's rectangle (pygame.Rect)
        
    Returns:
        bool: True if collision occurs, False otherwise
    """
    return check_collision(ball, brick)


def wall_collision(ball: pygame.Rect, screen_width: int, screen_height: int) -> dict:
    """
    Check if the ball collides with the screen boundaries (walls).
    
    Args:
        ball: Ball's rectangle (pygame.Rect)
        screen_width: Width of the game screen
        screen_height: Height of the game screen
        
    Returns:
        dict: Dictionary containing collision directions (left, right, top, bottom)
    """
    collisions = {
        'left': ball.left <= 0,
        'right': ball.right >= screen_width,
        'top': ball.top <= 0,
        'bottom': ball.bottom >= screen_height
    }
    return collisions
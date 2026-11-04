"""
Collision detection and response rules for the brick breaker game.

This module contains pure collision rules that are used to determine
when game entities interact with each other.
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


def handle_ball_paddle_collision(ball_rect: pygame.Rect, paddle_rect: pygame.Rect) -> bool:
    """
    Handle collision between ball and paddle.
    
    Args:
        ball_rect: Rectangle representing the ball
        paddle_rect: Rectangle representing the paddle
        
    Returns:
        True if a collision occurred, False otherwise
    """
    return check_collision(ball_rect, paddle_rect)


def handle_ball_brick_collision(ball_rect: pygame.Rect, brick_rect: pygame.Rect) -> bool:
    """
    Handle collision between ball and brick.
    
    Args:
        ball_rect: Rectangle representing the ball
        brick_rect: Rectangle representing the brick
        
    Returns:
        True if a collision occurred, False otherwise
    """
    return check_collision(ball_rect, brick_rect)


def handle_wall_collision(ball_rect: pygame.Rect, screen_width: int, screen_height: int) -> dict:
    """
    Handle collisions with game walls.
    
    Args:
        ball_rect: Rectangle representing the ball
        screen_width: Width of the game screen
        screen_height: Height of the game screen
        
    Returns:
        Dictionary indicating which walls were hit (left, right, top, bottom)
    """
    collisions = {
        'left': ball_rect.left <= 0,
        'right': ball_rect.right >= screen_width,
        'top': ball_rect.top <= 0,
        'bottom': ball_rect.bottom >= screen_height
    }
    
    return collisions
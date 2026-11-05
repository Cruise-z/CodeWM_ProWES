"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure logic functions for detecting collisions
between game entities and determining appropriate responses.
"""

import pygame
from typing import Union


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """
    Check if two rectangles collide with each other.
    
    Args:
        rect1 (pygame.Rect): First rectangle to check.
        rect2 (pygame.Rect): Second rectangle to check.
        
    Returns:
        bool: True if the rectangles overlap, False otherwise.
    """
    return rect1.colliderect(rect2)


def handle_ball_paddle_collision(ball_rect: pygame.Rect, paddle_rect: pygame.Rect) -> str:
    """
    Determine the type of collision response when the ball hits the paddle.
    
    Args:
        ball_rect (pygame.Rect): Rectangle representing the ball's position and size.
        paddle_rect (pygame.Rect): Rectangle representing the paddle's position and size.
        
    Returns:
        str: Type of collision response ('horizontal', 'vertical', or 'both').
    """
    # Calculate overlap on x and y axes
    overlap_x = min(ball_rect.right, paddle_rect.right) - max(ball_rect.left, paddle_rect.left)
    overlap_y = min(ball_rect.bottom, paddle_rect.bottom) - max(ball_rect.top, paddle_rect.top)
    
    # If there's no overlap, return None
    if overlap_x <= 0 or overlap_y <= 0:
        return None
    
    # Determine which axis has less overlap
    if overlap_x < overlap_y:
        # Horizontal collision
        return 'horizontal'
    else:
        # Vertical collision
        return 'vertical'


def handle_ball_brick_collision(ball_rect: pygame.Rect, brick_rect: pygame.Rect) -> str:
    """
    Determine the type of collision response when the ball hits a brick.
    
    Args:
        ball_rect (pygame.Rect): Rectangle representing the ball's position and size.
        brick_rect (pygame.Rect): Rectangle representing the brick's position and size.
        
    Returns:
        str: Type of collision response ('horizontal', 'vertical', or 'both').
    """
    # Calculate overlap on x and y axes
    overlap_x = min(ball_rect.right, brick_rect.right) - max(ball_rect.left, brick_rect.left)
    overlap_y = min(ball_rect.bottom, brick_rect.bottom) - max(ball_rect.top, brick_rect.top)
    
    # If there's no overlap, return None
    if overlap_x <= 0 or overlap_y <= 0:
        return None
    
    # Determine which axis has less overlap
    if overlap_x < overlap_y:
        # Horizontal collision
        return 'horizontal'
    else:
        # Vertical collision
        return 'vertical'
"""
Collision detection and response rules for the brick breaker game.

This module contains pure collision rules that are used to detect
interactions between game entities and determine appropriate responses.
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
        ball_rect: Rectangle representing the ball's position and size
        paddle_rect: Rectangle representing the paddle's position and size
        
    Returns:
        True if a collision occurred, False otherwise
    """
    if check_collision(ball_rect, paddle_rect):
        # Simple bounce logic - reverse vertical direction on collision
        return True
    return False


def handle_ball_brick_collision(ball_rect: pygame.Rect, brick_rect: pygame.Rect) -> bool:
    """
    Handle collision between ball and brick.
    
    Args:
        ball_rect: Rectangle representing the ball's position and size
        brick_rect: Rectangle representing the brick's position and size
        
    Returns:
        True if a collision occurred, False otherwise
    """
    if check_collision(ball_rect, brick_rect):
        # Simple bounce logic - reverse both directions on collision
        return True
    return False


def handle_wall_collision(ball_rect: pygame.Rect, screen_width: int, screen_height: int) -> tuple[bool, bool, bool]:
    """
    Handle collision between ball and screen walls.
    
    Args:
        ball_rect: Rectangle representing the ball's position and size
        screen_width: Width of the game screen
        screen_height: Height of the game screen
        
    Returns:
        Tuple of (left_collision, right_collision, top_collision, bottom_collision)
    """
    left_collision = ball_rect.left <= 0
    right_collision = ball_rect.right >= screen_width
    top_collision = ball_rect.top <= 0
    bottom_collision = ball_rect.bottom >= screen_height
    
    return (left_collision, right_collision, top_collision, bottom_collision)
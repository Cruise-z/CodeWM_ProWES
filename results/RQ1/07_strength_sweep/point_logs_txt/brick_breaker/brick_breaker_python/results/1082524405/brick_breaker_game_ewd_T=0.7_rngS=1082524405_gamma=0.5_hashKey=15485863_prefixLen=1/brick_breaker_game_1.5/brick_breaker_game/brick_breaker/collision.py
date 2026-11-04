"""
Collision detection and response rules for the brick breaker game.

This module contains pure functions for detecting collisions between game entities
and determining appropriate responses.
"""

import pygame
from typing import Union


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """
    Check if two rectangles collide with each other.
    
    Args:
        rect1: First rectangle to check
        rect2: Second rectangle to check
        
    Returns:
        True if the rectangles overlap, False otherwise
    """
    return rect1.colliderect(rect2)


def handle_ball_paddle_collision(ball_rect: pygame.Rect, paddle_rect: pygame.Rect) -> str:
    """
    Determine the appropriate bounce direction when the ball hits the paddle.
    
    Args:
        ball_rect: Rectangle representing the ball's position and size
        paddle_rect: Rectangle representing the paddle's position and size
        
    Returns:
        String indicating the bounce direction ('horizontal' or 'vertical')
    """
    # Calculate the relative position of the ball to the paddle
    ball_center_x = ball_rect.centerx
    paddle_center_x = paddle_rect.centerx
    
    # If the ball hits the paddle on the sides, bounce horizontally
    if ball_center_x < paddle_rect.left or ball_center_x > paddle_rect.right:
        return 'horizontal'
    else:
        # If the ball hits the paddle on the top or bottom, bounce vertically
        return 'vertical'


def handle_ball_brick_collision(ball_rect: pygame.Rect, brick_rect: pygame.Rect) -> str:
    """
    Determine the appropriate bounce direction when the ball hits a brick.
    
    Args:
        ball_rect: Rectangle representing the ball's position and size
        brick_rect: Rectangle representing the brick's position and size
        
    Returns:
        String indicating the bounce direction ('horizontal' or 'vertical')
    """
    # Calculate the overlap in both directions
    overlap_x = min(ball_rect.right - brick_rect.left, brick_rect.right - ball_rect.left)
    overlap_y = min(ball_rect.bottom - brick_rect.top, brick_rect.bottom - ball_rect.top)
    
    # Determine which axis had the smaller overlap
    if overlap_x < overlap_y:
        # Horizontal collision
        return 'horizontal'
    else:
        # Vertical collision
        return 'vertical'
"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure logic functions for detecting collisions
between game entities and determining appropriate responses.
"""

import pygame
from typing import Any


def check_collision(obj1: Any, obj2: Any) -> bool:
    """
    Check if two objects collide based on their rectangular bounds.
    
    Args:
        obj1: First object with a rect attribute (pygame.Rect)
        obj2: Second object with a rect attribute (pygame.Rect)
        
    Returns:
        True if the objects' rectangles overlap, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_paddle_collision(ball: Any, paddle: Any) -> str:
    """
    Determine the bounce direction when the ball hits the paddle.
    
    Args:
        ball: The ball object with rect attribute
        paddle: The paddle object with rect attribute
        
    Returns:
        String indicating bounce direction ('horizontal' or 'vertical')
    """
    # Check if ball is colliding with paddle
    if check_collision(ball, paddle):
        # Calculate relative position of ball to paddle center
        paddle_center = paddle.rect.centerx
        ball_center = ball.rect.centerx
        
        # If ball hits the sides of the paddle, bounce horizontally
        if ball_center < paddle.rect.left or ball_center > paddle.rect.right:
            return 'horizontal'
        else:
            # If ball hits the top or bottom, bounce vertically
            return 'vertical'
    
    return ''


def handle_ball_brick_collision(ball: Any, brick: Any) -> str:
    """
    Determine the bounce direction when the ball hits a brick.
    
    Args:
        ball: The ball object with rect attribute
        brick: The brick object with rect attribute
        
    Returns:
        String indicating bounce direction ('horizontal' or 'vertical')
    """
    # Check if ball is colliding with brick
    if check_collision(ball, brick):
        # Calculate overlap on both axes
        overlap_x = min(ball.rect.right - brick.rect.left, brick.rect.right - ball.rect.left)
        overlap_y = min(ball.rect.bottom - brick.rect.top, brick.rect.bottom - ball.rect.top)
        
        # Determine which axis has less overlap (i.e., which side was hit)
        if overlap_x < overlap_y:
            return 'horizontal'
        else:
            return 'vertical'
    
    return ''
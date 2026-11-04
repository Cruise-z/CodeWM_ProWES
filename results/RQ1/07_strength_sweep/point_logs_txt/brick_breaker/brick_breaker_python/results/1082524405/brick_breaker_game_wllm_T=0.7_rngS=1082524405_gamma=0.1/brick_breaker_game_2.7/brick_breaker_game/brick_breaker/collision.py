"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between game objects
and determining appropriate responses based on the collision type.
"""

import pygame
from typing import Any


def check_collision(obj1: Any, obj2: Any) -> bool:
    """
    Check if two game objects collide based on their rectangular bounds.
    
    This function performs a simple axis-aligned bounding box (AABB) collision
    detection between two objects that have a 'rect' attribute with x, y, width,
    and height properties.
    
    Args:
        obj1: First game object with a rect attribute
        obj2: Second game object with a rect attribute
        
    Returns:
        True if the objects' rectangles intersect, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_paddle_collision(ball: Any, paddle: Any) -> str:
    """
    Determine the appropriate bounce direction when the ball hits the paddle.
    
    Args:
        ball: The ball object with a rect attribute
        paddle: The paddle object with a rect attribute
        
    Returns:
        String indicating the bounce direction ('horizontal', 'vertical', or 'none')
    """
    # Check if ball and paddle are colliding
    if not check_collision(ball, paddle):
        return 'none'
    
    # Calculate the relative position of the ball to the paddle
    ball_center_x = ball.rect.centerx
    paddle_center_x = paddle.rect.centerx
    
    # If the ball hits the center of the paddle, bounce vertically
    if abs(ball_center_x - paddle_center_x) < paddle.rect.width / 4:
        return 'vertical'
    
    # If the ball hits the sides of the paddle, bounce horizontally
    return 'horizontal'


def handle_ball_brick_collision(ball: Any, brick: Any) -> str:
    """
    Determine the appropriate bounce direction when the ball hits a brick.
    
    Args:
        ball: The ball object with a rect attribute
        brick: The brick object with a rect attribute
        
    Returns:
        String indicating the bounce direction ('horizontal', 'vertical', or 'none')
    """
    # Check if ball and brick are colliding
    if not check_collision(ball, brick):
        return 'none'
    
    # Calculate the overlap in both dimensions
    dx = ball.rect.centerx - brick.rect.centerx
    dy = ball.rect.centery - brick.rect.centery
    abs_dx = abs(dx)
    abs_dy = abs(dy)
    
    # Determine which side was hit based on the overlap
    if abs_dx > abs_dy:
        # Hit from left or right
        return 'horizontal'
    else:
        # Hit from top or bottom
        return 'vertical'
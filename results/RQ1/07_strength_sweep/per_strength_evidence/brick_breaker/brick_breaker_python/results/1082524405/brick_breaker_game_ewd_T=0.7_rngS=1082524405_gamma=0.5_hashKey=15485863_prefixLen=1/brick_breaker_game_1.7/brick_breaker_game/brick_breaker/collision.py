"""
Collision detection and response rules for the brick breaker game.

This module contains pure functions for detecting collisions between game objects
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
    Determine the type of collision response when ball hits paddle.
    
    Args:
        ball_rect: Rectangle representing the ball's position and size
        paddle_rect: Rectangle representing the paddle's position and size
        
    Returns:
        String indicating the collision type ('horizontal', 'vertical', or 'none')
    """
    # Check if ball is colliding with paddle
    if not check_collision(ball_rect, paddle_rect):
        return 'none'
    
    # Determine collision side based on relative positions
    # Calculate centers
    ball_center_x = ball_rect.centerx
    paddle_center_x = paddle_rect.centerx
    
    # Simple logic: if ball hits paddle on the side, bounce horizontally
    # If ball hits paddle on top/bottom, bounce vertically
    if abs(ball_rect.bottom - paddle_rect.top) < 10 and ball_rect.bottom > paddle_rect.top:
        return 'vertical'
    elif abs(ball_rect.top - paddle_rect.bottom) < 10 and ball_rect.top < paddle_rect.bottom:
        return 'vertical'
    else:
        return 'horizontal'


def handle_ball_brick_collision(ball_rect: pygame.Rect, brick_rect: pygame.Rect) -> str:
    """
    Determine the type of collision response when ball hits brick.
    
    Args:
        ball_rect: Rectangle representing the ball's position and size
        brick_rect: Rectangle representing the brick's position and size
        
    Returns:
        String indicating the collision type ('horizontal', 'vertical', or 'none')
    """
    # Check if ball is colliding with brick
    if not check_collision(ball_rect, brick_rect):
        return 'none'
    
    # Determine collision side based on relative positions
    # Calculate centers
    ball_center_x = ball_rect.centerx
    ball_center_y = ball_rect.centery
    brick_center_x = brick_rect.centerx
    brick_center_y = brick_rect.centery
    
    # Calculate distances from ball center to brick edges
    left_distance = abs(ball_center_x - brick_rect.left)
    right_distance = abs(ball_center_x - brick_rect.right)
    top_distance = abs(ball_center_y - brick_rect.top)
    bottom_distance = abs(ball_center_y - brick_rect.bottom)
    
    # Find minimum distance to determine collision side
    min_distance = min(left_distance, right_distance, top_distance, bottom_distance)
    
    # Determine if collision was on horizontal or vertical side
    if min_distance == left_distance or min_distance == right_distance:
        return 'horizontal'
    else:
        return 'vertical'
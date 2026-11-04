"""
Collision detection and response rules for the brick breaker game.

This module provides pure collision detection functions used by the game logic
to determine when objects intersect and how to respond to those collisions.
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


def handle_ball_paddle_collision(ball_rect: pygame.Rect, paddle_rect: pygame.Rect) -> tuple[bool, bool]:
    """
    Determine collision response for ball and paddle.
    
    Args:
        ball_rect: Rectangle representing the ball
        paddle_rect: Rectangle representing the paddle
        
    Returns:
        Tuple of (horizontal_bounce, vertical_bounce) indicating which directions to reverse
    """
    # Check if ball and paddle are colliding
    if not check_collision(ball_rect, paddle_rect):
        return False, False
    
    # Calculate overlap amounts
    left_overlap = ball_rect.right - paddle_rect.left
    right_overlap = paddle_rect.right - ball_rect.left
    top_overlap = ball_rect.bottom - paddle_rect.top
    bottom_overlap = paddle_rect.bottom - ball_rect.top
    
    # Find the smallest overlap to determine collision side
    min_overlap = min(left_overlap, right_overlap, top_overlap, bottom_overlap)
    
    # Determine bounce direction based on smallest overlap
    if min_overlap == top_overlap or min_overlap == bottom_overlap:
        # Vertical collision (top or bottom of paddle)
        return False, True
    else:
        # Horizontal collision (side of paddle)
        return True, False


def handle_ball_brick_collision(ball_rect: pygame.Rect, brick_rect: pygame.Rect) -> tuple[bool, bool]:
    """
    Determine collision response for ball and brick.
    
    Args:
        ball_rect: Rectangle representing the ball
        brick_rect: Rectangle representing the brick
        
    Returns:
        Tuple of (horizontal_bounce, vertical_bounce) indicating which directions to reverse
    """
    # Check if ball and brick are colliding
    if not check_collision(ball_rect, brick_rect):
        return False, False
    
    # Calculate overlap amounts
    left_overlap = ball_rect.right - brick_rect.left
    right_overlap = brick_rect.right - ball_rect.left
    top_overlap = ball_rect.bottom - brick_rect.top
    bottom_overlap = brick_rect.bottom - ball_rect.top
    
    # Find the smallest overlap to determine collision side
    min_overlap = min(left_overlap, right_overlap, top_overlap, bottom_overlap)
    
    # Determine bounce direction based on smallest overlap
    if min_overlap == top_overlap or min_overlap == bottom_overlap:
        # Vertical collision (top or bottom of brick)
        return False, True
    else:
        # Horizontal collision (side of brick)
        return True, False
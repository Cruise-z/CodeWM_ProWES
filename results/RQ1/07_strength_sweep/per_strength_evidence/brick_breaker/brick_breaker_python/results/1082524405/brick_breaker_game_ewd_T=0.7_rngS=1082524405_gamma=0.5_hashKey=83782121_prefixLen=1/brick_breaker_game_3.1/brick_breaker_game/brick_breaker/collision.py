"""
Collision detection and response logic for the Brick Breaker game.

This module provides pure collision rules used by the game engine
to determine interactions between game entities.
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
        True if the rectangles collide, False otherwise
    """
    return rect1.colliderect(rect2)


def handle_ball_paddle_collision(ball_rect: pygame.Rect, paddle_rect: pygame.Rect) -> tuple[bool, bool]:
    """
    Determine collision response between ball and paddle.

    Args:
        ball_rect: Rectangle representing the ball
        paddle_rect: Rectangle representing the paddle

    Returns:
        Tuple of (horizontal_bounce, vertical_bounce) indicating which directions to bounce
    """
    # Check if ball is colliding with paddle
    if not check_collision(ball_rect, paddle_rect):
        return False, False
    
    # Determine bounce direction based on where ball hits paddle
    # Horizontal bounce if ball hits side of paddle
    horizontal_bounce = False
    vertical_bounce = False
    
    # Ball hits top of paddle
    if ball_rect.bottom <= paddle_rect.top + 10 and ball_rect.centery > paddle_rect.centery:
        vertical_bounce = True
    # Ball hits side of paddle
    elif ball_rect.right <= paddle_rect.left + 10 or ball_rect.left >= paddle_rect.right - 10:
        horizontal_bounce = True
    # Ball hits bottom of paddle (default case)
    else:
        vertical_bounce = True
    
    return horizontal_bounce, vertical_bounce


def handle_ball_brick_collision(ball_rect: pygame.Rect, brick_rect: pygame.Rect) -> tuple[bool, bool]:
    """
    Determine collision response between ball and brick.

    Args:
        ball_rect: Rectangle representing the ball
        brick_rect: Rectangle representing the brick

    Returns:
        Tuple of (horizontal_bounce, vertical_bounce) indicating which directions to bounce
    """
    # Check if ball is colliding with brick
    if not check_collision(ball_rect, brick_rect):
        return False, False
    
    # Determine bounce direction based on overlap
    horizontal_bounce = False
    vertical_bounce = False
    
    # Calculate overlap in both directions
    overlap_x = min(ball_rect.right - brick_rect.left, brick_rect.right - ball_rect.left)
    overlap_y = min(ball_rect.bottom - brick_rect.top, brick_rect.bottom - ball_rect.top)
    
    # Determine which axis has smaller overlap (this indicates the primary collision side)
    if overlap_x < overlap_y:
        # Collision on left or right side
        horizontal_bounce = True
    else:
        # Collision on top or bottom side
        vertical_bounce = True
    
    return horizontal_bounce, vertical_bounce
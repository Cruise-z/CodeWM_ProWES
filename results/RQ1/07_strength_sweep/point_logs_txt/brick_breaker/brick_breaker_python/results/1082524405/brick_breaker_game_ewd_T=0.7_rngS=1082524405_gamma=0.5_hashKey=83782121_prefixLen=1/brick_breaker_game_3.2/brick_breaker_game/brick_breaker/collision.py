"""
Collision detection and response logic for the Brick Breaker game.

This module provides pure collision rules used by the game engine
to determine when objects intersect and how to respond to those collisions.
"""

import pygame
from typing import Tuple, Union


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


def handle_ball_paddle_collision(ball_rect: pygame.Rect, paddle_rect: pygame.Rect) -> Tuple[bool, bool]:
    """
    Handle collision between ball and paddle.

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
    # Simple horizontal bounce if ball hits paddle side
    horizontal_bounce = False
    vertical_bounce = False
    
    # Ball hits top of paddle - bounce up
    if ball_rect.bottom >= paddle_rect.top and ball_rect.top <= paddle_rect.top:
        vertical_bounce = True
    # Ball hits bottom of paddle - bounce down
    elif ball_rect.top <= paddle_rect.bottom and ball_rect.bottom >= paddle_rect.bottom:
        vertical_bounce = True
    # Ball hits side of paddle - bounce horizontally
    elif ball_rect.right >= paddle_rect.left and ball_rect.left <= paddle_rect.right:
        horizontal_bounce = True
    
    return horizontal_bounce, vertical_bounce


def handle_ball_brick_collision(ball_rect: pygame.Rect, brick_rect: pygame.Rect) -> Tuple[bool, bool]:
    """
    Handle collision between ball and brick.

    Args:
        ball_rect: Rectangle representing the ball
        brick_rect: Rectangle representing the brick

    Returns:
        Tuple of (horizontal_bounce, vertical_bounce) indicating which directions to bounce
    """
    # Check if ball is colliding with brick
    if not check_collision(ball_rect, brick_rect):
        return False, False
    
    # Determine bounce direction based on collision side
    horizontal_bounce = False
    vertical_bounce = False
    
    # Calculate overlap on each axis
    overlap_x = min(ball_rect.right - brick_rect.left, brick_rect.right - ball_rect.left)
    overlap_y = min(ball_rect.bottom - brick_rect.top, brick_rect.bottom - ball_rect.top)
    
    # Determine which axis has smaller overlap - that's the collision side
    if overlap_x < overlap_y:
        # Horizontal collision (left or right side)
        horizontal_bounce = True
    else:
        # Vertical collision (top or bottom)
        vertical_bounce = True
    
    return horizontal_bounce, vertical_bounce
"""Collision detection and response rules for the brick breaker game."""

import pygame
from typing import Union


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """Check if two rectangles are colliding.
    
    Args:
        rect1: First rectangle to check
        rect2: Second rectangle to check
        
    Returns:
        bool: True if rectangles are colliding, False otherwise
    """
    return rect1.colliderect(rect2)


def handle_ball_brick_collision(ball_rect: pygame.Rect, brick_rect: pygame.Rect) -> tuple[bool, bool]:
    """Determine how a ball should bounce off a brick based on collision.
    
    Args:
        ball_rect: Rectangle representing the ball's position and size
        brick_rect: Rectangle representing the brick's position and size
        
    Returns:
        tuple[bool, bool]: (horizontal_bounce, vertical_bounce) - whether to bounce 
        horizontally and vertically
    """
    # Calculate overlap distances on each axis
    dx = ball_rect.centerx - brick_rect.centerx
    dy = ball_rect.centery - brick_rect.centery
    
    # Calculate half-widths and half-heights
    ball_half_width = ball_rect.width / 2
    ball_half_height = ball_rect.height / 2
    brick_half_width = brick_rect.width / 2
    brick_half_height = brick_rect.height / 2
    
    # Calculate overlap on each axis
    overlap_x = ball_half_width + brick_half_width - abs(dx)
    overlap_y = ball_half_height + brick_half_height - abs(dy)
    
    # Determine which axis had less penetration
    if overlap_x >= overlap_y:
        # Vertical collision
        return False, True
    else:
        # Horizontal collision
        return True, False


def handle_ball_paddle_collision(ball_rect: pygame.Rect, paddle_rect: pygame.Rect) -> tuple[bool, bool]:
    """Determine how a ball should bounce off a paddle based on collision.
    
    Args:
        ball_rect: Rectangle representing the ball's position and size
        paddle_rect: Rectangle representing the paddle's position and size
        
    Returns:
        tuple[bool, bool]: (horizontal_bounce, vertical_bounce) - whether to bounce 
        horizontally and vertically
    """
    # Calculate overlap distances on each axis
    dx = ball_rect.centerx - paddle_rect.centerx
    dy = ball_rect.centery - paddle_rect.centery
    
    # Calculate half-widths and half-heights
    ball_half_width = ball_rect.width / 2
    ball_half_height = ball_rect.height / 2
    paddle_half_width = paddle_rect.width / 2
    paddle_half_height = paddle_rect.height / 2
    
    # Calculate overlap on each axis
    overlap_x = ball_half_width + paddle_half_width - abs(dx)
    overlap_y = ball_half_height + paddle_half_height - abs(dy)
    
    # Determine which axis had less penetration
    if overlap_x >= overlap_y:
        # Vertical collision (bounce up)
        return False, True
    else:
        # Horizontal collision
        return True, False
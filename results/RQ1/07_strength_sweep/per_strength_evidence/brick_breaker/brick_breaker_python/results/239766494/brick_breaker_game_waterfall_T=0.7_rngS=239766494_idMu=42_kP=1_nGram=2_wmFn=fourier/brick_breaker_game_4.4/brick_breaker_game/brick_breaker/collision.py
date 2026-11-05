"""Collision detection and response rules for the brick breaker game."""

import pygame
from typing import Tuple


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """Check if two rectangles collide.
    
    Args:
        rect1: First rectangle.
        rect2: Second rectangle.
        
    Returns:
        True if the rectangles collide, False otherwise.
    """
    return rect1.colliderect(rect2)


def handle_ball_paddle_collision(ball_rect: pygame.Rect, paddle_rect: pygame.Rect) -> Tuple[bool, bool]:
    """Handle collision between ball and paddle.
    
    Args:
        ball_rect: Rectangle representing the ball.
        paddle_rect: Rectangle representing the paddle.
        
    Returns:
        Tuple of (horizontal_bounce, vertical_bounce) indicating which direction to bounce.
    """
    # Check if ball hits paddle
    if check_collision(ball_rect, paddle_rect):
        # Calculate overlap on both axes
        overlap_x = min(ball_rect.right - paddle_rect.left, paddle_rect.right - ball_rect.left)
        overlap_y = min(ball_rect.bottom - paddle_rect.top, paddle_rect.bottom - ball_rect.top)
        
        # Determine bounce direction based on overlap
        if overlap_x >= overlap_y:
            # Horizontal collision (bounce vertically)
            return False, True
        else:
            # Vertical collision (bounce horizontally)
            return True, False
    
    return False, False


def handle_ball_brick_collision(ball_rect: pygame.Rect, brick_rect: pygame.Rect) -> Tuple[bool, bool]:
    """Handle collision between ball and brick.
    
    Args:
        ball_rect: Rectangle representing the ball.
        brick_rect: Rectangle representing the brick.
        
    Returns:
        Tuple of (horizontal_bounce, vertical_bounce) indicating which direction to bounce.
    """
    # Check if ball hits brick
    if check_collision(ball_rect, brick_rect):
        # Calculate overlap on both axes
        overlap_x = min(ball_rect.right - brick_rect.left, brick_rect.right - ball_rect.left)
        overlap_y = min(ball_rect.bottom - brick_rect.top, brick_rect.bottom - ball_rect.top)
        
        # Determine bounce direction based on overlap
        if overlap_x >= overlap_y:
            # Horizontal collision (bounce vertically)
            return False, True
        else:
            # Vertical collision (bounce horizontally)
            return True, False
    
    return False, False
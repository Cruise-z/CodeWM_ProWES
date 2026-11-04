"""Collision detection and response rules for the brick breaker game."""

from typing import Any
from pygame import Rect


def check_collision(rect1: Rect, rect2: Rect) -> bool:
    """Check if two rectangles collide.
    
    Args:
        rect1: First rectangle
        rect2: Second rectangle
        
    Returns:
        True if the rectangles collide, False otherwise
    """
    return rect1.colliderect(rect2)


def handle_ball_paddle_collision(ball_rect: Rect, paddle_rect: Rect) -> tuple[bool, bool]:
    """Handle collision between ball and paddle.
    
    Args:
        ball_rect: Rectangle representing the ball
        paddle_rect: Rectangle representing the paddle
        
    Returns:
        Tuple of (horizontal_bounce, vertical_bounce) indicating which axes to bounce
    """
    # Check if ball hits paddle from top
    if ball_rect.bottom >= paddle_rect.top and ball_rect.top <= paddle_rect.top:
        # Check if ball is moving downward
        if ball_rect.bottom > paddle_rect.top:
            return False, True
            
    return False, False


def handle_ball_brick_collision(ball_rect: Rect, brick_rect: Rect) -> tuple[bool, bool]:
    """Handle collision between ball and brick.
    
    Args:
        ball_rect: Rectangle representing the ball
        brick_rect: Rectangle representing the brick
        
    Returns:
        Tuple of (horizontal_bounce, vertical_bounce) indicating which axes to bounce
    """
    # Calculate overlap on both axes
    dx = ball_rect.centerx - brick_rect.centerx
    dy = ball_rect.centery - brick_rect.centery
    
    # Calculate half-widths and half-heights
    ball_half_width = ball_rect.width // 2
    ball_half_height = ball_rect.height // 2
    brick_half_width = brick_rect.width // 2
    brick_half_height = brick_rect.height // 2
    
    # Calculate minimum translation distances
    left = brick_half_width + ball_half_width + dx
    right = brick_half_width + ball_half_width - dx
    top = brick_half_height + ball_half_height + dy
    bottom = brick_half_height + ball_half_height - dy
    
    # Find the smallest translation distance
    if left < right and left < top and left < bottom:
        return True, False
    elif right < top and right < bottom:
        return True, False
    elif top < bottom:
        return False, True
    else:
        return False, True
"""Collision detection and response rules for the Brick Breaker game."""

import pygame
from typing import Tuple


def check_collision(rect1: Tuple[int, int, int, int], 
                   rect2: Tuple[int, int, int, int]) -> bool:
    """Check if two rectangles collide.
    
    Args:
        rect1: Tuple of (x, y, width, height) for the first rectangle
        rect2: Tuple of (x, y, width, height) for the second rectangle
        
    Returns:
        bool: True if the rectangles overlap, False otherwise
    """
    x1, y1, w1, h1 = rect1
    x2, y2, w2, h2 = rect2
    
    # Check if rectangles overlap
    return (x1 < x2 + w2 and
            x1 + w1 > x2 and
            y1 < y2 + h2 and
            y1 + h1 > y2)


def handle_ball_paddle_collision(ball_rect: pygame.Rect, 
                               paddle_rect: pygame.Rect) -> str:
    """Determine how the ball should bounce off the paddle.
    
    Args:
        ball_rect: Rectangle representing the ball's position and size
        paddle_rect: Rectangle representing the paddle's position and size
        
    Returns:
        str: Direction of bounce ('horizontal', 'vertical', or 'none')
    """
    # Check if ball is colliding with paddle
    if not ball_rect.colliderect(paddle_rect):
        return 'none'
    
    # Calculate the overlap on each axis
    dx = ball_rect.centerx - paddle_rect.centerx
    dy = ball_rect.centery - paddle_rect.centery
    
    # Determine bounce direction based on where the ball hits the paddle
    if abs(dx) > abs(dy):
        # Horizontal bounce (side hit)
        return 'horizontal'
    else:
        # Vertical bounce (top/bottom hit)
        return 'vertical'


def handle_ball_brick_collision(ball_rect: pygame.Rect, 
                              brick_rect: pygame.Rect) -> str:
    """Determine how the ball should bounce off a brick.
    
    Args:
        ball_rect: Rectangle representing the ball's position and size
        brick_rect: Rectangle representing the brick's position and size
        
    Returns:
        str: Direction of bounce ('horizontal', 'vertical', or 'none')
    """
    # Check if ball is colliding with brick
    if not ball_rect.colliderect(brick_rect):
        return 'none'
    
    # Calculate the overlap on each axis
    dx = ball_rect.centerx - brick_rect.centerx
    dy = ball_rect.centery - brick_rect.centery
    
    # Determine bounce direction based on where the ball hits the brick
    if abs(dx) > abs(dy):
        # Horizontal bounce (side hit)
        return 'horizontal'
    else:
        # Vertical bounce (top/bottom hit)
        return 'vertical'
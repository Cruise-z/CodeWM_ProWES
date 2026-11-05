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


def handle_ball_paddle_collision(ball: pygame.Rect, paddle: pygame.Rect) -> Tuple[bool, bool]:
    """Handle collision between ball and paddle.
    
    Args:
        ball: Ball rectangle.
        paddle: Paddle rectangle.
        
    Returns:
        Tuple of (horizontal_bounce, vertical_bounce) indicating which direction to bounce.
    """
    # Check if ball hits paddle
    if check_collision(ball, paddle):
        # Calculate relative position of ball to paddle center
        paddle_center = paddle.centerx
        ball_center = ball.centerx
        
        # Determine bounce direction
        horizontal_bounce = False
        vertical_bounce = True
        
        # If ball hits paddle side, bounce horizontally
        if abs(ball.bottom - paddle.top) < 10 or abs(ball.top - paddle.bottom) < 10:
            horizontal_bounce = True
            
        return horizontal_bounce, vertical_bounce
    
    return False, False


def handle_ball_brick_collision(ball: pygame.Rect, brick: pygame.Rect) -> Tuple[bool, bool]:
    """Handle collision between ball and brick.
    
    Args:
        ball: Ball rectangle.
        brick: Brick rectangle.
        
    Returns:
        Tuple of (horizontal_bounce, vertical_bounce) indicating which direction to bounce.
    """
    if check_collision(ball, brick):
        # Determine collision side
        horizontal_bounce = False
        vertical_bounce = False
        
        # Calculate overlap on each axis
        overlap_x = min(abs(ball.right - brick.left), abs(ball.left - brick.right))
        overlap_y = min(abs(ball.bottom - brick.top), abs(ball.top - brick.bottom))
        
        # Determine bounce direction based on overlap
        if overlap_x < overlap_y:
            horizontal_bounce = True
        else:
            vertical_bounce = True
            
        return horizontal_bounce, vertical_bounce
    
    return False, False
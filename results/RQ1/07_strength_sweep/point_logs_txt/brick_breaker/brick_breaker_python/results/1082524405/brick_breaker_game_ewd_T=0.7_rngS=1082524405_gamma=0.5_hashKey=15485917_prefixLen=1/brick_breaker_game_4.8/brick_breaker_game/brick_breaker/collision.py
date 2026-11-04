"""
Collision detection and response rules for the brick breaker game.

This module contains pure functions for detecting collisions between
game entities and determining appropriate responses.
"""

import pygame
from typing import Tuple


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """
    Check if two rectangles intersect.
    
    Args:
        rect1: First rectangle to check
        rect2: Second rectangle to check
        
    Returns:
        True if the rectangles intersect, False otherwise
    """
    return rect1.colliderect(rect2)


def handle_ball_paddle_collision(ball_rect: pygame.Rect, paddle_rect: pygame.Rect) -> Tuple[bool, bool]:
    """
    Determine collision response between ball and paddle.
    
    Args:
        ball_rect: Rectangle representing the ball's position and size
        paddle_rect: Rectangle representing the paddle's position and size
        
    Returns:
        Tuple of (horizontal_bounce, vertical_bounce) indicating which directions
        the ball should bounce
    """
    # Check if ball hits paddle
    if check_collision(ball_rect, paddle_rect):
        # Determine if collision is from top (vertical bounce)
        # This creates a more natural bouncing effect
        vertical_bounce = ball_rect.bottom <= paddle_rect.top + 10
        horizontal_bounce = not vertical_bounce
        
        return horizontal_bounce, vertical_bounce
    
    return False, False


def handle_ball_brick_collision(ball_rect: pygame.Rect, brick_rect: pygame.Rect) -> Tuple[bool, bool]:
    """
    Determine collision response between ball and brick.
    
    Args:
        ball_rect: Rectangle representing the ball's position and size
        brick_rect: Rectangle representing the brick's position and size
        
    Returns:
        Tuple of (horizontal_bounce, vertical_bounce) indicating which directions
        the ball should bounce
    """
    # Check if ball hits brick
    if check_collision(ball_rect, brick_rect):
        # Determine collision side
        # Calculate overlap on both axes
        dx = ball_rect.centerx - brick_rect.centerx
        dy = ball_rect.centery - brick_rect.centery
        half_width = (ball_rect.width + brick_rect.width) / 2
        half_height = (ball_rect.height + brick_rect.height) / 2
        
        # Determine which side was hit based on overlap
        if abs(dx) * half_height < abs(dy) * half_width:
            # Hit from left or right
            horizontal_bounce = True
            vertical_bounce = False
        else:
            # Hit from top or bottom
            horizontal_bounce = False
            vertical_bounce = True
            
        return horizontal_bounce, vertical_bounce
    
    return False, False


def handle_wall_collisions(ball_rect: pygame.Rect, screen_width: int, screen_height: int) -> Tuple[bool, bool, bool]:
    """
    Handle collisions with screen boundaries.
    
    Args:
        ball_rect: Rectangle representing the ball's position and size
        screen_width: Width of the game screen
        screen_height: Height of the game screen
        
    Returns:
        Tuple of (left_collision, right_collision, top_collision, bottom_collision)
    """
    # Check wall collisions
    left_collision = ball_rect.left <= 0
    right_collision = ball_rect.right >= screen_width
    top_collision = ball_rect.top <= 0
    bottom_collision = ball_rect.bottom >= screen_height
    
    # Determine bounce directions
    horizontal_bounce = left_collision or right_collision
    vertical_bounce = top_collision or bottom_collision
    
    return horizontal_bounce, vertical_bounce, bottom_collision
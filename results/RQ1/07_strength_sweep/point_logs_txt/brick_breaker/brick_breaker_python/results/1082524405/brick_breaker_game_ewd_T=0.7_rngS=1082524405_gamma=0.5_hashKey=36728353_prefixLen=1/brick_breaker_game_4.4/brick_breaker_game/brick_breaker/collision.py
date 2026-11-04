"""Collision detection and response rules for the brick breaker game."""

import pygame
from typing import Union


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """Check if two rectangles intersect.
    
    Args:
        rect1 (pygame.Rect): The first rectangle.
        rect2 (pygame.Rect): The second rectangle.
        
    Returns:
        bool: True if the rectangles intersect, False otherwise.
    """
    return rect1.colliderect(rect2)


def handle_ball_brick_collision(ball_rect: pygame.Rect, brick_rect: pygame.Rect) -> tuple[bool, bool]:
    """Determine how the ball should bounce off a brick.
    
    Args:
        ball_rect (pygame.Rect): The rectangle representing the ball.
        brick_rect (pygame.Rect): The rectangle representing the brick.
        
    Returns:
        tuple[bool, bool]: A tuple containing (horizontal_bounce, vertical_bounce).
                           True means the ball should bounce in that direction.
    """
    # Calculate overlap amounts
    left_overlap = ball_rect.right - brick_rect.left
    right_overlap = brick_rect.right - ball_rect.left
    top_overlap = ball_rect.bottom - brick_rect.top
    bottom_overlap = brick_rect.bottom - ball_rect.top
    
    # Find the smallest overlap to determine the collision side
    min_horizontal = min(left_overlap, right_overlap)
    min_vertical = min(top_overlap, bottom_overlap)
    
    # Determine collision direction based on minimum overlap
    if min_horizontal < min_vertical:
        # Horizontal collision
        horizontal_bounce = True
        vertical_bounce = False
    else:
        # Vertical collision
        horizontal_bounce = False
        vertical_bounce = True
        
    return (horizontal_bounce, vertical_bounce)


def handle_ball_paddle_collision(ball_rect: pygame.Rect, paddle_rect: pygame.Rect) -> tuple[bool, bool]:
    """Determine how the ball should bounce off the paddle.
    
    Args:
        ball_rect (pygame.Rect): The rectangle representing the ball.
        paddle_rect (pygame.Rect): The rectangle representing the paddle.
        
    Returns:
        tuple[bool, bool]: A tuple containing (horizontal_bounce, vertical_bounce).
                           True means the ball should bounce in that direction.
    """
    # Calculate overlap amounts
    left_overlap = ball_rect.right - paddle_rect.left
    right_overlap = paddle_rect.right - ball_rect.left
    top_overlap = ball_rect.bottom - paddle_rect.top
    bottom_overlap = paddle_rect.bottom - ball_rect.top
    
    # Find the smallest overlap to determine the collision side
    min_horizontal = min(left_overlap, right_overlap)
    min_vertical = min(top_overlap, bottom_overlap)
    
    # Determine collision direction based on minimum overlap
    if min_horizontal < min_vertical:
        # Horizontal collision
        horizontal_bounce = True
        vertical_bounce = False
    else:
        # Vertical collision
        horizontal_bounce = False
        vertical_bounce = True
        
    return (horizontal_bounce, vertical_bounce)
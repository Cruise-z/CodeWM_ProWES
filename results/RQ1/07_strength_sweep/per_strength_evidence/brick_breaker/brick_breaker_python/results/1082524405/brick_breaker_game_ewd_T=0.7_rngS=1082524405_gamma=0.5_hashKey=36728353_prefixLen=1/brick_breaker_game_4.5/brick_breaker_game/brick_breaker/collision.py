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
    """Determine how the ball should bounce off a brick based on collision.
    
    Args:
        ball_rect (pygame.Rect): The rectangle representing the ball.
        brick_rect (pygame.Rect): The rectangle representing the brick.
        
    Returns:
        tuple[bool, bool]: A tuple containing (horizontal_bounce, vertical_bounce).
    """
    # Calculate overlap on both axes
    overlap_x = min(ball_rect.right - brick_rect.left, brick_rect.right - ball_rect.left)
    overlap_y = min(ball_rect.bottom - brick_rect.top, brick_rect.bottom - ball_rect.top)
    
    # Determine which axis had the smaller overlap
    if overlap_x < overlap_y:
        # Horizontal collision
        return (True, False)
    else:
        # Vertical collision
        return (False, True)


def handle_ball_paddle_collision(ball_rect: pygame.Rect, paddle_rect: pygame.Rect) -> tuple[bool, bool]:
    """Determine how the ball should bounce off the paddle.
    
    Args:
        ball_rect (pygame.Rect): The rectangle representing the ball.
        paddle_rect (pygame.Rect): The rectangle representing the paddle.
        
    Returns:
        tuple[bool, bool]: A tuple containing (horizontal_bounce, vertical_bounce).
    """
    # Calculate overlap on both axes
    overlap_x = min(ball_rect.right - paddle_rect.left, paddle_rect.right - ball_rect.left)
    overlap_y = min(ball_rect.bottom - paddle_rect.top, paddle_rect.bottom - ball_rect.top)
    
    # Determine which axis had the smaller overlap
    if overlap_x < overlap_y:
        # Horizontal collision
        return (True, False)
    else:
        # Vertical collision
        return (False, True)
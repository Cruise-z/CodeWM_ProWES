"""
Collision detection and response rules for the brick breaker game.

This module provides pure functions for detecting collisions between game objects
and handling their responses, without any side effects or game state modification.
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
    Determine the collision response for ball-paddle interaction.

    Args:
        ball_rect: Rectangle representing the ball's position and size
        paddle_rect: Rectangle representing the paddle's position and size

    Returns:
        A tuple of (horizontal_bounce, vertical_bounce) indicating which directions
        the ball should bounce
    """
    # Check if collision occurred
    if not check_collision(ball_rect, paddle_rect):
        return False, False
    
    # Determine bounce direction based on where the ball hits the paddle
    # Vertical bounce always occurs when ball hits paddle
    vertical_bounce = True
    
    # Horizontal bounce depends on where the ball hits the paddle
    # We'll make the ball bounce horizontally if it hits the sides of the paddle
    horizontal_bounce = False
    
    # Check if ball hit the top or bottom of the paddle
    if ball_rect.bottom <= paddle_rect.top + 5 or ball_rect.top >= paddle_rect.bottom - 5:
        # Hit top or bottom - vertical bounce only
        vertical_bounce = True
        horizontal_bounce = False
    else:
        # Hit the side - horizontal bounce
        vertical_bounce = True
        horizontal_bounce = True
    
    return horizontal_bounce, vertical_bounce


def handle_ball_brick_collision(ball_rect: pygame.Rect, brick_rect: pygame.Rect) -> Tuple[bool, bool]:
    """
    Determine the collision response for ball-brick interaction.

    Args:
        ball_rect: Rectangle representing the ball's position and size
        brick_rect: Rectangle representing the brick's position and size

    Returns:
        A tuple of (horizontal_bounce, vertical_bounce) indicating which directions
        the ball should bounce
    """
    # Check if collision occurred
    if not check_collision(ball_rect, brick_rect):
        return False, False
    
    # Determine bounce direction based on collision overlap
    # Calculate overlap in both directions
    overlap_x = min(ball_rect.right - brick_rect.left, brick_rect.right - ball_rect.left)
    overlap_y = min(ball_rect.bottom - brick_rect.top, brick_rect.bottom - ball_rect.top)
    
    # Decide bounce direction based on which axis has smaller overlap
    if overlap_x < overlap_y:
        # Horizontal collision (ball hit left or right side of brick)
        return True, False
    else:
        # Vertical collision (ball hit top or bottom of brick)
        return False, True
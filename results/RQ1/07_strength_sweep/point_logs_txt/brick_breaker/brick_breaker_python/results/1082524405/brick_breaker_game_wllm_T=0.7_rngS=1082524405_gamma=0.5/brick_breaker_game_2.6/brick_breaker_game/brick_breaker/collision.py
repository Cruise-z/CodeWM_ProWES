"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between game entities
and determining appropriate responses.
"""

import pygame
from typing import Tuple, Union


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """
    Check if two rectangles collide with each other.

    Args:
        rect1: First rectangle to check
        rect2: Second rectangle to check

    Returns:
        True if the rectangles collide, False otherwise
    """
    return rect1.colliderect(rect2)


def handle_ball_paddle_collision(ball_rect: pygame.Rect, paddle_rect: pygame.Rect) -> str:
    """
    Determine the collision response when the ball hits the paddle.

    Args:
        ball_rect: Rectangle representing the ball's position and size
        paddle_rect: Rectangle representing the paddle's position and size

    Returns:
        String indicating the type of bounce ('horizontal', 'vertical', or 'both')
    """
    # Calculate the center positions
    ball_center_x = ball_rect.centerx
    paddle_center_x = paddle_rect.centerx
    
    # Determine the side of the paddle the ball hit
    if ball_center_x < paddle_rect.left:
        # Ball hit the left side of the paddle
        return 'horizontal'
    elif ball_center_x > paddle_rect.right:
        # Ball hit the right side of the paddle
        return 'horizontal'
    else:
        # Ball hit the top or bottom of the paddle
        return 'vertical'


def handle_ball_brick_collision(ball_rect: pygame.Rect, brick_rect: pygame.Rect) -> str:
    """
    Determine the collision response when the ball hits a brick.

    Args:
        ball_rect: Rectangle representing the ball's position and size
        brick_rect: Rectangle representing the brick's position and size

    Returns:
        String indicating the type of bounce ('horizontal', 'vertical', or 'both')
    """
    # Calculate overlap distances on both axes
    dx = abs(ball_rect.centerx - brick_rect.centerx)
    dy = abs(ball_rect.centery - brick_rect.centery)
    
    # Calculate half sizes
    ball_half_width = ball_rect.width / 2
    ball_half_height = ball_rect.height / 2
    brick_half_width = brick_rect.width / 2
    brick_half_height = brick_rect.height / 2
    
    # Determine which axis had less overlap
    overlap_x = ball_half_width + brick_half_width - dx
    overlap_y = ball_half_height + brick_half_height - dy
    
    # Handle collision based on which axis had less overlap
    if overlap_x >= overlap_y:
        # Collision occurred on the vertical axis
        return 'vertical'
    else:
        # Collision occurred on the horizontal axis
        return 'horizontal'
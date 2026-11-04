"""
Collision detection and response rules for the brick breaker game.

This module contains pure functions for detecting collisions between game entities
and determining appropriate responses.
"""

import pygame
from typing import Union


def check_collision(rect_a: pygame.Rect, rect_b: pygame.Rect) -> bool:
    """
    Check if two rectangles collide.

    Args:
        rect_a: First rectangle to check
        rect_b: Second rectangle to check

    Returns:
        True if the rectangles overlap, False otherwise
    """
    return rect_a.colliderect(rect_b)


def handle_ball_paddle_collision(ball: 'Ball', paddle: 'Paddle') -> str:
    """
    Determine the bounce direction when the ball hits the paddle.

    Args:
        ball: The ball object
        paddle: The paddle object

    Returns:
        String indicating the bounce direction ('horizontal' or 'vertical')
    """
    # Calculate the relative position of the ball on the paddle
    ball_center_x = ball.rect.centerx
    paddle_center_x = paddle.rect.centerx
    
    # If the ball hits the center of the paddle, bounce vertically
    if abs(ball_center_x - paddle_center_x) < paddle.width / 4:
        return 'vertical'
    else:
        # Otherwise, bounce horizontally
        return 'horizontal'


def handle_ball_brick_collision(ball: 'Ball', brick: 'Brick') -> str:
    """
    Determine the bounce direction when the ball hits a brick.

    Args:
        ball: The ball object
        brick: The brick object

    Returns:
        String indicating the bounce direction ('horizontal' or 'vertical')
    """
    # Calculate the overlap in both directions
    overlap_x = min(ball.rect.right - brick.rect.left, brick.rect.right - ball.rect.left)
    overlap_y = min(ball.rect.bottom - brick.rect.top, brick.rect.bottom - ball.rect.top)
    
    # Determine which axis has less overlap
    if overlap_x < overlap_y:
        # Horizontal collision
        return 'horizontal'
    else:
        # Vertical collision
        return 'vertical'
"""
Collision detection and response rules for the brick breaker game.

This module contains pure functions for detecting collisions between
game entities and determining appropriate responses.
"""

import pygame
from typing import Union


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """
    Check if two rectangles collide.

    Args:
        rect1: First rectangle to check
        rect2: Second rectangle to check

    Returns:
        True if the rectangles overlap, False otherwise
    """
    return rect1.colliderect(rect2)


def handle_ball_paddle_collision(ball: 'Ball', paddle: 'Paddle') -> str:
    """
    Handle collision between ball and paddle.

    Args:
        ball: The ball object
        paddle: The paddle object

    Returns:
        String indicating the bounce direction ('horizontal' or 'vertical')
    """
    # Simple vertical bounce when hitting the paddle
    return 'vertical'


def handle_ball_brick_collision(ball: 'Ball', brick: 'Brick') -> str:
    """
    Handle collision between ball and brick.

    Args:
        ball: The ball object
        brick: The brick object

    Returns:
        String indicating the bounce direction ('horizontal' or 'vertical')
    """
    # Determine bounce direction based on where the ball hits the brick
    # Simple implementation: bounce vertically if hit from top/bottom,
    # horizontally if hit from sides
    if ball.rect.centerx < brick.rect.left or ball.rect.centerx > brick.rect.right:
        return 'horizontal'
    else:
        return 'vertical'
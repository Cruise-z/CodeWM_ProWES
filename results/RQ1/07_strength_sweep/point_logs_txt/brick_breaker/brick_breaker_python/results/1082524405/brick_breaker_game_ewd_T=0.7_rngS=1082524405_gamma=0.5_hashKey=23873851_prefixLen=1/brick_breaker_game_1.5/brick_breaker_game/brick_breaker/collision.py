"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between
game entities and determining appropriate responses.
"""

import pygame
from typing import Tuple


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


def handle_ball_paddle_collision(ball_rect: pygame.Rect, paddle_rect: pygame.Rect) -> Tuple[bool, bool]:
    """
    Determine collision response for ball-paddle interaction.

    Args:
        ball_rect: Rectangle representing the ball's position and size
        paddle_rect: Rectangle representing the paddle's position and size

    Returns:
        A tuple of (horizontal_bounce, vertical_bounce) indicating
        which directions the ball's velocity should reverse
    """
    # Check if ball is colliding with paddle
    if not check_collision(ball_rect, paddle_rect):
        return False, False

    # Calculate overlap on both axes
    dx = ball_rect.centerx - paddle_rect.centerx
    dy = ball_rect.centery - paddle_rect.centery

    # Simple collision response - bounce vertically when hitting paddle
    # Horizontal bounce depends on where the ball hits the paddle
    return False, True


def handle_ball_brick_collision(ball_rect: pygame.Rect, brick_rect: pygame.Rect) -> Tuple[bool, bool]:
    """
    Determine collision response for ball-brick interaction.

    Args:
        ball_rect: Rectangle representing the ball's position and size
        brick_rect: Rectangle representing the brick's position and size

    Returns:
        A tuple of (horizontal_bounce, vertical_bounce) indicating
        which directions the ball's velocity should reverse
    """
    # Check if ball is colliding with brick
    if not check_collision(ball_rect, brick_rect):
        return False, False

    # Calculate overlap on both axes
    dx = ball_rect.centerx - brick_rect.centerx
    dy = ball_rect.centery - brick_rect.centery

    # Simple collision response - bounce in the direction of the smaller overlap
    if abs(dx) > abs(dy):
        # Hit from left or right
        return True, False
    else:
        # Hit from top or bottom
        return False, True
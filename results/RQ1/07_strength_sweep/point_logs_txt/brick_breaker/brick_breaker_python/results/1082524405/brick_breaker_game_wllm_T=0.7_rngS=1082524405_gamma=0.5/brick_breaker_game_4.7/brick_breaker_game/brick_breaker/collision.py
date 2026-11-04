"""
Collision detection and response logic for the Brick Breaker game.

This module contains pure collision rules used for detecting collisions
between game entities and determining appropriate responses.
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


def calculate_bounce_direction(ball_rect: pygame.Rect, object_rect: pygame.Rect) -> Tuple[bool, bool]:
    """
    Calculate the bounce direction based on how the ball hits an object.

    Args:
        ball_rect: Rectangle representing the ball's position and size
        object_rect: Rectangle representing the object's position and size

    Returns:
        A tuple of (horizontal_bounce, vertical_bounce) where each boolean
        indicates whether to reverse that component of the ball's velocity
    """
    # Calculate the center points of both rectangles
    ball_center_x = ball_rect.centerx
    ball_center_y = ball_rect.centery
    object_center_x = object_rect.centerx
    object_center_y = object_rect.centery

    # Calculate the overlap in x and y directions
    overlap_x = min(ball_rect.right, object_rect.right) - max(ball_rect.left, object_rect.left)
    overlap_y = min(ball_rect.bottom, object_rect.bottom) - max(ball_rect.top, object_rect.top)

    # Determine which axis has the smallest overlap
    if overlap_x >= overlap_y:
        # Vertical collision (ball hit top or bottom of object)
        return False, True
    else:
        # Horizontal collision (ball hit side of object)
        return True, False
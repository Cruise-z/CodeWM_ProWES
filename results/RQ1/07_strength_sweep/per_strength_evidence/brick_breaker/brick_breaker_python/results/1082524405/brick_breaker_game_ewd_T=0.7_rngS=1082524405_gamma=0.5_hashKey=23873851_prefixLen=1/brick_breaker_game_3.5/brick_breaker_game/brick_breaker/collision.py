"""Collision detection and response logic for the Brick Breaker game."""

import pygame
from typing import Tuple, Union


def check_collision(obj1: pygame.Rect, obj2: pygame.Rect) -> bool:
    """Check if two rectangles collide.

    Args:
        obj1: First rectangle (pygame.Rect).
        obj2: Second rectangle (pygame.Rect).

    Returns:
        bool: True if the rectangles collide, False otherwise.
    """
    return obj1.colliderect(obj2)


def handle_ball_paddle_collision(ball: pygame.Rect, paddle: pygame.Rect) -> str:
    """Determine the direction to bounce the ball after collision with paddle.

    Args:
        ball: The ball's rectangle.
        paddle: The paddle's rectangle.

    Returns:
        str: The direction to bounce ('horizontal' or 'vertical').
    """
    # Calculate the overlap on each axis
    overlap_x = min(ball.right, paddle.right) - max(ball.left, paddle.left)
    overlap_y = min(ball.bottom, paddle.bottom) - max(ball.top, paddle.top)

    # Determine which axis has less overlap
    if overlap_x >= overlap_y:
        # Horizontal collision
        return 'horizontal'
    else:
        # Vertical collision
        return 'vertical'


def handle_ball_brick_collision(ball: pygame.Rect, brick: pygame.Rect) -> str:
    """Determine the direction to bounce the ball after collision with brick.

    Args:
        ball: The ball's rectangle.
        brick: The brick's rectangle.

    Returns:
        str: The direction to bounce ('horizontal' or 'vertical').
    """
    # Calculate the overlap on each axis
    overlap_x = min(ball.right, brick.right) - max(ball.left, brick.left)
    overlap_y = min(ball.bottom, brick.bottom) - max(ball.top, brick.top)

    # Determine which axis has less overlap
    if overlap_x >= overlap_y:
        # Horizontal collision
        return 'horizontal'
    else:
        # Vertical collision
        return 'vertical'
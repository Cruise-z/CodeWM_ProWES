"""Collision detection and response rules for the Brick Breaker game."""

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
    dx = ball.centerx - paddle.centerx
    dy = ball.centery - paddle.centery
    
    # If collision is from top or bottom
    if abs(dx) > abs(dy):
        return 'horizontal'
    else:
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
    dx = ball.centerx - brick.centerx
    dy = ball.centery - brick.centery
    
    # If collision is from top or bottom
    if abs(dx) > abs(dy):
        return 'horizontal'
    else:
        return 'vertical'
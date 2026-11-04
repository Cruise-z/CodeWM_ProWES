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
        str: The direction to bounce ('horizontal', 'vertical', or 'none').
    """
    # Check if ball is colliding with paddle
    if not check_collision(ball, paddle):
        return 'none'
    
    # Determine bounce direction based on where the ball hits the paddle
    # If ball hits the top or bottom of the paddle
    if ball.bottom <= paddle.top + 10 and ball.speed_y > 0:
        return 'vertical'
    elif ball.top >= paddle.bottom - 10 and ball.speed_y < 0:
        return 'vertical'
    else:
        # If ball hits the sides of the paddle
        return 'horizontal'


def handle_ball_brick_collision(ball: pygame.Rect, brick: pygame.Rect) -> str:
    """Determine the direction to bounce the ball after collision with brick.

    Args:
        ball: The ball's rectangle.
        brick: The brick's rectangle.

    Returns:
        str: The direction to bounce ('horizontal', 'vertical', or 'none').
    """
    # Check if ball is colliding with brick
    if not check_collision(ball, brick):
        return 'none'
    
    # Calculate the overlap on each axis
    overlap_x = min(ball.right - brick.left, brick.right - ball.left)
    overlap_y = min(ball.bottom - brick.top, brick.bottom - ball.top)
    
    # Determine bounce direction based on which axis has less overlap
    if overlap_x < overlap_y:
        # Horizontal collision
        return 'horizontal'
    else:
        # Vertical collision
        return 'vertical'
"""
Collision detection logic for the brick breaker game.

This module provides pure collision detection functions used by the game
to determine when the ball hits objects like bricks, the paddle, or walls.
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


def ball_paddle_collision(ball_rect: pygame.Rect, paddle_rect: pygame.Rect) -> bool:
    """
    Check if the ball collides with the paddle.

    Args:
        ball_rect: Rectangle representing the ball's position and size
        paddle_rect: Rectangle representing the paddle's position and size

    Returns:
        True if collision occurs, False otherwise
    """
    return check_collision(ball_rect, paddle_rect)


def ball_brick_collision(ball_rect: pygame.Rect, brick_rect: pygame.Rect) -> bool:
    """
    Check if the ball collides with a brick.

    Args:
        ball_rect: Rectangle representing the ball's position and size
        brick_rect: Rectangle representing the brick's position and size

    Returns:
        True if collision occurs, False otherwise
    """
    return check_collision(ball_rect, brick_rect)


def wall_collision(ball_rect: pygame.Rect, screen_width: int, screen_height: int) -> dict:
    """
    Check if the ball collides with the screen boundaries (walls).

    Args:
        ball_rect: Rectangle representing the ball's position and size
        screen_width: Width of the screen
        screen_height: Height of the screen

    Returns:
        Dictionary with keys 'left', 'right', 'top', 'bottom' indicating
        which walls were hit (True/False)
    """
    collisions = {
        'left': ball_rect.left <= 0,
        'right': ball_rect.right >= screen_width,
        'top': ball_rect.top <= 0,
        'bottom': ball_rect.bottom >= screen_height
    }
    return collisions
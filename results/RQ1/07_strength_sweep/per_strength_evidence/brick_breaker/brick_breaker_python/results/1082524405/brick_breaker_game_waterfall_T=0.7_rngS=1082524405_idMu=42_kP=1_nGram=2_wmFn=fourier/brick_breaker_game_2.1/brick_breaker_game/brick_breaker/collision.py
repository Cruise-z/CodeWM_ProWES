"""
Collision detection rules for the brick breaker game.

This module provides pure collision detection functions used by the game
to determine when the ball collides with bricks, the paddle, or the walls.
"""

from typing import Union
from pygame import Rect


def check_collision(rect1: Union[Rect, object], rect2: Union[Rect, object]) -> bool:
    """
    Check if two rectangles collide.

    Args:
        rect1: First rectangle (or object with colliderect method)
        rect2: Second rectangle (or object with colliderect method)

    Returns:
        True if the rectangles intersect, False otherwise
    """
    # Handle cases where objects might not have colliderect method
    if hasattr(rect1, 'colliderect') and hasattr(rect2, 'colliderect'):
        return rect1.colliderect(rect2)
    else:
        # Fallback: assume rect1 and rect2 are Rect objects
        return rect1.colliderect(rect2)


def ball_paddle_collision(ball_rect: Rect, paddle_rect: Rect) -> bool:
    """
    Check if the ball collides with the paddle.

    Args:
        ball_rect: Rectangle representing the ball's position and size
        paddle_rect: Rectangle representing the paddle's position and size

    Returns:
        True if collision occurs, False otherwise
    """
    return check_collision(ball_rect, paddle_rect)


def ball_brick_collision(ball_rect: Rect, brick_rect: Rect) -> bool:
    """
    Check if the ball collides with a brick.

    Args:
        ball_rect: Rectangle representing the ball's position and size
        brick_rect: Rectangle representing the brick's position and size

    Returns:
        True if collision occurs, False otherwise
    """
    return check_collision(ball_rect, brick_rect)


def wall_collision(ball_rect: Rect, screen_width: int, screen_height: int) -> dict:
    """
    Check if the ball collides with the walls of the screen.

    Args:
        ball_rect: Rectangle representing the ball's position and size
        screen_width: Width of the game screen
        screen_height: Height of the game screen

    Returns:
        Dictionary indicating which walls were hit (left, right, top, bottom)
    """
    collisions = {
        'left': ball_rect.left <= 0,
        'right': ball_rect.right >= screen_width,
        'top': ball_rect.top <= 0,
        'bottom': ball_rect.bottom >= screen_height
    }
    return collisions
"""
Collision detection rules for the Brick Breaker game.

This module contains pure collision detection functions that determine
whether game entities intersect and respond accordingly.
"""

from typing import Any


def check_collision(rect1: Any, rect2: Any) -> bool:
    """
    Check if two rectangles collide.

    Args:
        rect1: First rectangle object with colliderect method
        rect2: Second rectangle object with colliderect method

    Returns:
        True if the rectangles collide, False otherwise
    """
    return rect1.colliderect(rect2)


def ball_paddle_collision(ball_rect: Any, paddle_rect: Any) -> bool:
    """
    Check if the ball collides with the paddle.

    Args:
        ball_rect: Rectangle representing the ball's position and size
        paddle_rect: Rectangle representing the paddle's position and size

    Returns:
        True if ball and paddle collide, False otherwise
    """
    return check_collision(ball_rect, paddle_rect)


def ball_brick_collision(ball_rect: Any, brick_rect: Any) -> bool:
    """
    Check if the ball collides with a brick.

    Args:
        ball_rect: Rectangle representing the ball's position and size
        brick_rect: Rectangle representing the brick's position and size

    Returns:
        True if ball and brick collide, False otherwise
    """
    return check_collision(ball_rect, brick_rect)
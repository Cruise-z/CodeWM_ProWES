"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure collision rules that determine when objects
interact and how they should respond, without side effects or game state changes.
"""

from typing import Tuple, Any
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(rect1: Any, rect2: Any) -> bool:
    """
    Check if two rectangles collide.

    Args:
        rect1: First rectangle (pygame.Rect-like object)
        rect2: Second rectangle (pygame.Rect-like object)

    Returns:
        True if the rectangles collide, False otherwise
    """
    return rect1.colliderect(rect2)


def ball_paddle_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Check if the ball collides with the paddle.

    Args:
        ball: The ball object
        paddle: The paddle object

    Returns:
        True if collision occurs, False otherwise
    """
    return check_collision(ball.rect, paddle.rect)


def ball_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if the ball collides with a brick.

    Args:
        ball: The ball object
        brick: The brick object

    Returns:
        True if collision occurs, False otherwise
    """
    return check_collision(ball.rect, brick.rect) and not brick.destroyed


def resolve_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Resolve collision between ball and paddle by bouncing the ball vertically.

    Args:
        ball: The ball object
        paddle: The paddle object
    """
    ball.bounce(vertical=True)


def resolve_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Resolve collision between ball and brick by bouncing the ball and destroying the brick.

    Args:
        ball: The ball object
        brick: The brick object
    """
    # Determine bounce direction based on where the ball hits the brick
    # Simple vertical bounce for now
    ball.bounce(vertical=True)
    brick.destroy()
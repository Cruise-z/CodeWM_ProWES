"""Collision detection and response logic for the brick breaker game."""

from typing import Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(obj1: Union[Ball, Paddle, Brick], obj2: Union[Ball, Paddle, Brick]) -> bool:
    """Check if two game objects collide.

    Args:
        obj1: First game object (Ball, Paddle, or Brick).
        obj2: Second game object (Ball, Paddle, or Brick).

    Returns:
        True if the objects collide, False otherwise.
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """Handle collision between ball and paddle.

    Args:
        ball: The ball object.
        paddle: The paddle object.
    """
    # Reverse vertical direction when ball hits paddle
    ball.bounce(vertical=True)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """Handle collision between ball and brick.

    Args:
        ball: The ball object.
        brick: The brick object.
    """
    # Mark brick as destroyed
    brick.destroy()
    
    # Determine bounce direction based on where the ball hit the brick
    # Simple approach: bounce vertically if hit from top/bottom, horizontally if hit from sides
    ball_rect = ball.rect
    brick_rect = brick.rect
    
    # Calculate overlap on each axis
    dx = ball_rect.centerx - brick_rect.centerx
    dy = ball_rect.centery - brick_rect.centery
    abs_dx = abs(dx)
    abs_dy = abs(dy)
    
    # Bounce based on which side was hit
    if abs_dx > abs_dy:
        # Hit from left or right
        ball.bounce(horizontal=True)
    else:
        # Hit from top or bottom
        ball.bounce(vertical=True)
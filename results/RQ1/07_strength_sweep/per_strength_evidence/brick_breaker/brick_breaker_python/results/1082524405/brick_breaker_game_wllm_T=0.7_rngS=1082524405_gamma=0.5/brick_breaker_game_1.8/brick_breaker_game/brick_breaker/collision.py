"""
Collision detection rules for the Brick Breaker game.

This module contains pure collision detection functions that determine
whether game entities intersect and how they should respond.
"""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, other: Union[Brick, Paddle]) -> bool:
    """
    Check if the ball collides with a brick or paddle.

    Args:
        ball: The ball object to check collision for
        other: The brick or paddle object to check collision against

    Returns:
        True if there is a collision, False otherwise
    """
    return ball.rect.colliderect(other.rect)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle the collision response between ball and brick.

    This function updates the ball's direction based on which side of the
    brick was hit. It assumes a collision has already been detected.

    Args:
        ball: The ball object involved in the collision
        brick: The brick object involved in the collision
    """
    # Get the center positions
    ball_center_x = ball.rect.centerx
    ball_center_y = ball.rect.centery
    brick_center_x = brick.rect.centerx
    brick_center_y = brick.rect.centery
    
    # Determine which side was hit based on relative positions
    # Calculate the difference in centers
    dx = ball_center_x - brick_center_x
    dy = ball_center_y - brick_center_y
    
    # Determine the side based on the larger component
    if abs(dx) > abs(dy):
        # Horizontal collision (left or right side)
        ball.bounce('horizontal')
    else:
        # Vertical collision (top or bottom side)
        ball.bounce('vertical')


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle the collision response between ball and paddle.

    This function updates the ball's direction based on where it hits the paddle.
    It assumes a collision has already been detected.

    Args:
        ball: The ball object involved in the collision
        paddle: The paddle object involved in the collision
    """
    # Bounce vertically off the paddle
    ball.bounce('vertical')
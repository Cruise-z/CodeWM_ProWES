"""
Collision detection and response rules for the brick breaker game.

This module contains pure collision detection logic used by the game entities
to determine when collisions occur and how to respond.
"""

import pygame
from typing import Tuple, Optional
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, other: object) -> bool:
    """
    Check if the ball collides with another object.

    Args:
        ball: The ball object to check collision for
        other: The other object (brick, paddle, etc.) to check collision against

    Returns:
        True if collision occurs, False otherwise
    """
    if isinstance(other, Brick):
        return ball.get_rect().colliderect(other.get_rect())
    elif isinstance(other, Paddle):
        return ball.get_rect().colliderect(other.get_rect())
    else:
        # For unsupported types, return False
        return False


def handle_ball_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision between ball and brick.

    Args:
        ball: The ball that collided
        brick: The brick that was hit
    """
    # Mark brick as destroyed
    brick.destroy()
    
    # Reverse ball direction (simple bounce)
    ball.bounce(horizontal=True, vertical=True)


def handle_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision between ball and paddle.

    Args:
        ball: The ball that collided
        paddle: The paddle that was hit
    """
    # Calculate collision point relative to paddle center
    paddle_center_x = paddle.x + paddle.width / 2
    ball_center_x = ball.x
    
    # Determine bounce angle based on where ball hits paddle
    relative_intercept = (ball_center_x - paddle_center_x) / (paddle.width / 2)
    
    # Adjust bounce angle (more extreme angles for edges)
    new_dx = relative_intercept * 5.0
    new_dy = -abs(ball.dy)  # Always bounce upward
    
    # Update ball velocity
    ball.set_velocity(new_dx, new_dy)
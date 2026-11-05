"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between
game entities and determining appropriate responses.
"""

from typing import Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, other: object) -> bool:
    """
    Check if the ball collides with another object.
    
    Args:
        ball (Ball): The ball object to check collision for
        other (object): The other object to check collision against
        
    Returns:
        bool: True if collision occurs, False otherwise
    """
    if isinstance(other, Paddle):
        return ball.rect.colliderect(other.rect)
    elif isinstance(other, Brick):
        return ball.rect.colliderect(other.rect)
    return False


def handle_ball_collision(ball: Ball, other: object) -> None:
    """
    Handle collision response for the ball with another object.
    
    Args:
        ball (Ball): The ball object involved in collision
        other (object): The other object involved in collision
    """
    if isinstance(other, Paddle):
        # Simple vertical bounce off paddle
        ball.bounce(vertical=True)
    elif isinstance(other, Brick):
        # Bounce off brick - determine direction based on where ball hit brick
        ball_rect = ball.rect
        other_rect = other.rect
        
        # Calculate overlap amounts
        left_overlap = ball_rect.right - other_rect.left
        right_overlap = other_rect.right - ball_rect.left
        top_overlap = ball_rect.bottom - other_rect.top
        bottom_overlap = other_rect.bottom - ball_rect.top
        
        # Find the smallest overlap to determine collision side
        min_overlap = min(left_overlap, right_overlap, top_overlap, bottom_overlap)
        
        if min_overlap == top_overlap or min_overlap == bottom_overlap:
            # Vertical collision (top or bottom of brick)
            ball.bounce(vertical=True)
        else:
            # Horizontal collision (left or right of brick)
            ball.bounce(horizontal=True)
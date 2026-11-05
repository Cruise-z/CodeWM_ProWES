"""
Collision detection and response for the brick breaker game.

This module contains pure logic functions for detecting collisions between
game entities and determining appropriate responses.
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
        other: The brick or paddle to check collision against
        
    Returns:
        bool: True if collision occurs, False otherwise
    """
    return ball.rect.colliderect(other.rect)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response when ball hits a brick.
    
    This function modifies the ball's direction based on which side of the
    brick was hit. It assumes a collision has already been detected.
    
    Args:
        ball: The ball object involved in collision
        brick: The brick object involved in collision
    """
    # Get the rectangles for easier access
    ball_rect = ball.rect
    brick_rect = brick.rect
    
    # Calculate overlap on both axes
    overlap_x = min(ball_rect.right - brick_rect.left, brick_rect.right - ball_rect.left)
    overlap_y = min(ball_rect.bottom - brick_rect.top, brick_rect.bottom - ball_rect.top)
    
    # Determine which axis had less overlap (and thus which side was hit)
    if overlap_x < overlap_y:
        # Horizontal collision (left or right side)
        ball.bounce(horizontal=True)
    else:
        # Vertical collision (top or bottom side)
        ball.bounce(vertical=True)
    
    # Mark brick as destroyed
    brick.destroy()


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response when ball hits the paddle.
    
    This function modifies the ball's direction based on where it hits the paddle.
    It assumes a collision has already been detected.
    
    Args:
        ball: The ball object involved in collision
        paddle: The paddle object involved in collision
    """
    # Get the rectangles for easier access
    ball_rect = ball.rect
    paddle_rect = paddle.rect
    
    # Calculate overlap on both axes
    overlap_x = min(ball_rect.right - paddle_rect.left, paddle_rect.right - ball_rect.left)
    overlap_y = min(ball_rect.bottom - paddle_rect.top, paddle_rect.bottom - ball_rect.top)
    
    # Determine which axis had less overlap (and thus which side was hit)
    if overlap_x < overlap_y:
        # Horizontal collision (left or right side)
        ball.bounce(horizontal=True)
    else:
        # Vertical collision (top side)
        ball.bounce(vertical=True)
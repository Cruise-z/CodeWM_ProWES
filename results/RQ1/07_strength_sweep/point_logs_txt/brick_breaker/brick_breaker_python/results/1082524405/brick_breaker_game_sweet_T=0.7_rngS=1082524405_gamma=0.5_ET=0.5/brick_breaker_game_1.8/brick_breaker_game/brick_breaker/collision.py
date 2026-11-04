"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between game entities
and determining appropriate responses based on the collision type.
"""

from .ball import Ball
from .brick import Brick
from typing import Union


def check_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if the ball collides with a brick.

    Args:
        ball: The ball object to check collision for
        brick: The brick object to check collision with

    Returns:
        True if there is a collision, False otherwise
    """
    if brick.destroyed:
        return False
    
    return ball.rect.colliderect(brick.rect)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> str:
    """
    Handle the collision response when the ball hits a brick.

    Args:
        ball: The ball object involved in the collision
        brick: The brick object involved in the collision

    Returns:
        The direction of the bounce ('horizontal', 'vertical', or 'none')
    """
    if brick.destroyed:
        return 'none'
    
    # Get the rect of both objects
    ball_rect = ball.rect
    brick_rect = brick.rect
    
    # Calculate overlap in both directions
    dx = ball_rect.centerx - brick_rect.centerx
    dy = ball_rect.centery - brick_rect.centery
    
    # Calculate half sizes
    ball_half_width = ball_rect.width / 2
    ball_half_height = ball_rect.height / 2
    brick_half_width = brick_rect.width / 2
    brick_half_height = brick_rect.height / 2
    
    # Calculate overlap distances
    overlap_x = ball_half_width + brick_half_width - abs(dx)
    overlap_y = ball_half_height + brick_half_height - abs(dy)
    
    # Determine collision direction based on smallest overlap
    if overlap_x >= overlap_y:
        # Vertical collision (top or bottom)
        if dy > 0:
            # Ball hit brick from top
            ball.bounce('vertical')
            return 'vertical'
        else:
            # Ball hit brick from bottom
            ball.bounce('vertical')
            return 'vertical'
    else:
        # Horizontal collision (left or right)
        if dx > 0:
            # Ball hit brick from left
            ball.bounce('horizontal')
            return 'horizontal'
        else:
            # Ball hit brick from right
            ball.bounce('horizontal')
            return 'horizontal'


def check_paddle_collision(ball: Ball, paddle) -> bool:
    """
    Check if the ball collides with the paddle.

    Args:
        ball: The ball object to check collision for
        paddle: The paddle object to check collision with

    Returns:
        True if there is a collision, False otherwise
    """
    return ball.rect.colliderect(paddle.rect)


def handle_ball_paddle_collision(ball: Ball, paddle) -> None:
    """
    Handle the collision response when the ball hits the paddle.

    Args:
        ball: The ball object involved in the collision
        paddle: The paddle object involved in the collision
    """
    # Bounce the ball vertically when hitting the paddle
    ball.bounce('vertical')
    
    # Optional: Add some angle variation based on where the ball hits the paddle
    # This is a simple implementation - could be expanded for more realistic physics
    ball_speed_x = ball.speed_x
    paddle_center_x = paddle.rect.centerx
    ball_center_x = ball.rect.centerx
    
    # Calculate offset from center of paddle (-1 to 1)
    offset = (ball_center_x - paddle_center_x) / (paddle.rect.width / 2)
    
    # Adjust horizontal speed based on where the ball hits the paddle
    # This makes the ball bounce at different angles
    ball.speed_x = ball_speed_x + offset * 2.0
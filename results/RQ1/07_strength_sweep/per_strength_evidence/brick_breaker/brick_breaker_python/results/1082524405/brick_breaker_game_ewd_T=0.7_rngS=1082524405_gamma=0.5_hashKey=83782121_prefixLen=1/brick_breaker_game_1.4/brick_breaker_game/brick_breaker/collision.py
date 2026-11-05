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


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle the collision response when the ball hits a brick.

    This function modifies the ball's direction based on which side of the brick was hit.
    It also marks the brick as destroyed.

    Args:
        ball: The ball that collided with the brick
        brick: The brick that was hit by the ball
    """
    if brick.destroyed:
        return
    
    # Get the rectangles for easier calculation
    ball_rect = ball.rect
    brick_rect = brick.rect
    
    # Calculate the overlap on each axis
    overlap_x = min(ball_rect.right - brick_rect.left, brick_rect.right - ball_rect.left)
    overlap_y = min(ball_rect.bottom - brick_rect.top, brick_rect.bottom - ball_rect.top)
    
    # Determine which axis has less overlap (i.e., which side was hit)
    if overlap_x < overlap_y:
        # Horizontal collision (left or right side)
        ball.bounce('horizontal')
    else:
        # Vertical collision (top or bottom side)
        ball.bounce('vertical')
    
    # Destroy the brick after collision
    brick.destroy()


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

    This function changes the ball's vertical direction and can modify
    its horizontal speed based on where it hits the paddle.

    Args:
        ball: The ball that collided with the paddle
        paddle: The paddle that was hit by the ball
    """
    # Reverse the vertical direction
    ball.bounce('vertical')
    
    # Optional: Add some angle based on where the ball hits the paddle
    # Calculate the relative position of the ball on the paddle (0.0 to 1.0)
    paddle_center = paddle.rect.centerx
    ball_center = ball.rect.centerx
    relative_position = (ball_center - paddle_center) / (paddle.rect.width / 2)
    
    # Modify horizontal speed based on where the ball hits the paddle
    # This creates a more dynamic gameplay experience
    ball.speed_x = relative_position * 5.0
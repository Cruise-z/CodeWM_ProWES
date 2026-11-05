"""Collision detection and response for the Brick Breaker game."""

import pygame
from typing import Tuple, Optional


def check_collision(ball: object, brick: object) -> bool:
    """Check if the ball collides with a brick.

    Args:
        ball: The ball object with a rect attribute.
        brick: The brick object with a rect attribute.

    Returns:
        bool: True if there is a collision, False otherwise.
    """
    return ball.rect.colliderect(brick.rect)


def handle_ball_brick_collision(ball: object, brick: object) -> Optional[str]:
    """Handle the collision response between ball and brick.

    Args:
        ball: The ball object with speed_x and speed_y attributes.
        brick: The brick object with rect attribute.

    Returns:
        Optional[str]: The direction of the bounce ('horizontal', 'vertical') 
        or None if no collision occurred.
    """
    if not check_collision(ball, brick):
        return None
    
    # Determine collision side by checking which axis had less penetration
    ball_left = ball.rect.left
    ball_right = ball.rect.right
    ball_top = ball.rect.top
    ball_bottom = ball.rect.bottom
    
    brick_left = brick.rect.left
    brick_right = brick.rect.right
    brick_top = brick.rect.top
    brick_bottom = brick.rect.bottom
    
    # Calculate overlap on both axes
    left_overlap = ball_right - brick_left
    right_overlap = brick_right - ball_left
    top_overlap = ball_bottom - brick_top
    bottom_overlap = brick_bottom - ball_top
    
    # Find minimum overlap to determine collision side
    min_horizontal = min(left_overlap, right_overlap)
    min_vertical = min(top_overlap, bottom_overlap)
    
    # Handle horizontal collision (left or right)
    if min_horizontal <= min_vertical:
        ball.speed_x = -ball.speed_x
        return 'horizontal'
    else:
        # Handle vertical collision (top or bottom)
        ball.speed_y = -ball.speed_y
        return 'vertical'


def check_paddle_collision(ball: object, paddle: object) -> bool:
    """Check if the ball collides with the paddle.

    Args:
        ball: The ball object with a rect attribute.
        paddle: The paddle object with a rect attribute.

    Returns:
        bool: True if there is a collision, False otherwise.
    """
    return ball.rect.colliderect(paddle.rect)


def handle_ball_paddle_collision(ball: object, paddle: object) -> None:
    """Handle the collision response between ball and paddle.

    Args:
        ball: The ball object with speed_y attribute.
        paddle: The paddle object with rect attribute.
    """
    if check_paddle_collision(ball, paddle):
        # Bounce the ball off the paddle
        ball.speed_y = -abs(ball.speed_y)
        
        # Add some angle based on where the ball hits the paddle
        # Get the relative position of the ball on the paddle (0.0 to 1.0)
        paddle_center = paddle.rect.centerx
        ball_center = ball.rect.centerx
        relative_intercept = (ball_center - paddle_center) / (paddle.rect.width / 2)
        
        # Adjust horizontal speed based on where the ball hit the paddle
        # This creates a more dynamic gameplay experience
        ball.speed_x = relative_intercept * abs(ball.speed_x) * 1.1
"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure collision rules that determine when objects
interact and how they respond to each other.
"""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(obj1: Union[Ball, Brick, Paddle], obj2: Union[Ball, Brick, Paddle]) -> bool:
    """
    Check if two game objects collide with each other.

    Args:
        obj1: First game object (Ball, Brick, or Paddle)
        obj2: Second game object (Ball, Brick, or Paddle)

    Returns:
        True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle the collision response between ball and brick.

    When a ball hits a brick, the brick is destroyed and the ball bounces.

    Args:
        ball: The ball that collided with the brick
        brick: The brick that was hit by the ball
    """
    if not brick.is_destroyed:
        brick.destroy()
        
        # Determine bounce direction based on where the ball hit the brick
        # Simple implementation: bounce vertically if hit from top/bottom,
        # horizontally if hit from sides
        ball_rect = ball.rect
        brick_rect = brick.rect
        
        # Calculate overlap amounts
        left_overlap = ball_rect.right - brick_rect.left
        right_overlap = brick_rect.right - ball_rect.left
        top_overlap = ball_rect.bottom - brick_rect.top
        bottom_overlap = brick_rect.bottom - ball_rect.top
        
        # Find the smallest overlap to determine collision side
        min_overlap = min(left_overlap, right_overlap, top_overlap, bottom_overlap)
        
        if min_overlap == top_overlap or min_overlap == bottom_overlap:
            # Vertical collision (top or bottom hit)
            ball.bounce(vertical=True)
        else:
            # Horizontal collision (left or right hit)
            ball.bounce(horizontal=True)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle the collision response between ball and paddle.

    When a ball hits the paddle, it bounces with a bounce angle based on where
    it hit the paddle.

    Args:
        ball: The ball that collided with the paddle
        paddle: The paddle that was hit by the ball
    """
    # Calculate where the ball hit the paddle
    ball_center_x = ball.x
    paddle_center_x = paddle.x + paddle.width / 2
    
    # Determine the relative position (from -1.0 to 1.0)
    # -1.0 means ball hit left edge, 1.0 means right edge
    relative_position = (ball_center_x - paddle_center_x) / (paddle.width / 2)
    
    # Adjust bounce angle based on where the ball hit the paddle
    # Clamp relative position between -1 and 1
    relative_position = max(-1.0, min(1.0, relative_position))
    
    # Modify ball's vertical direction based on where it hit the paddle
    # For simplicity, we'll just reverse the vertical direction
    # In a more advanced version, this could change the angle
    ball.bounce(vertical=True)
    
    # Add some horizontal component based on where it hit
    # This creates a more natural feel to the bounce
    ball.dx = relative_position * abs(ball.dx)
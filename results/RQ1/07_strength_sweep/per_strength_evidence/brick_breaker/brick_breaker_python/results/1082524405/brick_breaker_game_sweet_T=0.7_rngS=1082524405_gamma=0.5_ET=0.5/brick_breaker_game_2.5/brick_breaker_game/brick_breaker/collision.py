"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure collision detection functions that determine
when game entities intersect and how they should respond.
"""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if the ball collides with a brick.
    
    Args:
        ball: The ball object to check collision for
        brick: The brick object to check collision with
        
    Returns:
        True if collision occurs, False otherwise
    """
    if brick.destroyed:
        return False
    return ball.rect.colliderect(brick.rect)


def check_paddle_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Check if the ball collides with the paddle.
    
    Args:
        ball: The ball object to check collision for
        paddle: The paddle object to check collision with
        
    Returns:
        True if collision occurs, False otherwise
    """
    return ball.rect.colliderect(paddle.rect)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle the response when ball collides with a brick.
    
    This function updates the ball's direction and marks the brick as destroyed.
    
    Args:
        ball: The ball object involved in collision
        brick: The brick object involved in collision
    """
    # Destroy the brick
    brick.destroy()
    
    # Bounce the ball (simple vertical bounce)
    ball.bounce('vertical')


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle the response when ball collides with the paddle.
    
    This function updates the ball's direction based on where it hits the paddle.
    
    Args:
        ball: The ball object involved in collision
        paddle: The paddle object involved in collision
    """
    # Bounce the ball vertically
    ball.bounce('vertical')
    
    # Add some horizontal speed based on where the ball hits the paddle
    # Calculate relative contact point (-1.0 to 1.0)
    relative_intersect_x = (paddle.rect.centerx - ball.rect.centerx) / (paddle.width / 2.0)
    
    # Adjust ball speed based on hit position
    ball.speed_x = -relative_intersect_x * 5.0
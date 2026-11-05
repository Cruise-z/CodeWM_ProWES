"""
Collision detection and response for the Brick Breaker game.

This module provides pure logic functions for detecting collisions
between game entities and determining appropriate responses.
"""

from typing import Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Check if the ball collides with the paddle.
    
    Args:
        ball: The ball object to check collision for
        paddle: The paddle object to check collision against
        
    Returns:
        bool: True if collision occurs, False otherwise
    """
    return ball.rect.colliderect(paddle.rect)


def check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if the ball collides with a brick.
    
    Args:
        ball: The ball object to check collision for
        brick: The brick object to check collision against
        
    Returns:
        bool: True if collision occurs, False otherwise
    """
    return ball.rect.colliderect(brick.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.
    
    This function modifies the ball's trajectory when it hits the paddle.
    
    Args:
        ball: The ball object involved in collision
        paddle: The paddle object involved in collision
    """
    # Calculate where the ball hits the paddle
    paddle_center = paddle.get_center()
    ball_center = ball.x
    
    # Determine bounce direction based on where the ball hits the paddle
    if ball_center < paddle_center - paddle.width / 4:
        # Hit on left side - bounce left
        ball.bounce('horizontal')
    elif ball_center > paddle_center + paddle.width / 4:
        # Hit on right side - bounce right
        ball.bounce('horizontal')
    else:
        # Hit in center - bounce up
        ball.bounce('vertical')


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response between ball and brick.
    
    This function destroys the brick and changes ball direction.
    
    Args:
        ball: The ball object involved in collision
        brick: The brick object involved in collision
    """
    # Destroy the brick
    brick.destroy()
    
    # Bounce the ball (in this simple version, always bounce vertically)
    ball.bounce('vertical')
"""Collision detection and response rules for the Brick Breaker game."""

import pygame
from typing import Tuple, Union
from .ball import Ball
from .brick import Brick


def check_collision(ball: Ball, brick: Brick) -> bool:
    """Check if the ball collides with a brick.

    Args:
        ball: The ball object.
        brick: The brick object.

    Returns:
        True if there is a collision, False otherwise.
    """
    if brick.destroyed:
        return False
    return ball.rect.colliderect(brick.rect)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """Handle the collision response between ball and brick.

    Args:
        ball: The ball object.
        brick: The brick object.
    """
    # Mark the brick as destroyed
    brick.destroy()
    
    # Simple bounce logic - reverse both directions
    ball.bounce('horizontal')
    ball.bounce('vertical')


def check_paddle_collision(ball: Ball, paddle: 'Paddle') -> bool:
    """Check if the ball collides with the paddle.

    Args:
        ball: The ball object.
        paddle: The paddle object.

    Returns:
        True if there is a collision, False otherwise.
    """
    return ball.rect.colliderect(paddle.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: 'Paddle') -> None:
    """Handle the collision response between ball and paddle.

    Args:
        ball: The ball object.
        paddle: The paddle object.
    """
    # Bounce vertically off the paddle
    ball.bounce('vertical')
    
    # Add some horizontal speed based on where the ball hits the paddle
    # Calculate the relative hit position (-1.0 to 1.0)
    relative_intersect_x = (paddle.rect.centerx - ball.rect.centerx) / (paddle.rect.width / 2)
    
    # Adjust the bounce angle based on where the ball hits the paddle
    ball.speed_x = -relative_intersect_x * 5.0
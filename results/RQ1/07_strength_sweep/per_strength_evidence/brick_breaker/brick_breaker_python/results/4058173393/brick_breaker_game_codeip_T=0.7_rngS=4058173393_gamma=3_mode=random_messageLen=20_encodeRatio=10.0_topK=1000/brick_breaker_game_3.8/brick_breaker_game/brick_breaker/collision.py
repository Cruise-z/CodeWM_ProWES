"""Collision detection and response logic for the Brick Breaker game."""

import pygame
from typing import Tuple, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, paddle: Paddle) -> bool:
    """Check if the ball collides with the paddle.

    Args:
        ball: The ball object
        paddle: The paddle object

    Returns:
        True if collision occurs, False otherwise
    """
    return ball.rect.colliderect(paddle.rect)


def check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """Check if the ball collides with a brick.

    Args:
        ball: The ball object
        brick: The brick object

    Returns:
        True if collision occurs, False otherwise
    """
    return ball.rect.colliderect(brick.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """Handle collision response between ball and paddle.

    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Simple bounce off the paddle
    ball.bounce(vertical=True)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> bool:
    """Handle collision response between ball and brick.

    Args:
        ball: The ball object
        brick: The brick object

    Returns:
        True if the brick was destroyed, False otherwise
    """
    # Simple bounce off the brick
    ball.bounce(vertical=True)
    
    # Destroy the brick
    return brick.destroy()


def check_boundary_collision(ball: Ball, screen_width: int, screen_height: int) -> Tuple[bool, bool, bool]:
    """Check if the ball hits the screen boundaries.

    Args:
        ball: The ball object
        screen_width: Width of the screen
        screen_height: Height of the screen

    Returns:
        Tuple of (left_collision, right_collision, top_collision)
    """
    left_collision = ball.x - ball.radius <= 0
    right_collision = ball.x + ball.radius >= screen_width
    top_collision = ball.y - ball.radius <= 0
    
    return (left_collision, right_collision, top_collision)


def handle_boundary_collision(ball: Ball, screen_width: int, screen_height: int) -> None:
    """Handle collision response when ball hits screen boundaries.

    Args:
        ball: The ball object
        screen_width: Width of the screen
        screen_height: Height of the screen
    """
    left_collision, right_collision, top_collision = check_boundary_collision(
        ball, screen_width, screen_height
    )
    
    if left_collision or right_collision:
        ball.bounce(horizontal=True)
        
    if top_collision:
        ball.bounce(vertical=True)
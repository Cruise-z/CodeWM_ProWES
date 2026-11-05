"""
Collision detection and response for the Brick Breaker game.

This module provides functions for detecting collisions between game entities
and determining appropriate responses.
"""

from typing import Tuple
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
        True if collision occurs, False otherwise
    """
    # Get ball bounds
    ball_left = ball.x - ball.radius
    ball_right = ball.x + ball.radius
    ball_top = ball.y - ball.radius
    ball_bottom = ball.y + ball.radius
    
    # Get paddle bounds
    paddle_left, paddle_top, paddle_right, paddle_bottom = paddle.get_bounds()
    
    # Check for collision
    return (
        ball_left < paddle_right and
        ball_right > paddle_left and
        ball_top < paddle_bottom and
        ball_bottom > paddle_top
    )


def check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if the ball collides with a brick.

    Args:
        ball: The ball object to check collision for
        brick: The brick object to check collision against

    Returns:
        True if collision occurs, False otherwise
    """
    # Get ball bounds
    ball_left = ball.x - ball.radius
    ball_right = ball.x + ball.radius
    ball_top = ball.y - ball.radius
    ball_bottom = ball.y + ball.radius
    
    # Get brick bounds
    brick_left, brick_top, brick_right, brick_bottom = brick.get_bounds()
    
    # Check for collision
    return (
        ball_left < brick_right and
        ball_right > brick_left and
        ball_top < brick_bottom and
        ball_bottom > brick_top
    )


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.

    This function modifies the ball's velocity to simulate a bounce
    off the paddle surface.

    Args:
        ball: The ball object involved in the collision
        paddle: The paddle object involved in the collision
    """
    # Simple bounce logic - reverse vertical velocity on hit
    ball.vy = -abs(ball.vy)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response between ball and brick.

    This function modifies the ball's velocity to simulate a bounce
    off the brick surface and destroys the brick.

    Args:
        ball: The ball object involved in the collision
        brick: The brick object involved in the collision
    """
    # Destroy the brick
    brick.destroy()
    
    # Simple bounce logic - reverse vertical velocity on hit
    ball.vy = -abs(ball.vy)
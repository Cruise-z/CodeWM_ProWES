"""
Collision detection rules for the Brick Breaker game.

This module contains pure logic functions for detecting collisions
between game entities and handling their responses.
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
    # Get paddle bounds
    left, top, right, bottom = paddle.get_bounds()
    
    # Check if ball is within paddle's horizontal bounds
    if left <= ball.x <= right:
        # Check if ball is within paddle's vertical bounds
        if top <= ball.y <= bottom:
            return True
    
    return False


def check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if the ball collides with a brick.

    Args:
        ball: The ball object to check collision for
        brick: The brick object to check collision against

    Returns:
        True if collision occurs, False otherwise
    """
    # Get brick bounds
    left, top, right, bottom = brick.get_bounds()
    
    # Check if ball is within brick's horizontal bounds
    if left <= ball.x <= right:
        # Check if ball is within brick's vertical bounds
        if top <= ball.y <= bottom:
            return True
    
    return False


def handle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.

    Args:
        ball: The ball object involved in collision
        paddle: The paddle object involved in collision
    """
    # Reverse vertical direction when hitting paddle
    ball.bounce(vertical=True)


def handle_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response between ball and brick.

    Args:
        ball: The ball object involved in collision
        brick: The brick object involved in collision
    """
    # Mark brick as destroyed
    brick.destroy()
    
    # Reverse vertical direction when hitting brick
    ball.bounce(vertical=True)
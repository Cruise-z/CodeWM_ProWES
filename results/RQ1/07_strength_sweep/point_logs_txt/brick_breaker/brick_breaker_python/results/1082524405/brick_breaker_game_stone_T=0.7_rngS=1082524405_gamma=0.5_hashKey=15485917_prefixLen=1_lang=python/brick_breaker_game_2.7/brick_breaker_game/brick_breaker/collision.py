"""Collision detection and response logic for the brick breaker game."""

from typing import Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, paddle: Paddle) -> bool:
    """Check if the ball collides with the paddle.

    Args:
        ball: The ball object.
        paddle: The paddle object.

    Returns:
        True if there is a collision, False otherwise.
    """
    # Get paddle bounds
    left, top, right, bottom = paddle.get_bounds()
    
    # Check if ball is within paddle's horizontal range
    if left <= ball.x <= right:
        # Check if ball is within paddle's vertical range
        if top <= ball.y <= bottom:
            return True
    
    return False


def check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """Check if the ball collides with a brick.

    Args:
        ball: The ball object.
        brick: The brick object.

    Returns:
        True if there is a collision, False otherwise.
    """
    # Get brick bounds
    left, top, right, bottom = brick.get_bounds()
    
    # Check if ball is within brick's horizontal range
    if left <= ball.x <= right:
        # Check if ball is within brick's vertical range
        if top <= ball.y <= bottom:
            return True
    
    return False


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """Handle collision response between ball and paddle.

    Args:
        ball: The ball object.
        paddle: The paddle object.
    """
    # Simple bounce off paddle
    ball.bounce(vertical=True)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> bool:
    """Handle collision response between ball and brick.

    Args:
        ball: The ball object.
        brick: The brick object.

    Returns:
        True if the brick was destroyed, False otherwise.
    """
    # Bounce the ball
    ball.bounce(vertical=True)
    
    # Destroy the brick
    return brick.take_hit()
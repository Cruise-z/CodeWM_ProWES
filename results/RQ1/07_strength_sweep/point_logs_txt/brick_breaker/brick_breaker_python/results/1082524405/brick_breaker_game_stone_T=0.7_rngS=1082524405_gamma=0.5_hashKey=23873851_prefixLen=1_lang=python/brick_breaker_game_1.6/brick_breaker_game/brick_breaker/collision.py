"""Collision detection and response rules for the Brick Breaker game."""

from typing import Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Check if the ball collides with the paddle.

    Args:
        ball: The ball object
        paddle: The paddle object

    Returns:
        True if collision occurs, False otherwise
    """
    # Check if ball is within paddle's horizontal bounds
    if (ball.x + ball.radius > paddle.x and 
        ball.x - ball.radius < paddle.x + paddle.width):
        
        # Check if ball is within paddle's vertical bounds
        if (ball.y + ball.radius > paddle.y and 
            ball.y - ball.radius < paddle.y + paddle.height):
            return True
    
    return False


def check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if the ball collides with a brick.

    Args:
        ball: The ball object
        brick: The brick object

    Returns:
        True if collision occurs, False otherwise
    """
    if brick.destroyed:
        return False
        
    # Check if ball is within brick's horizontal bounds
    if (ball.x + ball.radius > brick.x and 
        ball.x - ball.radius < brick.x + brick.width):
        
        # Check if ball is within brick's vertical bounds
        if (ball.y + ball.radius > brick.y and 
            ball.y - ball.radius < brick.y + brick.height):
            return True
    
    return False
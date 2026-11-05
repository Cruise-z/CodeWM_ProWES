"""
Collision detection rules for the Brick Breaker game.

This module contains pure collision detection functions that determine
whether game entities intersect with each other.
"""

from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Check if the ball collides with the paddle.
    
    Args:
        ball: The ball object to check collision for
        paddle: The paddle object to check collision with
        
    Returns:
        True if the ball and paddle overlap, False otherwise
    """
    # Check if ball's x coordinate is within paddle's x range
    if ball.x + 10 >= paddle.x and ball.x <= paddle.x + paddle.width:
        # Check if ball's y coordinate is within paddle's y range
        if ball.y + 10 >= paddle.y and ball.y <= paddle.y + paddle.height:
            return True
    return False


def check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if the ball collides with a brick.
    
    Args:
        ball: The ball object to check collision for
        brick: The brick object to check collision with
        
    Returns:
        True if the ball and brick overlap, False otherwise
    """
    # Check if ball's x coordinate is within brick's x range
    if ball.x + 10 >= brick.x and ball.x <= brick.x + brick.width:
        # Check if ball's y coordinate is within brick's y range
        if ball.y + 10 >= brick.y and ball.y <= brick.y + brick.height:
            return True
    return False
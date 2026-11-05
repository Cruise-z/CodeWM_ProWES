"""
Collision detection rules for the Brick Breaker game.

This module contains pure collision detection functions used to determine
when game entities intersect with each other.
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
        True if the ball and paddle intersect, False otherwise
    """
    # Get ball bounds
    ball_left = ball.x - ball.radius
    ball_right = ball.x + ball.radius
    ball_top = ball.y - ball.radius
    ball_bottom = ball.y + ball.radius
    
    # Get paddle bounds
    paddle_left, paddle_top, paddle_right, paddle_bottom = paddle.get_bounds()
    
    # Check for collision
    return (ball_left < paddle_right and 
            ball_right > paddle_left and 
            ball_top < paddle_bottom and 
            ball_bottom > paddle_top)


def check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if the ball collides with a brick.
    
    Args:
        ball: The ball object to check collision for
        brick: The brick object to check collision against
        
    Returns:
        True if the ball and brick intersect, False otherwise
    """
    # Get ball bounds
    ball_left = ball.x - ball.radius
    ball_right = ball.x + ball.radius
    ball_top = ball.y - ball.radius
    ball_bottom = ball.y + ball.radius
    
    # Get brick bounds
    brick_left, brick_top, brick_right, brick_bottom = brick.get_bounds()
    
    # Check for collision
    return (ball_left < brick_right and 
            ball_right > brick_left and 
            ball_top < brick_bottom and 
            ball_bottom > brick_top)
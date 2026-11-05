"""
Collision detection rules for the Brick Breaker game.

This module contains pure logic functions for detecting collisions
between game entities.
"""

from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if a ball collides with a brick.
    
    Args:
        ball: The ball object to check collision for
        brick: The brick object to check collision with
        
    Returns:
        True if collision occurs, False otherwise
    """
    if not brick.exists:
        return False
    
    # Check if ball is within brick's horizontal bounds
    ball_left = ball.x - ball.radius
    ball_right = ball.x + ball.radius
    brick_left = brick.x
    brick_right = brick.x + brick.width
    
    # Check if ball is within brick's vertical bounds
    ball_top = ball.y - ball.radius
    ball_bottom = ball.y + ball.radius
    brick_top = brick.y
    brick_bottom = brick.y + brick.height
    
    # Collision occurs if there's overlap in both dimensions
    return (ball_left < brick_right and 
            ball_right > brick_left and 
            ball_top < brick_bottom and 
            ball_bottom > brick_top)


def check_paddle_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Check if a ball collides with the paddle.
    
    Args:
        ball: The ball object to check collision for
        paddle: The paddle object to check collision with
        
    Returns:
        True if collision occurs, False otherwise
    """
    # Check if ball is within paddle's horizontal bounds
    ball_left = ball.x - ball.radius
    ball_right = ball.x + ball.radius
    paddle_left = paddle.x
    paddle_right = paddle.x + paddle.width
    
    # Check if ball is within paddle's vertical bounds
    ball_top = ball.y - ball.radius
    ball_bottom = ball.y + ball.radius
    paddle_top = paddle.y
    paddle_bottom = paddle.y + paddle.height
    
    # Collision occurs if there's overlap in both dimensions
    return (ball_left < paddle_right and 
            ball_right > paddle_left and 
            ball_top < paddle_bottom and 
            ball_bottom > paddle_top)
"""
Collision detection and response for the Brick Breaker game.

This module provides functions for detecting collisions between game entities
and handling appropriate responses such as ball bouncing.
"""

from typing import Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, paddle_or_brick) -> bool:
    """
    Check if the ball collides with a paddle or brick.
    
    Args:
        ball: The ball object to check collision for
        paddle_or_brick: The paddle or brick object to check collision against
        
    Returns:
        True if collision occurs, False otherwise
    """
    # Get ball bounds
    ball_left = ball.x - ball.radius
    ball_right = ball.x + ball.radius
    ball_top = ball.y - ball.radius
    ball_bottom = ball.y + ball.radius
    
    # Get paddle or brick bounds
    if isinstance(paddle_or_brick, Paddle):
        paddle_left, paddle_top, paddle_right, paddle_bottom = paddle_or_brick.get_bounds()
    elif isinstance(paddle_or_brick, Brick):
        brick_left, brick_top, brick_right, brick_bottom = paddle_or_brick.get_bounds()
    else:
        raise TypeError("paddle_or_brick must be either Paddle or Brick")
    
    # Check for collision
    if isinstance(paddle_or_brick, Paddle):
        return (ball_left < paddle_right and 
                ball_right > paddle_left and 
                ball_top < paddle_bottom and 
                ball_bottom > paddle_top)
    else:  # Brick
        return (ball_left < brick_right and 
                ball_right > brick_left and 
                ball_top < brick_bottom and 
                ball_bottom > brick_top)


def handle_ball_collision(ball: Ball, paddle_or_brick) -> None:
    """
    Handle collision response for the ball with a paddle or brick.
    
    Args:
        ball: The ball object that collided
        paddle_or_brick: The paddle or brick object the ball collided with
    """
    # Reverse vertical direction when bouncing
    ball.dy = -ball.dy
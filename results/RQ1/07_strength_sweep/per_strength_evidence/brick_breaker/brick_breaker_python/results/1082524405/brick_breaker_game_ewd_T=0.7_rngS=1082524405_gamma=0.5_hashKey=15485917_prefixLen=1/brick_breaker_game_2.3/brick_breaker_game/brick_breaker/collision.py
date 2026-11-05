"""
Collision detection logic for the brick breaker game.

This module provides functions to detect collisions between game entities
such as the ball and paddle, ball and bricks, etc.
"""

from typing import Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, other: object) -> bool:
    """
    Check if a ball collides with another object.
    
    Args:
        ball: The ball object to check collision for
        other: The other object (paddle or brick) to check collision against
        
    Returns:
        True if collision occurs, False otherwise
    """
    if isinstance(other, Paddle):
        return _check_paddle_collision(ball, other)
    elif isinstance(other, Brick):
        return _check_brick_collision(ball, other)
    else:
        raise TypeError("Unsupported object type for collision detection")


def _check_paddle_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Check if the ball collides with the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
        
    Returns:
        True if collision occurs, False otherwise
    """
    paddle_bounds = paddle.get_bounds()
    ball_left = ball.x - ball.radius
    ball_right = ball.x + ball.radius
    ball_top = ball.y - ball.radius
    ball_bottom = ball.y + ball.radius
    
    paddle_x, paddle_y, paddle_width, paddle_height = paddle_bounds
    
    # Check if ball's bounding box intersects with paddle's bounding box
    return (ball_left < paddle_x + paddle_width and
            ball_right > paddle_x and
            ball_top < paddle_y + paddle_height and
            ball_bottom > paddle_y)


def _check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if the ball collides with a brick.
    
    Args:
        ball: The ball object
        brick: The brick object
        
    Returns:
        True if collision occurs, False otherwise
    """
    brick_bounds = brick.get_bounds()
    ball_left = ball.x - ball.radius
    ball_right = ball.x + ball.radius
    ball_top = ball.y - ball.radius
    ball_bottom = ball.y + ball.radius
    
    brick_x, brick_y, brick_width, brick_height = brick_bounds
    
    # Check if ball's bounding box intersects with brick's bounding box
    return (ball_left < brick_x + brick_width and
            ball_right > brick_x and
            ball_top < brick_y + brick_height and
            ball_bottom > brick_y)
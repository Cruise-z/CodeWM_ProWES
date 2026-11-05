"""
Collision detection module for the Brick Breaker game.

This module provides functions for detecting collisions between game objects
such as the ball and bricks, or the ball and paddle.
"""

from typing import Tuple
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, obj: object) -> bool:
    """
    Check if the ball collides with a given object.
    
    This function determines whether the ball intersects with either a brick
    or a paddle based on the object type passed in.
    
    Args:
        ball: The ball object to check collision for
        obj: The object to check collision against (Brick or Paddle)
        
    Returns:
        True if collision occurred, False otherwise
        
    Raises:
        TypeError: If obj is neither a Brick nor a Paddle
    """
    if isinstance(obj, Brick):
        return _check_brick_collision(ball, obj)
    elif isinstance(obj, Paddle):
        return _check_paddle_collision(ball, obj)
    else:
        raise TypeError("Object must be either a Brick or a Paddle")


def _check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check collision between ball and brick.
    
    Args:
        ball: The ball object
        brick: The brick object
        
    Returns:
        True if collision occurred, False otherwise
    """
    if not brick.exists:
        return False
        
    # Get bounding boxes
    ball_left = ball.x - ball.radius
    ball_top = ball.y - ball.radius
    ball_right = ball.x + ball.radius
    ball_bottom = ball.y + ball.radius
    
    brick_left, brick_top, brick_right, brick_bottom = brick.get_bounds()
    
    # Check for collision
    return (ball_left < brick_right and
            ball_right > brick_left and
            ball_top < brick_bottom and
            ball_bottom > brick_top)


def _check_paddle_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Check collision between ball and paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
        
    Returns:
        True if collision occurred, False otherwise
    """
    # Get bounding boxes
    ball_left = ball.x - ball.radius
    ball_top = ball.y - ball.radius
    ball_right = ball.x + ball.radius
    ball_bottom = ball.y + ball.radius
    
    paddle_left, paddle_top, paddle_right, paddle_bottom = paddle.get_bounds()
    
    # Check for collision
    return (ball_left < paddle_right and
            ball_right > paddle_left and
            ball_top < paddle_bottom and
            ball_bottom > paddle_top)
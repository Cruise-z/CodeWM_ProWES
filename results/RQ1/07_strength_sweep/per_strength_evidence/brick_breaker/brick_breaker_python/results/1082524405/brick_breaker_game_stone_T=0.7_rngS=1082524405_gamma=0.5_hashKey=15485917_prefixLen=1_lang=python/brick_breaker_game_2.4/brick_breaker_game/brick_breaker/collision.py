"""
Collision detection rules for the brick breaker game.

This module contains pure collision detection logic used by the game.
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
    Check collision between ball and paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
        
    Returns:
        True if collision occurs, False otherwise
    """
    paddle_bounds = paddle.get_bounds()
    ball_bounds = (ball.x - ball.radius, ball.y - ball.radius, 
                   ball.radius * 2, ball.radius * 2)
    
    return _check_rectangle_collision(ball_bounds, paddle_bounds)


def _check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check collision between ball and brick.
    
    Args:
        ball: The ball object
        brick: The brick object
        
    Returns:
        True if collision occurs, False otherwise
    """
    if not brick.alive:
        return False
        
    brick_bounds = brick.get_bounds()
    ball_bounds = (ball.x - ball.radius, ball.y - ball.radius, 
                   ball.radius * 2, ball.radius * 2)
    
    return _check_rectangle_collision(ball_bounds, brick_bounds)


def _check_rectangle_collision(rect1: Tuple[float, float, float, float], 
                              rect2: Tuple[float, float, float, float]) -> bool:
    """
    Check if two rectangles intersect.
    
    Args:
        rect1: First rectangle as (x, y, width, height)
        rect2: Second rectangle as (x, y, width, height)
        
    Returns:
        True if rectangles intersect, False otherwise
    """
    x1, y1, w1, h1 = rect1
    x2, y2, w2, h2 = rect2
    
    return (x1 < x2 + w2 and x1 + w1 > x2 and 
            y1 < y2 + h2 and y1 + h1 > y2)
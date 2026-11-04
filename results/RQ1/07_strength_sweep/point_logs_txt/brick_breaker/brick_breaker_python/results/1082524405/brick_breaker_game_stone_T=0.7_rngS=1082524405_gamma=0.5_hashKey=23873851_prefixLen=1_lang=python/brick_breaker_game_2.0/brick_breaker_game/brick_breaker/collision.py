"""
Collision detection rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between
game entities such as ball, paddle, and bricks.
"""

from typing import Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(obj1: object, obj2: object) -> bool:
    """
    Check if two game objects collide based on their bounding boxes.
    
    Args:
        obj1: First game object with a get_bounds() method
        obj2: Second game object with a get_bounds() method
        
    Returns:
        True if the objects collide, False otherwise
    """
    # Get bounding boxes for both objects
    bounds1 = obj1.get_bounds()
    bounds2 = obj2.get_bounds()
    
    # Extract coordinates and dimensions
    x1, y1, w1, h1 = bounds1
    x2, y2, w2, h2 = bounds2
    
    # Check for collision using axis-aligned bounding box (AABB) method
    return (x1 < x2 + w2 and
            x1 + w1 > x2 and
            y1 < y2 + h2 and
            y1 + h1 > y2)


def ball_paddle_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Check if the ball collides with the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
        
    Returns:
        True if the ball and paddle collide, False otherwise
    """
    return check_collision(ball, paddle)


def ball_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if the ball collides with a brick.
    
    Args:
        ball: The ball object
        brick: The brick object
        
    Returns:
        True if the ball and brick collide, False otherwise
    """
    return check_collision(ball, brick) and brick.alive


def paddle_wall_collision(paddle: Paddle, screen_width: int) -> bool:
    """
    Check if the paddle hits the screen boundaries.
    
    Args:
        paddle: The paddle object
        screen_width: Width of the game screen
        
    Returns:
        True if the paddle hits the left or right boundary, False otherwise
    """
    bounds = paddle.get_bounds()
    x, _, w, _ = bounds
    return x <= 0 or x + w >= screen_width
"""
Collision detection logic for the Brick Breaker game.

This module provides functions for detecting collisions between game entities
such as the ball and paddle, or the ball and bricks.
"""

from typing import Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(entity1: object, entity2: object) -> bool:
    """
    Check if two entities collide based on their bounding boxes.
    
    Args:
        entity1: First entity with a get_bounds() method
        entity2: Second entity with a get_bounds() method
        
    Returns:
        True if the entities collide, False otherwise
    """
    # Get bounding boxes for both entities
    bounds1 = entity1.get_bounds()
    bounds2 = entity2.get_bounds()
    
    # Unpack bounding box coordinates
    left1, top1, right1, bottom1 = bounds1
    left2, top2, right2, bottom2 = bounds2
    
    # Check if rectangles overlap
    return (left1 < right2 and 
            right1 > left2 and 
            top1 < bottom2 and 
            bottom1 > top2)


def check_paddle_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Check if the ball collides with the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
        
    Returns:
        True if collision occurs, False otherwise
    """
    return check_collision(ball, paddle)


def check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if the ball collides with a brick.
    
    Args:
        ball: The ball object
        brick: The brick object
        
    Returns:
        True if collision occurs, False otherwise
    """
    return check_collision(ball, brick)
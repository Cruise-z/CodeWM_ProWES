"""
Collision detection and response for the Brick Breaker game.

This module provides functions to detect collisions between game entities
and determine appropriate responses.
"""

from typing import Tuple
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, entity: object) -> bool:
    """
    Check if the ball collides with a given entity.
    
    Args:
        ball: The ball object to check collision for
        entity: The entity to check collision against (Brick or Paddle)
        
    Returns:
        True if collision occurs, False otherwise
    """
    if isinstance(entity, Brick):
        return _check_brick_collision(ball, entity)
    elif isinstance(entity, Paddle):
        return _check_paddle_collision(ball, entity)
    else:
        raise TypeError("Unsupported entity type for collision checking")


def _check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if the ball collides with a brick.
    
    Args:
        ball: The ball object
        brick: The brick object
        
    Returns:
        True if collision occurs, False otherwise
    """
    if not brick.exists:
        return False
        
    # Get brick bounds
    left, right, top, bottom = brick.get_bounds()
    
    # Simple axis-aligned bounding box collision
    return (left <= ball.x <= right and 
            top <= ball.y <= bottom)


def _check_paddle_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Check if the ball collides with the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
        
    Returns:
        True if collision occurs, False otherwise
    """
    # Get paddle bounds
    left, right, top, bottom = paddle.get_bounds()
    
    # Simple axis-aligned bounding box collision
    return (left <= ball.x <= right and 
            top <= ball.y <= bottom)
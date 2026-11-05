"""
Collision detection and response for the brick breaker game.

This module provides functions for detecting collisions between game entities
and handling the appropriate responses.
"""

from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, other: object) -> bool:
    """
    Check if a ball collides with another object.
    
    Args:
        ball: The ball object to check collision for.
        other: The other object (Brick or Paddle) to check collision with.
        
    Returns:
        True if there is a collision, False otherwise.
    """
    if isinstance(other, Brick):
        return _check_brick_collision(ball, other)
    elif isinstance(other, Paddle):
        return _check_paddle_collision(ball, other)
    return False


def _check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check collision between ball and brick.
    
    Args:
        ball: The ball object.
        brick: The brick object.
        
    Returns:
        True if there is a collision, False otherwise.
    """
    if not brick.alive:
        return False
        
    # Check if ball is within brick's horizontal bounds
    if ball.x + ball.radius < brick.x or ball.x - ball.radius > brick.x + brick.width:
        return False
        
    # Check if ball is within brick's vertical bounds
    if ball.y + ball.radius < brick.y or ball.y - ball.radius > brick.y + brick.height:
        return False
        
    return True


def _check_paddle_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Check collision between ball and paddle.
    
    Args:
        ball: The ball object.
        paddle: The paddle object.
        
    Returns:
        True if there is a collision, False otherwise.
    """
    # Check if ball is within paddle's horizontal bounds
    if ball.x + ball.radius < paddle.x or ball.x - ball.radius > paddle.x + paddle.width:
        return False
        
    # Check if ball is within paddle's vertical bounds
    if ball.y + ball.radius < paddle.y or ball.y - ball.radius > paddle.y + paddle.height:
        return False
        
    return True
"""
Collision detection logic for the Brick Breaker game.

This module provides functions to detect collisions between game entities
such as the ball and paddle, or ball and bricks.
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
        True if collision occurs, False otherwise
    """
    # Get paddle bounds
    left, top, right, bottom = paddle.get_bounds()
    
    # Check if ball is within paddle's horizontal range
    if left <= ball.x <= right:
        # Check if ball is within paddle's vertical range
        if top <= ball.y <= bottom:
            return True
    
    return False


def check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if the ball collides with a brick.
    
    Args:
        ball: The ball object to check collision for
        brick: The brick object to check collision against
        
    Returns:
        True if collision occurs, False otherwise
    """
    # Get brick bounds
    left, top, right, bottom = brick.get_bounds()
    
    # Check if ball is within brick's horizontal range
    if left <= ball.x <= right:
        # Check if ball is within brick's vertical range
        if top <= ball.y <= bottom:
            return True
    
    return False


def resolve_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Resolve collision between ball and paddle.
    
    This function modifies the ball's velocity to simulate a bounce off the paddle.
    
    Args:
        ball: The ball object involved in the collision
        paddle: The paddle object involved in the collision
    """
    # Reverse vertical velocity to make ball bounce upward
    ball.dy = -abs(ball.dy)


def resolve_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Resolve collision between ball and brick.
    
    This function modifies the ball's velocity to simulate a bounce off the brick
    and marks the brick as destroyed.
    
    Args:
        ball: The ball object involved in the collision
        brick: The brick object involved in the collision
    """
    # Mark brick as destroyed
    brick.destroy()
    
    # Reverse vertical velocity to make ball bounce upward
    ball.dy = -abs(ball.dy)
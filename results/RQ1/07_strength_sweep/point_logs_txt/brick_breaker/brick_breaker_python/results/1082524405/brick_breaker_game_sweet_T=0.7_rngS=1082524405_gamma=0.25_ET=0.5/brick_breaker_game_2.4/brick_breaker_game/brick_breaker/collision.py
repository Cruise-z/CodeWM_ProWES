"""
Collision detection and response for the Brick Breaker game.

This module provides functions for detecting collisions between game entities
and determining appropriate responses.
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
    # Get paddle boundaries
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
    # Get brick boundaries
    left, top, right, bottom = brick.get_bounds()
    
    # Check if ball is within brick's horizontal range
    if left <= ball.x <= right:
        # Check if ball is within brick's vertical range
        if top <= ball.y <= bottom:
            return True
    
    return False


def handle_collision(ball: Ball, paddle: Paddle, bricks: list) -> None:
    """
    Handle collision response between ball and game entities.
    
    Args:
        ball: The ball object involved in collision
        paddle: The paddle object involved in collision
        bricks: List of brick objects to check collisions against
    """
    # Check collision with paddle
    if check_collision(ball, paddle):
        # Reverse vertical direction to bounce the ball
        ball.bounce(vertical=True)
        return
    
    # Check collisions with bricks
    for brick in bricks:
        if brick.alive and check_brick_collision(ball, brick):
            # Reverse both directions to bounce the ball
            ball.bounce(horizontal=True, vertical=True)
            # Destroy the brick
            brick.destroy()
            return
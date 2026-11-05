"""
Collision detection rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between
game entities and determining appropriate responses.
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
    
    This function updates the ball's direction based on what it collided with
    and processes brick destruction if applicable.
    
    Args:
        ball: The ball object involved in collision
        paddle: The paddle object involved in collision
        bricks: List of brick objects in the game
    """
    # Check collision with paddle
    if check_collision(ball, paddle):
        # Reverse vertical direction to bounce up
        ball.bounce(vertical=True)
        return
    
    # Check collision with bricks
    for brick in bricks:
        if brick.alive and check_brick_collision(ball, brick):
            # Reverse vertical direction to bounce up
            ball.bounce(vertical=True)
            # Destroy the brick
            brick.destroy()
            return
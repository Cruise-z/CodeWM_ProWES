"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between game entities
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
    # Get paddle bounds
    left, top, right, bottom = paddle.get_bounds()
    
    # Check if ball is within paddle horizontal bounds
    if left <= ball.x <= right:
        # Check if ball is within paddle vertical bounds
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
    
    # Check if ball is within brick horizontal bounds
    if left <= ball.x <= right:
        # Check if ball is within brick vertical bounds
        if top <= ball.y <= bottom:
            return True
    
    return False


def handle_collision(ball: Ball, paddle: Paddle, brick: Brick = None) -> None:
    """
    Handle collision response for the ball.
    
    Args:
        ball: The ball object involved in collision
        paddle: The paddle object involved in collision
        brick: Optional brick object involved in collision
    """
    # Check if collision occurred with paddle
    if check_collision(ball, paddle):
        # Reverse vertical velocity to bounce the ball
        ball.vy = -abs(ball.vy)
        
    # Check if collision occurred with brick
    if brick and check_brick_collision(ball, brick):
        # Determine bounce direction based on where the ball hits the brick
        # Get paddle bounds
        brick_left, brick_top, brick_right, brick_bottom = brick.get_bounds()
        
        # Calculate center positions
        brick_center_x = (brick_left + brick_right) / 2
        brick_center_y = (brick_top + brick_bottom) / 2
        
        # Calculate ball position relative to brick center
        dx = ball.x - brick_center_x
        dy = ball.y - brick_center_y
        
        # Determine bounce direction based on where ball hits the brick
        if abs(dx) > abs(dy):
            # Hit from left or right
            ball.vx = -ball.vx
        else:
            # Hit from top or bottom
            ball.vy = -ball.vy
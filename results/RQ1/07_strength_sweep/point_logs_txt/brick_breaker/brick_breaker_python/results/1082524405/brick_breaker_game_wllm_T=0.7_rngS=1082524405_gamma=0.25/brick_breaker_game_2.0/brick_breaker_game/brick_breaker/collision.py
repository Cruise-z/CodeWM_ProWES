"""
Collision detection rules for the Brick Breaker game.

This module contains pure collision detection functions that determine
whether two game objects intersect or collide with each other.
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
        True if the ball and paddle intersect, False otherwise
    """
    # Get paddle bounds
    left, top, right, bottom = paddle.get_bounds()
    
    # Check if ball is within paddle's horizontal range
    if left <= ball.x <= right:
        # Check if ball is within paddle's vertical range
        if top <= ball.y <= bottom:
            return True
    
    return False


def check_bricks_collision(ball: Ball, bricks: list[Brick]) -> Brick | None:
    """
    Check if the ball collides with any brick.
    
    Args:
        ball: The ball object to check collision for
        bricks: List of brick objects to check collision against
        
    Returns:
        The first brick that collides with the ball, or None if no collision
    """
    for brick in bricks:
        if not brick.alive:
            continue
            
        # Get brick bounds
        left, top, right, bottom = brick.get_bounds()
        
        # Check if ball is within brick's horizontal range
        if left <= ball.x <= right:
            # Check if ball is within brick's vertical range
            if top <= ball.y <= bottom:
                return brick
                
    return None


def check_wall_collision(ball: Ball, screen_width: int, screen_height: int) -> Tuple[bool, bool, bool]:
    """
    Check if the ball collides with any wall.
    
    Args:
        ball: The ball object to check collision for
        screen_width: Width of the game screen
        screen_height: Height of the game screen
        
    Returns:
        Tuple of (left_collision, right_collision, top_collision, bottom_collision)
    """
    # Check left wall collision
    left_collision = ball.x - ball.radius <= 0
    
    # Check right wall collision
    right_collision = ball.x + ball.radius >= screen_width
    
    # Check top wall collision
    top_collision = ball.y - ball.radius <= 0
    
    # Check bottom wall collision (game over condition)
    bottom_collision = ball.y + ball.radius >= screen_height
    
    return (left_collision, right_collision, top_collision, bottom_collision)
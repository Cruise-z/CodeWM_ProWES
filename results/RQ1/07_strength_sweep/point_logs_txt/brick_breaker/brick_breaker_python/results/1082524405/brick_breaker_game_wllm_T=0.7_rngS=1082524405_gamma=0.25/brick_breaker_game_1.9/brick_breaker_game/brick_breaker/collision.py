"""
Collision detection and response for the Brick Breaker game.

This module provides functions for detecting collisions between game entities
and handling appropriate responses such as ball bouncing.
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
    
    # Check if ball is within paddle bounds
    return (ball.x + ball.radius > left and 
            ball.x - ball.radius < right and 
            ball.y + ball.radius > top and 
            ball.y - ball.radius < bottom)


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
        
        # Check if ball is within brick bounds
        if (ball.x + ball.radius > left and 
            ball.x - ball.radius < right and 
            ball.y + ball.radius > top and 
            ball.y - ball.radius < bottom):
            return brick
            
    return None


def handle_wall_collision(ball: Ball, screen_width: int, screen_height: int) -> None:
    """
    Handle collision with screen boundaries (walls).
    
    Args:
        ball: The ball object to handle collision for
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Left and right wall collision
    if ball.x - ball.radius <= 0 or ball.x + ball.radius >= screen_width:
        ball.dx = -ball.dx
        
    # Top wall collision
    if ball.y - ball.radius <= 0:
        ball.dy = -ball.dy
        
    # Bottom wall collision (lose condition)
    if ball.y + ball.radius >= screen_height:
        ball.dy = -ball.dy


def handle_collision_response(ball: Ball, collider) -> None:
    """
    Handle collision response based on the type of object collided with.
    
    Args:
        ball: The ball object that collided
        collider: The object the ball collided with (paddle, brick, or wall)
    """
    # For paddle or brick collisions, we simply reverse the vertical direction
    ball.dy = -ball.dy
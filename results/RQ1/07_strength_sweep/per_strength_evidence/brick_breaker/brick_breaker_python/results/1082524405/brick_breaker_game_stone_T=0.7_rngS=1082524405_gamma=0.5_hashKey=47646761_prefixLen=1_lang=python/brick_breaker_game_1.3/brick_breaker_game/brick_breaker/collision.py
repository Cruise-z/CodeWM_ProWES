"""
Collision detection rules for the Brick Breaker game.

This module contains pure logic functions for detecting collisions
between game entities.
"""

from typing import Union
from .ball import Ball
from .brick import Brick


def check_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if a ball collides with a brick.
    
    This function implements axis-aligned bounding box (AABB) collision
    detection between the ball and brick.
    
    Args:
        ball: The ball object to check collision for
        brick: The brick object to check collision with
        
    Returns:
        bool: True if collision detected, False otherwise
    """
    # Calculate the closest point on the brick to the ball
    closest_x = max(brick.x, min(ball.x, brick.x + brick.width))
    closest_y = max(brick.y, min(ball.y, brick.y + brick.height))
    
    # Calculate the distance between the ball's center and this closest point
    distance_x = ball.x - closest_x
    distance_y = ball.y - closest_y
    
    # If the distance is less than the ball's radius, there's a collision
    distance_squared = (distance_x ** 2) + (distance_y ** 2)
    return distance_squared < (ball.radius ** 2)


def ball_paddle_collision(ball: Ball, paddle: 'Paddle') -> bool:
    """
    Check if a ball collides with the paddle.
    
    Args:
        ball: The ball object to check collision for
        paddle: The paddle object to check collision with
        
    Returns:
        bool: True if collision detected, False otherwise
    """
    # Simple AABB collision detection
    return (ball.x + ball.radius > paddle.x and
            ball.x - ball.radius < paddle.x + paddle.width and
            ball.y + ball.radius > paddle.y and
            ball.y - ball.radius < paddle.y + paddle.height)


def ball_wall_collision(ball: Ball, screen_width: float, screen_height: float) -> dict:
    """
    Check if a ball collides with the screen walls.
    
    Args:
        ball: The ball object to check collision for
        screen_width: The width of the game screen
        screen_height: The height of the game screen
        
    Returns:
        dict: Dictionary indicating which walls were hit ('left', 'right', 'top', 'bottom')
    """
    collisions = {}
    
    # Check left wall
    if ball.x - ball.radius <= 0:
        collisions['left'] = True
    
    # Check right wall
    if ball.x + ball.radius >= screen_width:
        collisions['right'] = True
    
    # Check top wall
    if ball.y - ball.radius <= 0:
        collisions['top'] = True
    
    # Check bottom wall (game over condition)
    if ball.y + ball.radius >= screen_height:
        collisions['bottom'] = True
        
    return collisions
"""
Collision detection rules for the Brick Breaker game.

This module contains pure collision detection functions used to determine
when the ball collides with other game entities.
"""

from typing import Any
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if the ball collides with a brick.
    
    Args:
        ball: The ball object
        brick: The brick object
        
    Returns:
        bool: True if collision occurs, False otherwise
    """
    if brick.destroyed:
        return False
        
    # Simple circle-rectangle collision detection
    # Find the closest point on the rectangle to the circle
    closest_x = max(brick.x, min(ball.x, brick.x + brick.width))
    closest_y = max(brick.y, min(ball.y, brick.y + brick.height))
    
    # Calculate the distance between the circle's center and this closest point
    distance_x = ball.x - closest_x
    distance_y = ball.y - closest_y
    
    # If the distance is less than the circle's radius, they're colliding
    distance_squared = (distance_x ** 2) + (distance_y ** 2)
    return distance_squared < (ball.radius ** 2)


def check_paddle_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Check if the ball collides with the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
        
    Returns:
        bool: True if collision occurs, False otherwise
    """
    # Simple rectangle-rectangle collision detection
    return (ball.x + ball.radius > paddle.x and
            ball.x - ball.radius < paddle.x + paddle.width and
            ball.y + ball.radius > paddle.y and
            ball.y - ball.radius < paddle.y + paddle.height)


def check_wall_collision(ball: Ball, screen_width: int, screen_height: int) -> dict:
    """
    Check if the ball collides with the walls of the screen.
    
    Args:
        ball: The ball object
        screen_width: Width of the game screen
        screen_height: Height of the game screen
        
    Returns:
        dict: Dictionary containing collision directions (left, right, top, bottom)
    """
    collisions = {
        'left': ball.x - ball.radius <= 0,
        'right': ball.x + ball.radius >= screen_width,
        'top': ball.y - ball.radius <= 0,
        'bottom': ball.y + ball.radius >= screen_height
    }
    
    return collisions
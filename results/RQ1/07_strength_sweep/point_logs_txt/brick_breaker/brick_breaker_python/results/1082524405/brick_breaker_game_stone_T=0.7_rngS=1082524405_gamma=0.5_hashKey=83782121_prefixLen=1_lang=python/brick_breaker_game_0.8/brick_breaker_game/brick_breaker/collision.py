"""
Collision detection logic for the Brick Breaker game.

This module provides pure collision detection functions used to determine
when the ball collides with bricks, walls, or the paddle.
"""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if the ball collides with a brick.
    
    Args:
        ball (Ball): The ball object.
        brick (Brick): The brick object.
        
    Returns:
        bool: True if collision occurs, False otherwise.
    """
    if brick.destroyed:
        return False
        
    # Calculate the closest point on the brick to the ball
    closest_x = max(brick.x, min(ball.x, brick.x + brick.width))
    closest_y = max(brick.y, min(ball.y, brick.y + brick.height))
    
    # Calculate distance between ball center and closest point
    distance_x = ball.x - closest_x
    distance_y = ball.y - closest_y
    
    # Check if distance is less than ball radius
    distance_squared = (distance_x ** 2) + (distance_y ** 2)
    return distance_squared < (ball.radius ** 2)


def check_paddle_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Check if the ball collides with the paddle.
    
    Args:
        ball (Ball): The ball object.
        paddle (Paddle): The paddle object.
        
    Returns:
        bool: True if collision occurs, False otherwise.
    """
    # Check if ball is below the paddle (we only care about collisions from above)
    if ball.y + ball.radius < paddle.y - paddle.height / 2:
        return False
        
    # Check if ball is above the paddle
    if ball.y - ball.radius > paddle.y + paddle.height / 2:
        return False
        
    # Check if ball is to the left of the paddle
    if ball.x + ball.radius < paddle.x - paddle.width / 2:
        return False
        
    # Check if ball is to the right of the paddle
    if ball.x - ball.radius > paddle.x + paddle.width / 2:
        return False
        
    return True


def check_wall_collision(ball: Ball, screen_width: float, screen_height: float) -> dict:
    """
    Check if the ball collides with any wall.
    
    Args:
        ball (Ball): The ball object.
        screen_width (float): Width of the game screen.
        screen_height (float): Height of the game screen.
        
    Returns:
        dict: Dictionary containing collision directions (horizontal, vertical).
    """
    collisions = {'horizontal': False, 'vertical': False}
    
    # Check left and right walls
    if ball.x - ball.radius <= 0 or ball.x + ball.radius >= screen_width:
        collisions['horizontal'] = True
        
    # Check top wall
    if ball.y - ball.radius <= 0:
        collisions['vertical'] = True
        
    # Note: No collision check for bottom wall as that's where game ends
        
    return collisions
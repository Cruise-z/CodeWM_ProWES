"""
Collision detection and response rules for the Brick Breaker game.

This module provides pure collision detection functions used by the game
to determine when objects interact with each other.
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
    # Simple circle-rectangle collision detection
    # Find the closest point on the rectangle to the circle
    closest_x = max(brick.x, min(ball.x, brick.x + brick.width))
    closest_y = max(brick.y, min(ball.y, brick.y + brick.height))
    
    # Calculate the distance between the circle's center and this closest point
    distance_x = ball.x - closest_x
    distance_y = ball.y - closest_y
    
    # If the distance is less than the circle's radius, an intersection occurs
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
    # Simple circle-rectangle collision detection
    # Find the closest point on the rectangle to the circle
    closest_x = max(paddle.x, min(ball.x, paddle.x + paddle.width))
    closest_y = max(paddle.y, min(ball.y, paddle.y + paddle.height))
    
    # Calculate the distance between the circle's center and this closest point
    distance_x = ball.x - closest_x
    distance_y = ball.y - closest_y
    
    # If the distance is less than the circle's radius, an intersection occurs
    distance_squared = (distance_x ** 2) + (distance_y ** 2)
    return distance_squared < (ball.radius ** 2)


def handle_wall_collision(ball: Ball, screen_width: float, screen_height: float) -> None:
    """
    Handle collisions with screen walls.
    
    Args:
        ball (Ball): The ball object.
        screen_width (float): Width of the game screen.
        screen_height (float): Height of the game screen.
    """
    # Left and right wall collisions
    if ball.x - ball.radius <= 0 or ball.x + ball.radius >= screen_width:
        ball.bounce('horizontal')
        
    # Top wall collision
    if ball.y - ball.radius <= 0:
        ball.bounce('vertical')
        
    # Bottom wall collision (game over condition)
    if ball.y + ball.radius >= screen_height:
        ball.bounce('vertical')


def handle_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response with a brick.
    
    Args:
        ball (Ball): The ball object.
        brick (Brick): The brick object.
    """
    # Simple collision response - reverse both directions
    ball.bounce('horizontal')
    ball.bounce('vertical')
    brick.destroy()


def handle_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response with the paddle.
    
    Args:
        ball (Ball): The ball object.
        paddle (Paddle): The paddle object.
    """
    # Simple collision response - reverse vertical direction
    ball.bounce('vertical')
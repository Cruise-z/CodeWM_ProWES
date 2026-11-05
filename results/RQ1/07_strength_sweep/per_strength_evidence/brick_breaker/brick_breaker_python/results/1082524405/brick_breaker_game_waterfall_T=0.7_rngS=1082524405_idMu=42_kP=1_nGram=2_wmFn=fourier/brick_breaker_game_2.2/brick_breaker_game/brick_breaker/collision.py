"""
Collision detection rules for the brick breaker game.

This module provides pure collision detection functions used by the game
to determine when objects intersect or collide with each other.
"""

from typing import Union
from pygame import Rect


def check_collision(ball_rect: Rect, brick_rect: Rect) -> bool:
    """
    Check if the ball collides with a brick.
    
    Args:
        ball_rect: The rectangle representing the ball's position and size
        brick_rect: The rectangle representing the brick's position and size
        
    Returns:
        True if the ball and brick rectangles overlap, False otherwise
    """
    return ball_rect.colliderect(brick_rect)


def check_paddle_collision(ball_rect: Rect, paddle_rect: Rect) -> bool:
    """
    Check if the ball collides with the paddle.
    
    Args:
        ball_rect: The rectangle representing the ball's position and size
        paddle_rect: The rectangle representing the paddle's position and size
        
    Returns:
        True if the ball and paddle rectangles overlap, False otherwise
    """
    return ball_rect.colliderect(paddle_rect)


def check_wall_collision(ball_rect: Rect, screen_width: int, screen_height: int) -> dict:
    """
    Check if the ball collides with the walls of the screen.
    
    Args:
        ball_rect: The rectangle representing the ball's position and size
        screen_width: The width of the game screen
        screen_height: The height of the game screen
        
    Returns:
        A dictionary indicating which walls were collided with:
        {
            'left': bool,
            'right': bool,
            'top': bool,
            'bottom': bool
        }
    """
    collisions = {
        'left': ball_rect.left <= 0,
        'right': ball_rect.right >= screen_width,
        'top': ball_rect.top <= 0,
        'bottom': ball_rect.bottom >= screen_height
    }
    return collisions
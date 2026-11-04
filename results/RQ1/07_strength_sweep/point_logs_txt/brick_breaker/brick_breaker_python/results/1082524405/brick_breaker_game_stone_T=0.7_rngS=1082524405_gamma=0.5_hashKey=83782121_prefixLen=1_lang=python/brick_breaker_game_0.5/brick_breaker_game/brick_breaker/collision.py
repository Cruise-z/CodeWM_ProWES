"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between
game entities and determining appropriate responses.
"""

import pygame
from typing import Any


def check_collision(obj1: Any, obj2: Any) -> bool:
    """
    Check if two game objects collide with each other.
    
    This function determines if two rectangular game objects overlap
    by comparing their bounding rectangles.
    
    Args:
        obj1: First game object with a rect attribute
        obj2: Second game object with a rect attribute
        
    Returns:
        bool: True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_paddle_collision(ball: Any, paddle: Any) -> str:
    """
    Determine the collision response when the ball hits the paddle.
    
    Args:
        ball: The ball object with a rect attribute
        paddle: The paddle object with a rect attribute
        
    Returns:
        str: Direction of bounce ('horizontal', 'vertical', or 'both')
    """
    # Get the intersection rectangle
    intersection = ball.rect.clip(paddle.rect)
    
    # Determine which side was hit based on the intersection
    if intersection.width >= intersection.height:
        # Hit from top or bottom
        return 'vertical'
    else:
        # Hit from left or right
        return 'horizontal'


def handle_ball_brick_collision(ball: Any, brick: Any) -> str:
    """
    Determine the collision response when the ball hits a brick.
    
    Args:
        ball: The ball object with a rect attribute
        brick: The brick object with a rect attribute
        
    Returns:
        str: Direction of bounce ('horizontal', 'vertical', or 'both')
    """
    # Get the intersection rectangle
    intersection = ball.rect.clip(brick.rect)
    
    # Determine which side was hit based on the intersection
    if intersection.width >= intersection.height:
        # Hit from top or bottom
        return 'vertical'
    else:
        # Hit from left or right
        return 'horizontal'


def handle_wall_collision(ball: Any, screen_width: int, screen_height: int) -> str:
    """
    Determine the collision response when the ball hits a wall.
    
    Args:
        ball: The ball object with a rect attribute
        screen_width: Width of the game screen
        screen_height: Height of the game screen
        
    Returns:
        str: Direction of bounce ('horizontal', 'vertical', or 'both')
    """
    # Check if ball hits left or right wall
    if ball.rect.left <= 0 or ball.rect.right >= screen_width:
        return 'horizontal'
    
    # Check if ball hits top wall
    if ball.rect.top <= 0:
        return 'vertical'
    
    # Ball didn't hit any wall
    return 'none'
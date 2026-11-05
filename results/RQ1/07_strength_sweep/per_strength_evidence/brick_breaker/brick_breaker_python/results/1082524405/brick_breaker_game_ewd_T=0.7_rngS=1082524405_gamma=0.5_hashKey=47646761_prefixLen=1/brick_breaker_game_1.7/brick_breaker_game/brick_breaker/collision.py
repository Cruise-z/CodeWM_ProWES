"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure logic functions for detecting collisions
between game entities and determining appropriate responses.
"""

import pygame
from typing import Any


def check_collision(obj1: Any, obj2: Any) -> bool:
    """
    Check if two objects collide based on their rect attributes.
    
    This function performs axis-aligned bounding box (AABB) collision detection
    between two objects that have rect attributes with x, y, width, and height properties.
    
    Args:
        obj1: First object with a rect attribute
        obj2: Second object with a rect attribute
        
    Returns:
        True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_paddle_collision(ball: Any, paddle: Any) -> None:
    """
    Handle collision response between ball and paddle.
    
    This function updates the ball's direction when it collides with the paddle.
    The ball bounces upward when hitting the paddle.
    
    Args:
        ball: The ball object that collided with the paddle
        paddle: The paddle object that was collided with
    """
    # Simple vertical bounce when hitting the paddle
    ball.bounce('y')


def handle_ball_brick_collision(ball: Any, brick: Any) -> None:
    """
    Handle collision response between ball and brick.
    
    This function updates the ball's direction and marks the brick as destroyed
    when the ball hits a brick.
    
    Args:
        ball: The ball object that collided with the brick
        brick: The brick object that was collided with
    """
    # Mark brick as destroyed
    brick.destroy()
    
    # Simple vertical bounce when hitting a brick
    ball.bounce('y')


def handle_wall_collisions(ball: Any, screen_width: int, screen_height: int) -> None:
    """
    Handle wall collision responses for the ball.
    
    This function reverses the ball's direction when it hits the screen boundaries.
    
    Args:
        ball: The ball object that may have hit a wall
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Left and right wall collisions
    if ball.rect.left <= 0 or ball.rect.right >= screen_width:
        ball.bounce('x')
    
    # Top wall collision
    if ball.rect.top <= 0:
        ball.bounce('y')
    
    # Bottom wall collision (lose condition)
    if ball.rect.bottom >= screen_height:
        ball.bounce('y')
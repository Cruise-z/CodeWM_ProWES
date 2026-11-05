"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between game entities
and determining appropriate responses based on the collision type.
"""

import pygame
from typing import Any, Tuple


def check_collision(obj1: Any, obj2: Any) -> bool:
    """
    Check if two game objects collide based on their rect attributes.
    
    Args:
        obj1: First game object with a rect attribute
        obj2: Second game object with a rect attribute
        
    Returns:
        True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_paddle_collision(ball: Any, paddle: Any) -> None:
    """
    Handle collision response between ball and paddle.
    
    This function modifies the ball's vertical velocity to simulate a bounce
    off the paddle, with some variation based on where the ball hits the paddle.
    
    Args:
        ball: The ball object with rect and speed attributes
        paddle: The paddle object with rect attribute
    """
    # Calculate where the ball hits the paddle (0.0 = left edge, 1.0 = right edge)
    relative_x = (ball.rect.centerx - paddle.rect.centerx) / (paddle.rect.width / 2)
    
    # Adjust bounce angle based on hit position
    # The closer to the edge, the sharper the angle
    bounce_angle = relative_x * 0.8  # Scale to reasonable range
    
    # Reverse vertical direction and apply angle adjustment
    ball.speed_y = -abs(ball.speed_y)  # Always bounce up
    ball.speed_x = bounce_angle * abs(ball.speed_x)  # Adjust horizontal speed


def handle_ball_brick_collision(ball: Any, brick: Any) -> None:
    """
    Handle collision response between ball and brick.
    
    This function modifies the ball's velocity to simulate a bounce
    off the brick and marks the brick as destroyed.
    
    Args:
        ball: The ball object with rect and speed attributes
        brick: The brick object with rect and destroyed attributes
    """
    # Determine which side of the brick was hit
    # Get the overlap on each axis
    overlap_x = min(ball.rect.right - brick.rect.left, brick.rect.right - ball.rect.left)
    overlap_y = min(ball.rect.bottom - brick.rect.top, brick.rect.bottom - ball.rect.top)
    
    # Decide which axis to bounce based on the smaller overlap
    if overlap_x < overlap_y:
        # Horizontal collision (left or right side)
        ball.bounce('horizontal')
    else:
        # Vertical collision (top or bottom)
        ball.bounce('vertical')
    
    # Destroy the brick
    brick.destroy()


def handle_wall_collision(ball: Any, screen_width: int, screen_height: int) -> None:
    """
    Handle collision response between ball and game boundaries.
    
    This function modifies the ball's velocity when it hits the screen edges.
    
    Args:
        ball: The ball object with rect and speed attributes
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Left and right wall collisions
    if ball.rect.left <= 0 or ball.rect.right >= screen_width:
        ball.bounce('horizontal')
    
    # Top wall collision
    if ball.rect.top <= 0:
        ball.bounce('vertical')
    
    # Bottom wall collision (lose condition)
    if ball.rect.bottom >= screen_height:
        # In a real implementation, this might trigger a game over state
        # For now, we'll just reverse vertical direction to keep the ball in play
        ball.bounce('vertical')
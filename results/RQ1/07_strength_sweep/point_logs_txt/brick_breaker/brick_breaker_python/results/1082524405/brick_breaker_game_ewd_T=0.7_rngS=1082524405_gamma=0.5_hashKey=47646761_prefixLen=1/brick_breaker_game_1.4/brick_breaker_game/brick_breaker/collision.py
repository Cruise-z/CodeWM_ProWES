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
    ball.speed_x = bounce_angle * 5.0   # Apply horizontal adjustment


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
    # Calculate overlap on each axis
    dx = ball.rect.centerx - brick.rect.centerx
    dy = ball.rect.centery - brick.rect.centery
    width = (ball.rect.width + brick.rect.width) / 2
    height = (ball.rect.height + brick.rect.height) / 2
    
    # Calculate overlap ratios
    overlap_x = width - abs(dx)
    overlap_y = height - abs(dy)
    
    # Determine which axis had less overlap (i.e., which side was hit)
    if overlap_x >= overlap_y:
        # Vertical collision (top or bottom)
        ball.speed_y = -ball.speed_y
    else:
        # Horizontal collision (left or right)
        ball.speed_x = -ball.speed_x
    
    # Destroy the brick
    brick.destroy()


def handle_wall_collision(ball: Any, screen_width: int, screen_height: int) -> None:
    """
    Handle collision response between ball and game boundaries.
    
    This function modifies the ball's velocity when it hits the edges of the screen.
    
    Args:
        ball: The ball object with rect and speed attributes
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Left and right wall collisions
    if ball.rect.left <= 0 or ball.rect.right >= screen_width:
        ball.speed_x = -ball.speed_x
    
    # Top wall collision
    if ball.rect.top <= 0:
        ball.speed_y = -ball.speed_y
    
    # Bottom wall collision (lose life)
    if ball.rect.bottom >= screen_height:
        # Reset ball position to center
        ball.rect.center = (screen_width // 2, screen_height // 2)
        # Reset speed (but keep same magnitude)
        ball.speed_x = abs(ball.speed_x) if ball.speed_x < 0 else ball.speed_x
        ball.speed_y = abs(ball.speed_y) if ball.speed_y < 0 else ball.speed_y
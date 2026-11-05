"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure collision rules used to determine when game
entities interact with each other.
"""

import pygame
from typing import Any


def check_collision(obj1: Any, obj2: Any) -> bool:
    """
    Check if two game objects collide based on their rectangular bounds.
    
    Args:
        obj1: First game object with a 'rect' attribute (pygame.Rect)
        obj2: Second game object with a 'rect' attribute (pygame.Rect)
        
    Returns:
        True if the rectangles of the two objects overlap, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_paddle_collision(ball: Any, paddle: Any) -> None:
    """
    Handle collision response between ball and paddle.
    
    This function modifies the ball's velocity to simulate a bounce off the paddle.
    
    Args:
        ball: The ball object with a 'rect' and 'speed_y' attribute
        paddle: The paddle object with a 'rect' attribute
    """
    # Simple bounce logic - reverse vertical direction
    ball.speed_y = -abs(ball.speed_y)


def handle_ball_brick_collision(ball: Any, brick: Any) -> None:
    """
    Handle collision response between ball and brick.
    
    This function modifies the ball's velocity to simulate a bounce off the brick
    and marks the brick as destroyed.
    
    Args:
        ball: The ball object with a 'rect', 'speed_x', and 'speed_y' attribute
        brick: The brick object with a 'rect' and 'destroy' method
    """
    # Determine bounce direction based on overlap
    dx = ball.rect.centerx - brick.rect.centerx
    dy = ball.rect.centery - brick.rect.centery
    
    # Simple bounce logic - reverse appropriate axis
    if abs(dx) > abs(dy):
        ball.speed_x = -ball.speed_x
    else:
        ball.speed_y = -ball.speed_y
    
    # Destroy the brick
    brick.destroy()
"""
Collision detection rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between
game entities and determining appropriate responses.
"""

import pygame
from typing import Any


def check_collision(obj1: Any, obj2: Any) -> bool:
    """
    Check if two objects collide based on their rectangular bounds.
    
    This function determines if two pygame.Rect objects intersect.
    It uses pygame's built-in collide_rect method for accurate collision detection.
    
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
    
    This function reverses the ball's vertical direction when it hits the paddle,
    and optionally modifies the horizontal direction based on where the ball
    hits the paddle.
    
    Args:
        ball: The ball object with rect and speed attributes
        paddle: The paddle object with rect attribute
    """
    # Reverse vertical direction on hit
    ball.bounce(vertical=True)
    
    # Optional: change horizontal direction based on where ball hits paddle
    # Calculate relative hit position (-1.0 to 1.0)
    relative_intercept_x = (paddle.rect.centerx - ball.rect.centerx) / (paddle.rect.width / 2)
    
    # Adjust horizontal speed based on hit position
    # This creates a more dynamic gameplay experience
    ball.speed_x = -relative_intercept_x * abs(ball.speed_x)


def handle_ball_brick_collision(ball: Any, brick: Any) -> None:
    """
    Handle collision response between ball and brick.
    
    This function reverses the ball's direction when it hits a brick
    and marks the brick as destroyed.
    
    Args:
        ball: The ball object with rect and speed attributes
        brick: The brick object with rect and destroy method
    """
    # Determine which side was hit and bounce accordingly
    # Simple approach: bounce in both directions when hitting a brick
    ball.bounce(horizontal=True, vertical=True)
    
    # Destroy the brick
    brick.destroy()
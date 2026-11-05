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
    
    This function determines if two pygame.Rect-based objects are overlapping
    by comparing their bounding rectangles.
    
    Args:
        obj1: First object with a rect attribute (pygame.Rect)
        obj2: Second object with a rect attribute (pygame.Rect)
        
    Returns:
        True if the objects' rectangles intersect, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_paddle_collision(ball: Any, paddle: Any) -> None:
    """
    Handle collision response between ball and paddle.
    
    This function updates the ball's direction when it collides with the paddle.
    The ball bounces vertically upward when hitting the paddle.
    
    Args:
        ball: The Ball object involved in collision
        paddle: The Paddle object involved in collision
    """
    # Reverse vertical direction to bounce the ball upward
    ball.bounce(vertical=True)


def handle_ball_brick_collision(ball: Any, brick: Any) -> None:
    """
    Handle collision response between ball and brick.
    
    This function destroys the brick and reverses the ball's vertical direction
    when the ball hits a brick.
    
    Args:
        ball: The Ball object involved in collision
        brick: The Brick object involved in collision
    """
    # Destroy the brick
    brick.destroy()
    
    # Reverse vertical direction to bounce the ball
    ball.bounce(vertical=True)
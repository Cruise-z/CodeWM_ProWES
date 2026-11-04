"""
Collision detection rules for the Brick Breaker game.

This module contains pure logic functions for detecting collisions
between game entities and determining appropriate responses.
"""

import pygame
from typing import Union


def check_collision(obj1: Union[pygame.Rect, object], obj2: Union[pygame.Rect, object]) -> bool:
    """
    Check if two objects collide.
    
    Args:
        obj1: First object (either pygame.Rect or object with rect attribute)
        obj2: Second object (either pygame.Rect or object with rect attribute)
        
    Returns:
        True if the objects collide, False otherwise
    """
    # Get rectangles from objects
    rect1 = obj1.rect if hasattr(obj1, 'rect') else obj1
    rect2 = obj2.rect if hasattr(obj2, 'rect') else obj2
    
    # Use pygame's colliderect method to check for collision
    return rect1.colliderect(rect2)


def handle_ball_paddle_collision(ball: object, paddle: object) -> None:
    """
    Handle collision between ball and paddle.
    
    Args:
        ball: The ball object (must have rect and dy attributes)
        paddle: The paddle object (must have rect attribute)
    """
    if check_collision(ball, paddle):
        # Reverse vertical direction of ball
        ball.dy = -abs(ball.dy)


def handle_ball_brick_collision(ball: object, brick: object) -> bool:
    """
    Handle collision between ball and brick.
    
    Args:
        ball: The ball object (must have rect and dx/dy attributes)
        brick: The brick object (must have rect attribute)
        
    Returns:
        True if collision occurred and brick was destroyed, False otherwise
    """
    if check_collision(ball, brick):
        # Determine collision side to decide bounce direction
        ball_rect = ball.rect
        brick_rect = brick.rect
        
        # Calculate overlap in both directions
        overlap_x = min(ball_rect.right - brick_rect.left, brick_rect.right - ball_rect.left)
        overlap_y = min(ball_rect.bottom - brick_rect.top, brick_rect.bottom - ball_rect.top)
        
        # Decide bounce direction based on smaller overlap
        if overlap_x < overlap_y:
            # Horizontal collision
            ball.dx = -ball.dx
        else:
            # Vertical collision
            ball.dy = -ball.dy
            
        # Destroy the brick
        brick.destroy()
        return True
        
    return False
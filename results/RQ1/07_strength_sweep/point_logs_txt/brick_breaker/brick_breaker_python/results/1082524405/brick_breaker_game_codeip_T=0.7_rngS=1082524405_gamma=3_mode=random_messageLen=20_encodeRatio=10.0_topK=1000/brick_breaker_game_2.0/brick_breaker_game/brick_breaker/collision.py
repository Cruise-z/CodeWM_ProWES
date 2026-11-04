"""
Collision detection rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between
game entities and determining appropriate responses.
"""

import pygame
from typing import Union


def check_collision(obj1: Union[pygame.Rect, object], obj2: Union[pygame.Rect, object]) -> bool:
    """
    Check if two objects collide based on their rectangular bounds.
    
    Args:
        obj1: First object with a rect attribute or pygame.Rect instance
        obj2: Second object with a rect attribute or pygame.Rect instance
        
    Returns:
        bool: True if the objects collide, False otherwise
    """
    # Handle case where objects have rect attributes
    if hasattr(obj1, 'rect') and hasattr(obj2, 'rect'):
        return obj1.rect.colliderect(obj2.rect)
    
    # Handle direct pygame.Rect instances
    if isinstance(obj1, pygame.Rect) and isinstance(obj2, pygame.Rect):
        return obj1.colliderect(obj2)
    
    # Fallback: try to get rects from objects
    try:
        rect1 = getattr(obj1, 'rect', None)
        rect2 = getattr(obj2, 'rect', None)
        if rect1 is not None and rect2 is not None:
            return rect1.colliderect(rect2)
    except AttributeError:
        pass
    
    # If we can't determine collision, assume no collision
    return False


def get_collision_direction(ball: object, brick: object) -> str:
    """
    Determine the direction of collision between ball and brick.
    
    Args:
        ball: Ball object with rect attribute
        brick: Brick object with rect attribute
        
    Returns:
        str: Direction of collision ('horizontal', 'vertical', or 'both')
    """
    # Get the rectangles
    ball_rect = ball.rect
    brick_rect = brick.rect
    
    # Calculate overlap in both directions
    overlap_x = min(ball_rect.right, brick_rect.right) - max(ball_rect.left, brick_rect.left)
    overlap_y = min(ball_rect.bottom, brick_rect.bottom) - max(ball_rect.top, brick_rect.top)
    
    # Determine which axis had less overlap
    if overlap_x >= overlap_y:
        # Collision occurred on vertical axis
        return 'vertical'
    else:
        # Collision occurred on horizontal axis
        return 'horizontal'


def handle_ball_brick_collision(ball: object, brick: object) -> None:
    """
    Handle the collision response between ball and brick.
    
    Args:
        ball: Ball object with rect and speed attributes
        brick: Brick object with rect attribute
    """
    # Determine collision direction
    collision_dir = get_collision_direction(ball, brick)
    
    # Bounce the ball
    ball.bounce(collision_dir)
    
    # Destroy the brick
    brick.destroy()
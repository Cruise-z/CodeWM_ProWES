"""Collision detection and response logic for the Brick Breaker game."""

import pygame
from typing import Tuple, Union


def check_collision(rect1: Union[pygame.Rect, Tuple[int, int, int, int]], 
                   rect2: Union[pygame.Rect, Tuple[int, int, int, int]]) -> bool:
    """Check if two rectangles collide.
    
    Args:
        rect1: First rectangle (pygame.Rect or tuple of x, y, width, height)
        rect2: Second rectangle (pygame.Rect or tuple of x, y, width, height)
        
    Returns:
        True if the rectangles overlap, False otherwise
    """
    # Convert tuples to pygame.Rect if needed
    if isinstance(rect1, tuple):
        r1 = pygame.Rect(rect1)
    else:
        r1 = rect1
        
    if isinstance(rect2, tuple):
        r2 = pygame.Rect(rect2)
    else:
        r2 = rect2
    
    return r1.colliderect(r2)


def calculate_bounce_direction(ball_rect: pygame.Rect, obj_rect: pygame.Rect) -> Tuple[bool, bool]:
    """Calculate the bounce direction for a ball colliding with an object.
    
    Determines whether the bounce should be horizontal, vertical, or both,
    based on where the ball hits the object.
    
    Args:
        ball_rect: The ball's bounding rectangle
        obj_rect: The object's bounding rectangle
        
    Returns:
        A tuple of (horizontal_bounce, vertical_bounce) boolean values
    """
    # Calculate the overlap in each axis
    overlap_x = min(ball_rect.right, obj_rect.right) - max(ball_rect.left, obj_rect.left)
    overlap_y = min(ball_rect.bottom, obj_rect.bottom) - max(ball_rect.top, obj_rect.top)
    
    # Determine which axis has less overlap
    if overlap_x > overlap_y:
        # Vertical collision (ball hit top or bottom)
        return False, True
    else:
        # Horizontal collision (ball hit side)
        return True, False
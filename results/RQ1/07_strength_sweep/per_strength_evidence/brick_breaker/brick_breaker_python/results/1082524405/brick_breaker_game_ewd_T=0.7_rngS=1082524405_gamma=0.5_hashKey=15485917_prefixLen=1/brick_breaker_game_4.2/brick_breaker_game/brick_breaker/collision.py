"""
Collision detection and response rules for the brick breaker game.

This module provides pure functions for detecting collisions between game objects
and determining appropriate responses, such as ball bouncing.
"""

import pygame
from typing import Tuple


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """
    Check if two rectangles overlap (collide).
    
    Args:
        rect1: First rectangle to check
        rect2: Second rectangle to check
        
    Returns:
        True if the rectangles overlap, False otherwise
    """
    return rect1.colliderect(rect2)


def calculate_bounce_direction(ball_rect: pygame.Rect, obj_rect: pygame.Rect) -> Tuple[bool, bool]:
    """
    Calculate the bounce direction for a ball colliding with an object.
    
    Determines whether the ball should bounce horizontally, vertically, or both
    based on how it intersected with the object.
    
    Args:
        ball_rect: Rectangle representing the ball's position and size
        obj_rect: Rectangle representing the object's position and size
        
    Returns:
        Tuple of (horizontal_bounce, vertical_bounce) indicating which axes to bounce
    """
    # Calculate the intersection area
    intersection = ball_rect.clip(obj_rect)
    
    # If there's no intersection, return no bounce
    if intersection.width == 0 and intersection.height == 0:
        return False, False
    
    # Determine bounce direction based on relative positions
    # Calculate centers
    ball_center_x = ball_rect.centerx
    ball_center_y = ball_rect.centery
    obj_center_x = obj_rect.centerx
    obj_center_y = obj_rect.centery
    
    # Calculate distances from centers
    dx = ball_center_x - obj_center_x
    dy = ball_center_y - obj_center_y
    
    # Determine which axis had the smaller overlap
    if intersection.width < intersection.height:
        # Horizontal collision (left/right)
        return True, False
    else:
        # Vertical collision (top/bottom)
        return False, True


def handle_ball_collision(ball_rect: pygame.Rect, obj_rect: pygame.Rect) -> Tuple[bool, bool]:
    """
    Handle collision response between ball and another object.
    
    This function determines the appropriate bounce directions and returns
    flags indicating which axes the ball should bounce off.
    
    Args:
        ball_rect: Rectangle representing the ball's position and size
        obj_rect: Rectangle representing the object's position and size
        
    Returns:
        Tuple of (horizontal_bounce, vertical_bounce) flags
    """
    if not check_collision(ball_rect, obj_rect):
        return False, False
    
    return calculate_bounce_direction(ball_rect, obj_rect)
"""
Collision detection and response for the Brick Breaker game.

This module contains pure logic functions for detecting collisions
between game entities and determining appropriate responses.
"""

import pygame
from typing import Union


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """
    Check if two rectangles collide with each other.
    
    Args:
        rect1: First rectangle to check
        rect2: Second rectangle to check
        
    Returns:
        bool: True if the rectangles overlap, False otherwise
    """
    return rect1.colliderect(rect2)


def get_collision_direction(ball_rect: pygame.Rect, object_rect: pygame.Rect) -> str:
    """
    Determine the direction of collision between a ball and another object.
    
    This function determines whether the collision occurred on the
    horizontal or vertical axis, which affects how the ball should bounce.
    
    Args:
        ball_rect: Rectangle representing the ball's position and size
        object_rect: Rectangle representing the object's position and size
        
    Returns:
        str: 'horizontal' if collision was on x-axis, 'vertical' if on y-axis,
             or 'unknown' if unable to determine
    """
    # Calculate the centers of both rectangles
    ball_center_x = ball_rect.centerx
    ball_center_y = ball_rect.centery
    obj_center_x = object_rect.centerx
    obj_center_y = object_rect.centery
    
    # Calculate half-widths and half-heights
    ball_half_width = ball_rect.width / 2
    ball_half_height = ball_rect.height / 2
    obj_half_width = object_rect.width / 2
    obj_half_height = object_rect.height / 2
    
    # Calculate distances between centers
    dx = abs(ball_center_x - obj_center_x)
    dy = abs(ball_center_y - obj_center_y)
    
    # Calculate the overlap on each axis
    overlap_x = ball_half_width + obj_half_width - dx
    overlap_y = ball_half_height + obj_half_height - dy
    
    # Determine which axis has the smaller overlap
    if overlap_x >= overlap_y:
        # Collision happened on vertical axis
        return 'vertical'
    else:
        # Collision happened on horizontal axis
        return 'horizontal'


def handle_ball_collision(ball_rect: pygame.Rect, object_rect: pygame.Rect, 
                         bounce_type: str) -> str:
    """
    Handle collision response for the ball based on the type of object hit.
    
    Args:
        ball_rect: Rectangle representing the ball's position and size
        object_rect: Rectangle representing the object's position and size
        bounce_type: Type of object the ball collided with ('paddle', 'brick', 'wall')
        
    Returns:
        str: Direction of bounce ('horizontal' or 'vertical') 
    """
    # For simplicity, we'll always bounce based on the collision direction
    return get_collision_direction(ball_rect, object_rect)
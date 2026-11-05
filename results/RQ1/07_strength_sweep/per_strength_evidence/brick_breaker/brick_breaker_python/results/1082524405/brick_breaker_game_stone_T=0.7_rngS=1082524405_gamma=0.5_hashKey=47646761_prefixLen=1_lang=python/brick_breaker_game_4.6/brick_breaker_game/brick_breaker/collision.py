"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure logic functions for detecting collisions
between game entities and determining appropriate responses.
"""

import pygame
from typing import Union


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """
    Check if two rectangles collide with each other.
    
    This function determines whether two rectangular areas overlap,
    including cases where they touch at edges or corners.
    
    Args:
        rect1: First rectangle to check
        rect2: Second rectangle to check
        
    Returns:
        bool: True if the rectangles collide, False otherwise
    """
    return rect1.colliderect(rect2)


def get_collision_direction(ball_rect: pygame.Rect, obj_rect: pygame.Rect) -> str:
    """
    Determine the direction of collision between the ball and an object.
    
    This function calculates which side of the object the ball hit
    based on the relative positions and velocities.
    
    Args:
        ball_rect: Rectangle representing the ball's position and size
        obj_rect: Rectangle representing the object's position and size
        
    Returns:
        str: Direction of collision ('horizontal', 'vertical', or 'unknown')
    """
    # Calculate the centers of both rectangles
    ball_center_x = ball_rect.centerx
    ball_center_y = ball_rect.centery
    obj_center_x = obj_rect.centerx
    obj_center_y = obj_rect.centery
    
    # Calculate half-widths and half-heights
    ball_half_width = ball_rect.width / 2
    ball_half_height = ball_rect.height / 2
    obj_half_width = obj_rect.width / 2
    obj_half_height = obj_rect.height / 2
    
    # Calculate distances between centers
    dx = ball_center_x - obj_center_x
    dy = ball_center_y - obj_center_y
    
    # Calculate overlap distances
    overlap_x = ball_half_width + obj_half_width - abs(dx)
    overlap_y = ball_half_height + obj_half_height - abs(dy)
    
    # Determine which axis has less overlap
    if overlap_x >= overlap_y:
        # Collision occurred on vertical axis
        return 'vertical'
    else:
        # Collision occurred on horizontal axis
        return 'horizontal'


def handle_ball_collision(ball_rect: pygame.Rect, obj_rect: pygame.Rect, 
                         ball_speed_x: float, ball_speed_y: float) -> tuple:
    """
    Handle collision response for the ball with an object.
    
    This function determines the new speed values for the ball after
    colliding with an object based on the collision direction.
    
    Args:
        ball_rect: Rectangle representing the ball's position and size
        obj_rect: Rectangle representing the object's position and size
        ball_speed_x: Current horizontal speed of the ball
        ball_speed_y: Current vertical speed of the ball
        
    Returns:
        tuple: New (speed_x, speed_y) values for the ball
    """
    # Determine collision direction
    direction = get_collision_direction(ball_rect, obj_rect)
    
    # Apply bounce based on collision direction
    if direction == 'horizontal':
        new_speed_x = -ball_speed_x
        new_speed_y = ball_speed_y
    elif direction == 'vertical':
        new_speed_x = ball_speed_x
        new_speed_y = -ball_speed_y
    else:
        # Default case - reverse both directions
        new_speed_x = -ball_speed_x
        new_speed_y = -ball_speed_y
    
    return (new_speed_x, new_speed_y)
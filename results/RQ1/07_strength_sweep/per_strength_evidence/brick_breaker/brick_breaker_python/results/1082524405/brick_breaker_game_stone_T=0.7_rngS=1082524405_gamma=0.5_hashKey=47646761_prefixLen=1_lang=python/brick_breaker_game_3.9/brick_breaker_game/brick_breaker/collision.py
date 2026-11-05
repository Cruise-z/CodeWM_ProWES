"""
Collision detection and response rules for the Brick Breaker game.

This module provides pure logic functions for detecting collisions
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


def calculate_bounce_direction(ball_rect: pygame.Rect, object_rect: pygame.Rect) -> str:
    """
    Determine the direction to bounce the ball based on how it hit an object.
    
    This function calculates whether the ball should bounce horizontally,
    vertically, or both, based on the relative positions of the ball and
    the colliding object.
    
    Args:
        ball_rect: Rectangle representing the ball's position and size
        object_rect: Rectangle representing the object's position and size
        
    Returns:
        str: Direction of bounce ('horizontal', 'vertical', or 'both')
    """
    # Calculate the center points of both rectangles
    ball_center_x = ball_rect.centerx
    ball_center_y = ball_rect.centery
    object_center_x = object_rect.centerx
    object_center_y = object_rect.centery
    
    # Calculate the half-widths and half-heights
    ball_half_width = ball_rect.width / 2
    ball_half_height = ball_rect.height / 2
    object_half_width = object_rect.width / 2
    object_half_height = object_rect.height / 2
    
    # Calculate the overlap distances
    overlap_x = ball_half_width + object_half_width - abs(ball_center_x - object_center_x)
    overlap_y = ball_half_height + object_half_height - abs(ball_center_y - object_center_y)
    
    # Determine which axis has less overlap
    if overlap_x >= overlap_y:
        return 'vertical'
    else:
        return 'horizontal'


def handle_ball_collision(ball_rect: pygame.Rect, object_rect: pygame.Rect, 
                         ball_speed_x: float, ball_speed_y: float) -> tuple:
    """
    Handle collision between ball and another object, returning new speeds.
    
    This function calculates the new horizontal and vertical speeds for
    the ball after it collides with an object, based on the angle of impact.
    
    Args:
        ball_rect: Rectangle representing the ball's position and size
        object_rect: Rectangle representing the object's position and size
        ball_speed_x: Current horizontal speed of the ball
        ball_speed_y: Current vertical speed of the ball
        
    Returns:
        tuple: New (speed_x, speed_y) values for the ball
    """
    # Determine the bounce direction
    bounce_direction = calculate_bounce_direction(ball_rect, object_rect)
    
    # Apply bounce based on direction
    if bounce_direction == 'vertical':
        return ball_speed_x, -ball_speed_y
    elif bounce_direction == 'horizontal':
        return -ball_speed_x, ball_speed_y
    else:
        # For both directions (corner collision), reverse both
        return -ball_speed_x, -ball_speed_y
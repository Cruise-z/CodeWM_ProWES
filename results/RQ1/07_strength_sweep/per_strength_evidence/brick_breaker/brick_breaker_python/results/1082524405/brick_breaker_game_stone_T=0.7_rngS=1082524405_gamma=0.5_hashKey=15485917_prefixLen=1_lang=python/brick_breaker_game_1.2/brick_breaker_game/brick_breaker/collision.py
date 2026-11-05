"""
Collision detection and response for the brick breaker game.

This module provides pure collision rules used by the game engine
to determine when objects intersect and how to respond.
"""

import pygame
from typing import Tuple, Union


def check_collision(obj1: pygame.Rect, obj2: pygame.Rect) -> bool:
    """
    Check if two rectangular objects collide with each other.
    
    Args:
        obj1: First object's rectangle (pygame.Rect)
        obj2: Second object's rectangle (pygame.Rect)
        
    Returns:
        bool: True if the rectangles intersect, False otherwise
    """
    return obj1.colliderect(obj2)


def get_collision_side(ball_rect: pygame.Rect, brick_rect: pygame.Rect) -> str:
    """
    Determine which side of a brick the ball collided with.
    
    Args:
        ball_rect: Rectangle representing the ball's position
        brick_rect: Rectangle representing the brick's position
        
    Returns:
        str: The side of the brick that was hit ('top', 'bottom', 'left', 'right')
    """
    # Calculate the overlap on each axis
    left_overlap = ball_rect.right - brick_rect.left
    right_overlap = brick_rect.right - ball_rect.left
    top_overlap = ball_rect.bottom - brick_rect.top
    bottom_overlap = brick_rect.bottom - ball_rect.top
    
    # Find the smallest overlap
    min_overlap = min(left_overlap, right_overlap, top_overlap, bottom_overlap)
    
    # Return the side corresponding to the smallest overlap
    if min_overlap == left_overlap:
        return 'left'
    elif min_overlap == right_overlap:
        return 'right'
    elif min_overlap == top_overlap:
        return 'top'
    else:
        return 'bottom'


def handle_ball_brick_collision(ball_rect: pygame.Rect, brick_rect: pygame.Rect, 
                              ball_speed_x: float, ball_speed_y: float) -> Tuple[float, float]:
    """
    Handle the collision response between ball and brick.
    
    Args:
        ball_rect: Rectangle representing the ball's position
        brick_rect: Rectangle representing the brick's position
        ball_speed_x: Current horizontal speed of the ball
        ball_speed_y: Current vertical speed of the ball
        
    Returns:
        Tuple[float, float]: New horizontal and vertical speeds after collision
    """
    # Get the side of collision
    collision_side = get_collision_side(ball_rect, brick_rect)
    
    # Reverse appropriate speed based on collision side
    new_speed_x = ball_speed_x
    new_speed_y = ball_speed_y
    
    if collision_side in ('left', 'right'):
        new_speed_x = -ball_speed_x
    if collision_side in ('top', 'bottom'):
        new_speed_y = -ball_speed_y
        
    return new_speed_x, new_speed_y
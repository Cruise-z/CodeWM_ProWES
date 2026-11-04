"""Collision detection and response logic for the Brick Breaker game."""

import pygame
from typing import Tuple, Union


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """Check if two rectangles collide.

    Args:
        rect1: First rectangle.
        rect2: Second rectangle.

    Returns:
        True if the rectangles collide, False otherwise.
    """
    return rect1.colliderect(rect2)


def calculate_bounce_direction(ball_rect: pygame.Rect, obj_rect: pygame.Rect) -> str:
    """Calculate the direction of bounce based on where the ball hits the object.

    Args:
        ball_rect: Rectangle representing the ball.
        obj_rect: Rectangle representing the object (paddle or brick).

    Returns:
        The direction of the bounce ('horizontal' or 'vertical').
    """
    # Calculate the overlap in x and y directions
    dx = ball_rect.centerx - obj_rect.centerx
    dy = ball_rect.centery - obj_rect.centery
    
    # Get the half-widths and half-heights
    ball_half_width = ball_rect.width / 2
    ball_half_height = ball_rect.height / 2
    obj_half_width = obj_rect.width / 2
    obj_half_height = obj_rect.height / 2
    
    # Calculate the overlap distances
    overlap_x = ball_half_width + obj_half_width - abs(dx)
    overlap_y = ball_half_height + obj_half_height - abs(dy)
    
    # Determine which axis has less overlap
    if overlap_x >= overlap_y:
        # Vertical collision
        return 'vertical'
    else:
        # Horizontal collision
        return 'horizontal'


def handle_ball_collision(ball_rect: pygame.Rect, obj_rect: pygame.Rect, 
                         ball_speed: Tuple[float, float]) -> Tuple[float, float]:
    """Handle ball collision with an object and return new speed.

    Args:
        ball_rect: Rectangle representing the ball.
        obj_rect: Rectangle representing the object.
        ball_speed: Current speed of the ball (dx, dy).

    Returns:
        New speed of the ball after collision.
    """
    # Calculate bounce direction
    direction = calculate_bounce_direction(ball_rect, obj_rect)
    
    # Update speed based on bounce direction
    new_speed = list(ball_speed)
    if direction == 'horizontal':
        new_speed[0] = -new_speed[0]
    elif direction == 'vertical':
        new_speed[1] = -new_speed[1]
        
    return tuple(new_speed)
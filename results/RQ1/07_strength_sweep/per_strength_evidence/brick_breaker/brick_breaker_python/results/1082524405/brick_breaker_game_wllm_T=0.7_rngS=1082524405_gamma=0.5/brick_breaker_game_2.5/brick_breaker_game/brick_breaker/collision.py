"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure collision rules that determine when objects
interact and how they should respond, without side effects or game state changes.
"""

from typing import Tuple, Union
import pygame


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """
    Check if two rectangles collide.

    Args:
        rect1: First rectangle to check
        rect2: Second rectangle to check

    Returns:
        True if the rectangles overlap, False otherwise
    """
    return rect1.colliderect(rect2)


def get_collision_direction(ball_rect: pygame.Rect, object_rect: pygame.Rect) -> str:
    """
    Determine the direction of collision between the ball and another object.

    Args:
        ball_rect: Rectangle representing the ball's position and size
        object_rect: Rectangle representing the object's position and size

    Returns:
        String indicating the collision direction ('horizontal', 'vertical', or 'both')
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

    # Calculate the distance between centers
    dx = ball_center_x - object_center_x
    dy = ball_center_y - object_center_y

    # Calculate the sum of half-widths and half-heights
    width_sum = ball_half_width + object_half_width
    height_sum = ball_half_height + object_half_height

    # Determine collision direction based on which axis has less overlap
    if abs(dx) <= width_sum and abs(dy) <= height_sum:
        # Calculate overlaps
        overlap_x = width_sum - abs(dx)
        overlap_y = height_sum - abs(dy)

        # Determine direction based on smallest overlap
        if overlap_x < overlap_y:
            # Horizontal collision
            return 'horizontal'
        else:
            # Vertical collision
            return 'vertical'
    else:
        # No collision
        return 'none'


def handle_ball_paddle_collision(ball_rect: pygame.Rect, paddle_rect: pygame.Rect) -> str:
    """
    Handle collision response between ball and paddle.

    Args:
        ball_rect: Rectangle representing the ball's position and size
        paddle_rect: Rectangle representing the paddle's position and size

    Returns:
        String indicating the bounce direction ('horizontal', 'vertical', or 'both')
    """
    # Check if collision occurred
    if not check_collision(ball_rect, paddle_rect):
        return 'none'
    
    # Determine the collision direction
    return get_collision_direction(ball_rect, paddle_rect)


def handle_ball_brick_collision(ball_rect: pygame.Rect, brick_rect: pygame.Rect) -> str:
    """
    Handle collision response between ball and brick.

    Args:
        ball_rect: Rectangle representing the ball's position and size
        brick_rect: Rectangle representing the brick's position and size

    Returns:
        String indicating the bounce direction ('horizontal', 'vertical', or 'both')
    """
    # Check if collision occurred
    if not check_collision(ball_rect, brick_rect):
        return 'none'
    
    # Determine the collision direction
    return get_collision_direction(ball_rect, brick_rect)
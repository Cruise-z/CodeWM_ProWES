"""
Collision detection rules for the Brick Breaker game.

This module contains pure logic functions for detecting collisions
between game entities such as the ball and bricks, or the ball and paddle.
"""

import pygame
from typing import Union


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """
    Check if two rectangles collide.

    Args:
        rect1: First rectangle to check
        rect2: Second rectangle to check

    Returns:
        True if the rectangles intersect, False otherwise
    """
    return rect1.colliderect(rect2)


def get_collision_direction(ball_rect: pygame.Rect, other_rect: pygame.Rect) -> str:
    """
    Determine the direction of collision between the ball and another object.

    Args:
        ball_rect: Rectangle representing the ball
        other_rect: Rectangle representing the other object

    Returns:
        String indicating collision direction ('horizontal', 'vertical', or 'both')
    """
    # Calculate the overlap in x and y directions
    dx = ball_rect.centerx - other_rect.centerx
    dy = ball_rect.centery - other_rect.centery
    
    # Calculate half-widths and half-heights
    ball_half_width = ball_rect.width / 2
    ball_half_height = ball_rect.height / 2
    other_half_width = other_rect.width / 2
    other_half_height = other_rect.height / 2
    
    # Calculate overlap amounts
    overlap_x = ball_half_width + other_half_width - abs(dx)
    overlap_y = ball_half_height + other_half_height - abs(dy)
    
    # Determine collision direction based on smallest overlap
    if overlap_x >= overlap_y:
        # Collision occurred on vertical axis
        return 'vertical'
    else:
        # Collision occurred on horizontal axis
        return 'horizontal'


def handle_ball_collision(ball_rect: pygame.Rect, other_rect: pygame.Rect, 
                        bounce_direction: str) -> None:
    """
    Handle collision response for the ball.

    Args:
        ball_rect: Rectangle representing the ball
        other_rect: Rectangle representing the object the ball collided with
        bounce_direction: Direction of bounce ('horizontal', 'vertical', or 'both')
    """
    if bounce_direction == 'horizontal':
        ball_rect.x += 1  # Small adjustment to prevent sticking
    elif bounce_direction == 'vertical':
        ball_rect.y += 1  # Small adjustment to prevent sticking
    elif bounce_direction == 'both':
        ball_rect.x += 1  # Small adjustment to prevent sticking
        ball_rect.y += 1  # Small adjustment to prevent sticking
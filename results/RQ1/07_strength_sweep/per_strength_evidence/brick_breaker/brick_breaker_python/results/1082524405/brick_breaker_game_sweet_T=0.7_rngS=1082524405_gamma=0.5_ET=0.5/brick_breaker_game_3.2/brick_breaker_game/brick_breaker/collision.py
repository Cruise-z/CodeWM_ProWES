"""
Collision detection rules for the Brick Breaker game.

This module contains pure collision detection functions used by the game logic.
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
        True if the rectangles collide, False otherwise
    """
    return rect1.colliderect(rect2)


def ball_paddle_collision(ball_rect: pygame.Rect, paddle_rect: pygame.Rect) -> bool:
    """
    Check if the ball collides with the paddle.

    Args:
        ball_rect: Rectangle representing the ball's position and size
        paddle_rect: Rectangle representing the paddle's position and size

    Returns:
        True if collision occurs, False otherwise
    """
    return check_collision(ball_rect, paddle_rect)


def ball_brick_collision(ball_rect: pygame.Rect, brick_rect: pygame.Rect) -> bool:
    """
    Check if the ball collides with a brick.

    Args:
        ball_rect: Rectangle representing the ball's position and size
        brick_rect: Rectangle representing the brick's position and size

    Returns:
        True if collision occurs, False otherwise
    """
    return check_collision(ball_rect, brick_rect)


def wall_collision(ball_rect: pygame.Rect, screen_width: int, screen_height: int) -> dict:
    """
    Check for collisions with screen walls and determine bounce directions.

    Args:
        ball_rect: Rectangle representing the ball's position and size
        screen_width: Width of the game screen
        screen_height: Height of the game screen

    Returns:
        Dictionary containing bounce directions (horizontal, vertical, none)
    """
    bounce = {'horizontal': False, 'vertical': False, 'none': True}
    
    # Check left and right walls
    if ball_rect.left <= 0 or ball_rect.right >= screen_width:
        bounce['horizontal'] = True
        bounce['none'] = False
    
    # Check top and bottom walls
    if ball_rect.top <= 0 or ball_rect.bottom >= screen_height:
        bounce['vertical'] = True
        bounce['none'] = False
        
    return bounce
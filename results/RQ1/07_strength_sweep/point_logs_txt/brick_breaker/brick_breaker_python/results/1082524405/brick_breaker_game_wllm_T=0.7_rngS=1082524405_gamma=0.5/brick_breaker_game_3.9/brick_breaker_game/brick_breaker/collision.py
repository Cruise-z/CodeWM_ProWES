"""
Collision detection rules for the Brick Breaker game.

This module contains pure collision detection functions used by the game logic.
"""

import pygame
from typing import Tuple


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


def ball_paddle_collision(ball: 'Ball', paddle: 'Paddle') -> bool:
    """
    Check if the ball collides with the paddle.

    Args:
        ball: The ball object
        paddle: The paddle object

    Returns:
        True if collision occurs, False otherwise
    """
    return check_collision(ball.rect, paddle.rect)


def ball_brick_collision(ball: 'Ball', brick: 'Brick') -> bool:
    """
    Check if the ball collides with a brick.

    Args:
        ball: The ball object
        brick: The brick object

    Returns:
        True if collision occurs, False otherwise
    """
    return check_collision(ball.rect, brick.rect)


def wall_collision(ball: 'Ball', screen_width: int, screen_height: int) -> Tuple[bool, bool, bool]:
    """
    Check if the ball collides with screen walls.

    Args:
        ball: The ball object
        screen_width: Width of the game screen
        screen_height: Height of the game screen

    Returns:
        Tuple of (left_wall_collision, right_wall_collision, top_wall_collision)
    """
    left_collision = ball.rect.left <= 0
    right_collision = ball.rect.right >= screen_width
    top_collision = ball.rect.top <= 0
    
    return (left_collision, right_collision, top_collision)
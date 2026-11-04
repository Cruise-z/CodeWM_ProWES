"""
Collision detection and response rules for the brick breaker game.

This module implements the core collision detection logic used by the game,
including ball-paddle, ball-brick, and wall collisions.
"""

import pygame
from typing import Tuple, Optional


def check_collision(obj1: pygame.Rect, obj2: pygame.Rect) -> bool:
    """
    Check if two rectangles collide.

    Args:
        obj1: First rectangle to check
        obj2: Second rectangle to check

    Returns:
        True if the rectangles intersect, False otherwise
    """
    return obj1.colliderect(obj2)


def handle_ball_paddle_collision(ball: pygame.Rect, paddle: pygame.Rect) -> Tuple[bool, bool]:
    """
    Handle collision between ball and paddle.

    Args:
        ball: Ball's rectangle
        paddle: Paddle's rectangle

    Returns:
        Tuple of (horizontal_bounce, vertical_bounce) indicating which directions to bounce
    """
    # Check if ball is colliding with paddle
    if not check_collision(ball, paddle):
        return False, False
    
    # Determine bounce direction based on where ball hits paddle
    # Horizontal bounce if ball hits side of paddle
    horizontal_bounce = False
    vertical_bounce = False
    
    # Ball hits top of paddle
    if ball.bottom <= paddle.top + 10 and ball.centery < paddle.centery:
        vertical_bounce = True
    # Ball hits bottom of paddle
    elif ball.top >= paddle.bottom - 10 and ball.centery > paddle.centery:
        vertical_bounce = True
    # Ball hits side of paddle
    else:
        horizontal_bounce = True
    
    return horizontal_bounce, vertical_bounce


def handle_ball_wall_collision(ball: pygame.Rect, screen_width: int, screen_height: int) -> Tuple[bool, bool, bool]:
    """
    Handle collision between ball and screen walls.

    Args:
        ball: Ball's rectangle
        screen_width: Width of the screen
        screen_height: Height of the screen

    Returns:
        Tuple of (left_wall_collision, right_wall_collision, top_wall_collision)
    """
    left_wall_collision = ball.left <= 0
    right_wall_collision = ball.right >= screen_width
    top_wall_collision = ball.top <= 0
    
    return left_wall_collision, right_wall_collision, top_wall_collision


def handle_ball_brick_collision(ball: pygame.Rect, brick: pygame.Rect) -> bool:
    """
    Handle collision between ball and brick.

    Args:
        ball: Ball's rectangle
        brick: Brick's rectangle

    Returns:
        True if collision occurred, False otherwise
    """
    return check_collision(ball, brick)
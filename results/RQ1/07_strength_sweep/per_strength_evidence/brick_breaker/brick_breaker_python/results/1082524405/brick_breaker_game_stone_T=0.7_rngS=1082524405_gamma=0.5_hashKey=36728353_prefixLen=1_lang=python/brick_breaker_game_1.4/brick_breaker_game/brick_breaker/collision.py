"""
Collision detection and response rules for the brick breaker game.

This module implements the core collision detection logic used by the game,
including ball-paddle, ball-brick, and wall collisions.
"""

import pygame
from typing import Optional


def check_collision(obj1: pygame.Rect, obj2: pygame.Rect) -> bool:
    """
    Check if two rectangles collide.

    Args:
        obj1: First rectangle (pygame.Rect)
        obj2: Second rectangle (pygame.Rect)

    Returns:
        True if the rectangles intersect, False otherwise
    """
    return obj1.colliderect(obj2)


def handle_ball_paddle_collision(ball: pygame.Rect, paddle: pygame.Rect) -> Optional[str]:
    """
    Handle collision between ball and paddle.

    Args:
        ball: Ball's rectangle
        paddle: Paddle's rectangle

    Returns:
        String indicating collision type ('horizontal', 'vertical', or None)
    """
    # Check if ball is moving downward and collides with paddle
    if ball.bottom >= paddle.top and ball.top <= paddle.bottom:
        # Determine side of collision
        if ball.left <= paddle.right and ball.right >= paddle.left:
            # Collision occurred - determine if it was horizontal or vertical
            # Calculate overlap on both axes
            left_overlap = ball.right - paddle.left
            right_overlap = paddle.right - ball.left
            top_overlap = ball.bottom - paddle.top
            bottom_overlap = paddle.bottom - ball.top
            
            # Find minimum overlap to determine collision side
            min_overlap = min(left_overlap, right_overlap, top_overlap, bottom_overlap)
            
            if min_overlap == top_overlap or min_overlap == bottom_overlap:
                return 'vertical'
            else:
                return 'horizontal'
    
    return None


def handle_ball_wall_collision(ball: pygame.Rect, screen_width: int, screen_height: int) -> tuple[bool, bool]:
    """
    Handle collision between ball and walls.

    Args:
        ball: Ball's rectangle
        screen_width: Width of the screen
        screen_height: Height of the screen

    Returns:
        Tuple of (hit_left_or_right, hit_top_or_bottom) indicating which walls were hit
    """
    hit_left_or_right = False
    hit_top_or_bottom = False
    
    # Check left/right walls
    if ball.left <= 0 or ball.right >= screen_width:
        hit_left_or_right = True
    
    # Check top/bottom walls
    if ball.top <= 0:
        hit_top_or_bottom = True
    elif ball.bottom >= screen_height:
        # Ball went below the screen (game over condition)
        hit_top_or_bottom = True
        
    return (hit_left_or_right, hit_top_or_bottom)


def handle_ball_brick_collision(ball: pygame.Rect, brick: pygame.Rect) -> Optional[str]:
    """
    Handle collision between ball and brick.

    Args:
        ball: Ball's rectangle
        brick: Brick's rectangle

    Returns:
        String indicating collision type ('horizontal', 'vertical', or None)
    """
    # Check if ball intersects with brick
    if check_collision(ball, brick):
        # Calculate overlap on both axes
        left_overlap = ball.right - brick.left
        right_overlap = brick.right - ball.left
        top_overlap = ball.bottom - brick.top
        bottom_overlap = brick.bottom - ball.top
        
        # Find minimum overlap to determine collision side
        min_overlap = min(left_overlap, right_overlap, top_overlap, bottom_overlap)
        
        if min_overlap == top_overlap or min_overlap == bottom_overlap:
            return 'vertical'
        else:
            return 'horizontal'
    
    return None
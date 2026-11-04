"""Collision detection and response rules for the brick breaker game."""

import pygame
from typing import Tuple


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """
    Check if two rectangles collide.

    Args:
        rect1: First rectangle
        rect2: Second rectangle

    Returns:
        True if rectangles intersect, False otherwise
    """
    return rect1.colliderect(rect2)


def handle_ball_paddle_collision(ball_rect: pygame.Rect, paddle_rect: pygame.Rect) -> Tuple[bool, bool]:
    """
    Handle collision between ball and paddle.

    Args:
        ball_rect: Rectangle representing the ball
        paddle_rect: Rectangle representing the paddle

    Returns:
        Tuple of (horizontal_bounce, vertical_bounce) indicating which directions to bounce
    """
    # Check if ball is colliding with paddle
    if not check_collision(ball_rect, paddle_rect):
        return False, False

    # Determine collision side
    # Calculate center points
    ball_center_x = ball_rect.centerx
    paddle_center_x = paddle_rect.centerx
    
    # Simple bounce logic: bounce vertically when hitting paddle
    # Horizontal bounce depends on where the ball hits the paddle
    horizontal_bounce = False
    vertical_bounce = True
    
    # If ball hits the edge of the paddle, bounce horizontally
    if (ball_center_x < paddle_rect.left) or (ball_center_x > paddle_rect.right):
        horizontal_bounce = True
        
    return horizontal_bounce, vertical_bounce


def handle_ball_brick_collision(ball_rect: pygame.Rect, brick_rect: pygame.Rect) -> Tuple[bool, bool]:
    """
    Handle collision between ball and brick.

    Args:
        ball_rect: Rectangle representing the ball
        brick_rect: Rectangle representing the brick

    Returns:
        Tuple of (horizontal_bounce, vertical_bounce) indicating which directions to bounce
    """
    # Check if ball is colliding with brick
    if not check_collision(ball_rect, brick_rect):
        return False, False

    # Calculate overlap on both axes
    dx = ball_rect.centerx - brick_rect.centerx
    dy = ball_rect.centery - brick_rect.centery
    
    # Calculate half sizes
    ball_half_width = ball_rect.width / 2
    ball_half_height = ball_rect.height / 2
    brick_half_width = brick_rect.width / 2
    brick_half_height = brick_rect.height / 2
    
    # Calculate overlap distances
    overlap_x = ball_half_width + brick_half_width - abs(dx)
    overlap_y = ball_half_height + brick_half_height - abs(dy)
    
    # Determine which axis had less penetration
    if overlap_x >= overlap_y:
        # Vertical collision (top or bottom)
        return False, True
    else:
        # Horizontal collision (left or right)
        return True, False
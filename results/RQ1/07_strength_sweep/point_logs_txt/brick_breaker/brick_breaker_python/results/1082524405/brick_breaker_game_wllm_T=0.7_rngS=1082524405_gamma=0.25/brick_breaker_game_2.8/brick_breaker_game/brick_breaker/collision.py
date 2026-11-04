"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between game entities
and determining appropriate responses.
"""

import pygame
from typing import Tuple, Union


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """
    Check if two rectangles collide with each other.

    Args:
        rect1: First rectangle to check
        rect2: Second rectangle to check

    Returns:
        True if the rectangles overlap, False otherwise
    """
    return rect1.colliderect(rect2)


def handle_ball_brick_collision(ball: 'Ball', brick: 'Brick') -> Tuple[bool, str]:
    """
    Handle collision between ball and brick.

    Args:
        ball: The ball object
        brick: The brick object

    Returns:
        Tuple of (collision_occurred, bounce_direction)
        - collision_occurred: True if collision was detected
        - bounce_direction: 'horizontal', 'vertical', or 'none'
    """
    if brick.destroyed:
        return False, 'none'
        
    if check_collision(ball.rect, brick.rect):
        brick.destroy()
        # Determine bounce direction based on where ball hit the brick
        ball_center_x = ball.rect.centerx
        ball_center_y = ball.rect.centery
        brick_center_x = brick.rect.centerx
        brick_center_y = brick.rect.centery
        
        # Calculate relative positions
        dx = ball_center_x - brick_center_x
        dy = ball_center_y - brick_center_y
        
        # Determine bounce direction based on which side was hit
        if abs(dx) > abs(dy):
            # Horizontal collision (left/right)
            return True, 'horizontal'
        else:
            # Vertical collision (top/bottom)
            return True, 'vertical'
    
    return False, 'none'


def handle_ball_paddle_collision(ball: 'Ball', paddle: 'Paddle') -> Tuple[bool, str]:
    """
    Handle collision between ball and paddle.

    Args:
        ball: The ball object
        paddle: The paddle object

    Returns:
        Tuple of (collision_occurred, bounce_direction)
        - collision_occurred: True if collision was detected
        - bounce_direction: 'horizontal', 'vertical', or 'none'
    """
    if check_collision(ball.rect, paddle.rect):
        # Determine bounce direction based on where ball hit the paddle
        ball_center_y = ball.rect.centery
        paddle_top = paddle.rect.top
        paddle_bottom = paddle.rect.bottom
        paddle_center_y = paddle.rect.centery
        
        # Calculate relative position on paddle
        relative_position = (ball_center_y - paddle_center_y) / (paddle.rect.height / 2)
        
        # Clamp relative position between -1 and 1
        relative_position = max(-1, min(1, relative_position))
        
        # Determine bounce direction based on where ball hit the paddle
        if ball_center_y < paddle_top or ball_center_y > paddle_bottom:
            # Vertical bounce (top/bottom of paddle)
            return True, 'vertical'
        else:
            # Horizontal bounce (sides of paddle)
            return True, 'horizontal'
    
    return False, 'none'


def handle_wall_collisions(ball: 'Ball', screen_width: int, screen_height: int) -> str:
    """
    Handle collisions with screen walls.

    Args:
        ball: The ball object
        screen_width: Width of the game screen
        screen_height: Height of the game screen

    Returns:
        String indicating which wall was hit ('left', 'right', 'top', 'bottom', or 'none')
    """
    if ball.rect.left <= 0:
        return 'left'
    elif ball.rect.right >= screen_width:
        return 'right'
    elif ball.rect.top <= 0:
        return 'top'
    elif ball.rect.bottom >= screen_height:
        return 'bottom'
    else:
        return 'none'
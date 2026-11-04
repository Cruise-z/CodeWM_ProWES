"""
Collision detection and response rules for the brick breaker game.

This module provides pure collision detection functions used by the game logic
to determine when objects intersect and how to respond to those collisions.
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
        True if the rectangles overlap, False otherwise
    """
    return rect1.colliderect(rect2)


def handle_ball_paddle_collision(ball_rect: pygame.Rect, paddle_rect: pygame.Rect) -> tuple[bool, bool]:
    """
    Determine the collision response for ball-paddle interaction.
    
    Args:
        ball_rect: Rectangle representing the ball's position and size
        paddle_rect: Rectangle representing the paddle's position and size
        
    Returns:
        Tuple of (horizontal_bounce, vertical_bounce) indicating which directions to reverse
    """
    # Check if ball and paddle are colliding
    if not check_collision(ball_rect, paddle_rect):
        return False, False
    
    # Calculate the relative position of the ball to the paddle
    ball_center_x = ball_rect.centerx
    paddle_center_x = paddle_rect.centerx
    
    # Determine if the collision is from the side or top/bottom
    # For simplicity, we'll bounce vertically if the ball hits the paddle's top/bottom
    # and horizontally if it hits the sides
    
    # Check if ball hit the top or bottom of the paddle
    if ball_rect.bottom >= paddle_rect.top and ball_rect.top <= paddle_rect.bottom:
        # If ball hit the paddle's side, bounce horizontally
        if ball_center_x < paddle_rect.left or ball_center_x > paddle_rect.right:
            return True, False
        else:
            # If ball hit the paddle's top/bottom, bounce vertically
            return False, True
    
    # Default case - bounce vertically
    return False, True


def handle_ball_brick_collision(ball_rect: pygame.Rect, brick_rect: pygame.Rect) -> tuple[bool, bool]:
    """
    Determine the collision response for ball-brick interaction.
    
    Args:
        ball_rect: Rectangle representing the ball's position and size
        brick_rect: Rectangle representing the brick's position and size
        
    Returns:
        Tuple of (horizontal_bounce, vertical_bounce) indicating which directions to reverse
    """
    # Check if ball and brick are colliding
    if not check_collision(ball_rect, brick_rect):
        return False, False
    
    # Calculate overlap amounts on each axis
    overlap_x = min(
        ball_rect.right - brick_rect.left,
        brick_rect.right - ball_rect.left
    )
    
    overlap_y = min(
        ball_rect.bottom - brick_rect.top,
        brick_rect.bottom - ball_rect.top
    )
    
    # Determine which axis had less overlap - that's the direction of collision
    if overlap_x < overlap_y:
        # Horizontal collision (left or right side)
        return True, False
    else:
        # Vertical collision (top or bottom)
        return False, True
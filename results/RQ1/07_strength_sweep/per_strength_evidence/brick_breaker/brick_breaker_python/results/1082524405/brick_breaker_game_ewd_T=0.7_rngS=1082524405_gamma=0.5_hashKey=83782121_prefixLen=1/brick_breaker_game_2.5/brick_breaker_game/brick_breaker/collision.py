"""
Collision detection and response rules for the Brick Breaker game.

This module provides pure collision detection functions used by the game logic
to determine when entities interact with each other.
"""

from typing import Union
from pygame import Rect


def check_collision(rect1: Rect, rect2: Rect) -> bool:
    """
    Check if two rectangles collide with each other.
    
    This function determines whether two rectangular areas overlap,
    which is used for detecting collisions between game entities
    like the ball and bricks, or the ball and paddle.
    
    Args:
        rect1: First rectangle to check for collision
        rect2: Second rectangle to check for collision
        
    Returns:
        True if the rectangles intersect, False otherwise
    """
    return rect1.colliderect(rect2)


def calculate_bounce_direction(ball_rect: Rect, brick_rect: Rect) -> tuple[bool, bool]:
    """
    Calculate the bounce direction based on how the ball hit the brick.
    
    This function determines whether the ball should bounce horizontally,
    vertically, or both, based on the relative positions of the ball and brick.
    
    Args:
        ball_rect: Rectangle representing the ball's position and size
        brick_rect: Rectangle representing the brick's position and size
        
    Returns:
        A tuple of (horizontal_bounce, vertical_bounce) indicating which
        directions the ball should bounce
    """
    # Calculate the center positions
    ball_center_x = ball_rect.centerx
    ball_center_y = ball_rect.centery
    brick_center_x = brick_rect.centerx
    brick_center_y = brick_rect.centery
    
    # Calculate the overlap amounts
    overlap_x = min(ball_rect.right - brick_rect.left, brick_rect.right - ball_rect.left)
    overlap_y = min(ball_rect.bottom - brick_rect.top, brick_rect.bottom - ball_rect.top)
    
    # Determine bounce direction based on which axis has less overlap
    if overlap_x < overlap_y:
        # Horizontal collision (left or right side)
        return (True, False)
    else:
        # Vertical collision (top or bottom)
        return (False, True)


def check_paddle_collision(ball_rect: Rect, paddle_rect: Rect) -> tuple[bool, bool]:
    """
    Check for collision between ball and paddle, and determine bounce direction.
    
    This function checks if the ball collides with the paddle and calculates
    the appropriate bounce direction based on where the ball hits the paddle.
    
    Args:
        ball_rect: Rectangle representing the ball's position and size
        paddle_rect: Rectangle representing the paddle's position and size
        
    Returns:
        A tuple of (horizontal_bounce, vertical_bounce) indicating which
        directions the ball should bounce
    """
    if not check_collision(ball_rect, paddle_rect):
        return (False, False)
    
    # Calculate the center positions
    ball_center_x = ball_rect.centerx
    paddle_center_x = paddle_rect.centerx
    
    # For paddle collisions, we primarily bounce vertically
    # The horizontal bounce depends on where the ball hits the paddle
    horizontal_bounce = False
    
    # If the ball hits near the edges of the paddle, bounce horizontally
    # This creates a more realistic angle effect
    if abs(ball_center_x - paddle_center_x) > paddle_rect.width * 0.3:
        horizontal_bounce = True
    
    # Always bounce vertically when hitting the paddle
    vertical_bounce = True
    
    return (horizontal_bounce, vertical_bounce)
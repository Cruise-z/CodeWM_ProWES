"""
Collision detection and response rules for the brick breaker game.

This module contains pure collision rules that are used to detect
interactions between game entities and determine appropriate responses.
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


def handle_ball_paddle_collision(ball_rect: pygame.Rect, paddle_rect: pygame.Rect) -> bool:
    """
    Handle collision between ball and paddle.
    
    Args:
        ball_rect: Rectangle representing the ball
        paddle_rect: Rectangle representing the paddle
        
    Returns:
        True if a collision occurred, False otherwise
    """
    if check_collision(ball_rect, paddle_rect):
        # Calculate the relative position of the ball to the paddle
        # to determine where on the paddle the ball hit
        relative_x = (ball_rect.centerx - paddle_rect.centerx) / (paddle_rect.width / 2)
        
        # Adjust the ball's vertical velocity based on where it hit the paddle
        # This creates a more realistic bouncing effect
        ball_rect.bottom = paddle_rect.top
        return True
    return False


def handle_ball_brick_collision(ball_rect: pygame.Rect, brick_rect: pygame.Rect) -> bool:
    """
    Handle collision between ball and brick.
    
    Args:
        ball_rect: Rectangle representing the ball
        brick_rect: Rectangle representing the brick
        
    Returns:
        True if a collision occurred, False otherwise
    """
    if check_collision(ball_rect, brick_rect):
        # Determine which side of the brick was hit
        # Calculate the distance from the ball to each side of the brick
        left_dist = abs(ball_rect.right - brick_rect.left)
        right_dist = abs(ball_rect.left - brick_rect.right)
        top_dist = abs(ball_rect.bottom - brick_rect.top)
        bottom_dist = abs(ball_rect.top - brick_rect.bottom)
        
        # Find the minimum distance
        min_dist = min(left_dist, right_dist, top_dist, bottom_dist)
        
        # Bounce the ball depending on which side was hit
        if min_dist == left_dist or min_dist == right_dist:
            # Hit the left or right side
            return True
        elif min_dist == top_dist or min_dist == bottom_dist:
            # Hit the top or bottom side
            return True
    return False


def handle_wall_collision(ball_rect: pygame.Rect, screen_width: int, screen_height: int) -> tuple:
    """
    Handle collision between ball and screen walls.
    
    Args:
        ball_rect: Rectangle representing the ball
        screen_width: Width of the game screen
        screen_height: Height of the game screen
        
    Returns:
        Tuple of (horizontal_bounce, vertical_bounce) booleans indicating
        which direction the ball should bounce
    """
    horizontal_bounce = False
    vertical_bounce = False
    
    # Check left and right walls
    if ball_rect.left <= 0 or ball_rect.right >= screen_width:
        horizontal_bounce = True
    
    # Check top wall
    if ball_rect.top <= 0:
        vertical_bounce = True
    
    # Check bottom wall (lose condition)
    if ball_rect.bottom >= screen_height:
        vertical_bounce = True
    
    return (horizontal_bounce, vertical_bounce)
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
        
        # Adjust the ball's vertical speed based on where it hit the paddle
        # This creates a more realistic bouncing effect
        ball_speed_y = -abs(ball_rect.centery - paddle_rect.centery) / 10
        
        # Ensure the ball doesn't get stuck
        if ball_speed_y == 0:
            ball_speed_y = -5
            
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
    return check_collision(ball_rect, brick_rect)


def handle_wall_collision(ball_rect: pygame.Rect, screen_width: int, screen_height: int) -> tuple[bool, bool]:
    """
    Handle collision between ball and screen walls.
    
    Args:
        ball_rect: Rectangle representing the ball
        screen_width: Width of the game screen
        screen_height: Height of the game screen
        
    Returns:
        Tuple of (horizontal_collision, vertical_collision)
    """
    horizontal_collision = False
    vertical_collision = False
    
    # Check left and right walls
    if ball_rect.left <= 0 or ball_rect.right >= screen_width:
        horizontal_collision = True
        
    # Check top wall
    if ball_rect.top <= 0:
        vertical_collision = True
        
    # Check bottom wall (lose condition)
    if ball_rect.bottom >= screen_height:
        vertical_collision = True
        
    return (horizontal_collision, vertical_collision)
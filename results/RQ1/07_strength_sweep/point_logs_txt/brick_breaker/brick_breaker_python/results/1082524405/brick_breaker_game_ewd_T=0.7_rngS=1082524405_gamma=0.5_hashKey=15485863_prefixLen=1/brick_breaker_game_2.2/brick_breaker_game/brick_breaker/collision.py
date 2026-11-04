"""
Collision detection and response for the brick breaker game.

This module provides pure collision rules used by the game logic
to detect collisions between game entities and respond appropriately.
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
        ball_rect: Rectangle representing the ball's position and size
        paddle_rect: Rectangle representing the paddle's position and size
        
    Returns:
        True if a collision occurred, False otherwise
    """
    if check_collision(ball_rect, paddle_rect):
        # Calculate where the ball hit the paddle
        # This could be used for more advanced bounce angles
        return True
    return False


def handle_ball_brick_collision(ball_rect: pygame.Rect, brick_rect: pygame.Rect) -> bool:
    """
    Handle collision between ball and brick.
    
    Args:
        ball_rect: Rectangle representing the ball's position and size
        brick_rect: Rectangle representing the brick's position and size
        
    Returns:
        True if a collision occurred, False otherwise
    """
    return check_collision(ball_rect, brick_rect)


def handle_wall_collision(ball_rect: pygame.Rect, screen_width: int, screen_height: int) -> tuple:
    """
    Handle collisions with screen walls.
    
    Args:
        ball_rect: Rectangle representing the ball's position and size
        screen_width: Width of the game screen
        screen_height: Height of the game screen
        
    Returns:
        Tuple of (horizontal_bounce, vertical_bounce) boolean values
    """
    horizontal_bounce = False
    vertical_bounce = False
    
    # Check left and right walls
    if ball_rect.left <= 0 or ball_rect.right >= screen_width:
        horizontal_bounce = True
        
    # Check top wall
    if ball_rect.top <= 0:
        vertical_bounce = True
        
    # Note: No bounce on bottom wall - this means game over
    
    return (horizontal_bounce, vertical_bounce)
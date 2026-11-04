"""Collision detection and response rules for the brick breaker game."""

import pygame
from typing import Tuple


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """Check if two rectangles collide.
    
    Args:
        rect1: First rectangle.
        rect2: Second rectangle.
        
    Returns:
        True if the rectangles collide, False otherwise.
    """
    return rect1.colliderect(rect2)


def handle_wall_collision(ball_rect: pygame.Rect, screen_width: int, screen_height: int) -> Tuple[bool, bool]:
    """Handle collisions with game boundaries (walls).
    
    Args:
        ball_rect: Rectangle representing the ball's position and size.
        screen_width: Width of the game screen.
        screen_height: Height of the game screen.
        
    Returns:
        Tuple of (horizontal_collision, vertical_collision) booleans.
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
    
    return horizontal_collision, vertical_collision


def handle_paddle_collision(ball_rect: pygame.Rect, paddle_rect: pygame.Rect) -> bool:
    """Handle collision between ball and paddle.
    
    Args:
        ball_rect: Rectangle representing the ball's position and size.
        paddle_rect: Rectangle representing the paddle's position and size.
        
    Returns:
        True if collision occurred, False otherwise.
    """
    return check_collision(ball_rect, paddle_rect)


def handle_brick_collision(ball_rect: pygame.Rect, brick_rect: pygame.Rect) -> bool:
    """Handle collision between ball and brick.
    
    Args:
        ball_rect: Rectangle representing the ball's position and size.
        brick_rect: Rectangle representing the brick's position and size.
        
    Returns:
        True if collision occurred, False otherwise.
    """
    return check_collision(ball_rect, brick_rect)
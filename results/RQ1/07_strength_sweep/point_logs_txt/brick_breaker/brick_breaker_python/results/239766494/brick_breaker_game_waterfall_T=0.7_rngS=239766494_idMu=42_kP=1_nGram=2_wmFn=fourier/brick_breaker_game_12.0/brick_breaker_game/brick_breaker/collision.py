"""Collision detection and response rules for the brick breaker game."""

import pygame
from typing import Union


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """Check if two rectangles collide.
    
    Args:
        rect1: First rectangle
        rect2: Second rectangle
        
    Returns:
        True if the rectangles collide, False otherwise
    """
    return rect1.colliderect(rect2)


def handle_ball_paddle_collision(ball_rect: pygame.Rect, paddle_rect: pygame.Rect) -> bool:
    """Handle collision between ball and paddle.
    
    Args:
        ball_rect: Rectangle representing the ball
        paddle_rect: Rectangle representing the paddle
        
    Returns:
        True if collision occurred, False otherwise
    """
    if check_collision(ball_rect, paddle_rect):
        # Simple bounce off paddle - reverse vertical velocity
        return True
    return False


def handle_ball_brick_collision(ball_rect: pygame.Rect, brick_rect: pygame.Rect) -> bool:
    """Handle collision between ball and brick.
    
    Args:
        ball_rect: Rectangle representing the ball
        brick_rect: Rectangle representing the brick
        
    Returns:
        True if collision occurred, False otherwise
    """
    if check_collision(ball_rect, brick_rect):
        # Simple bounce off brick - reverse appropriate velocity
        return True
    return False


def handle_wall_collisions(ball_rect: pygame.Rect, screen_width: int, screen_height: int) -> tuple[bool, bool]:
    """Handle collisions with game walls.
    
    Args:
        ball_rect: Rectangle representing the ball
        screen_width: Width of the game screen
        screen_height: Height of the game screen
        
    Returns:
        Tuple of (horizontal_bounce, vertical_bounce)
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
    
    return horizontal_bounce, vertical_bounce
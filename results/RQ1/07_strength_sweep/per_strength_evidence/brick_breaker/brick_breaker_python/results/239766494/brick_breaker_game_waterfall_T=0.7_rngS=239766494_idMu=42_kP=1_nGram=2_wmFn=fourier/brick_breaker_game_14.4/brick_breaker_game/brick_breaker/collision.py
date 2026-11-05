"""Collision detection and response rules for the brick breaker game."""

import pygame
from typing import Union


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """Check if two rectangles collide.
    
    Args:
        rect1: First rectangle.
        rect2: Second rectangle.
        
    Returns:
        True if the rectangles collide, False otherwise.
    """
    return rect1.colliderect(rect2)


def handle_ball_paddle_collision(ball_rect: pygame.Rect, paddle_rect: pygame.Rect) -> bool:
    """Handle collision between ball and paddle.
    
    Args:
        ball_rect: Rectangle representing the ball.
        paddle_rect: Rectangle representing the paddle.
        
    Returns:
        True if a collision occurred, False otherwise.
    """
    if check_collision(ball_rect, paddle_rect):
        # Simple bounce off paddle - reverse vertical velocity
        return True
    return False


def handle_ball_brick_collision(ball_rect: pygame.Rect, brick_rect: pygame.Rect) -> bool:
    """Handle collision between ball and brick.
    
    Args:
        ball_rect: Rectangle representing the ball.
        brick_rect: Rectangle representing the brick.
        
    Returns:
        True if a collision occurred, False otherwise.
    """
    if check_collision(ball_rect, brick_rect):
        # Simple bounce off brick - reverse both velocities
        return True
    return False
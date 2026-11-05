"""
Collision detection and response for the brick breaker game.

This module provides functions for detecting collisions between game entities
and handling appropriate responses.
"""

import pygame
from typing import Tuple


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


def handle_ball_paddle_collision(ball: 'Ball', paddle: 'Paddle') -> None:
    """
    Handle collision between ball and paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    if check_collision(ball.get_rect(), paddle.get_rect()):
        # Bounce the ball upward when hitting the paddle
        ball.bounce(vertical=True)
        
        # Add some horizontal movement based on where the ball hits the paddle
        paddle_center = paddle.x + paddle.width / 2
        ball_center = ball.x
        offset = (ball_center - paddle_center) / (paddle.width / 2)
        
        # Adjust the horizontal direction based on where the ball hits the paddle
        ball.dx = offset * 5


def handle_ball_brick_collision(ball: 'Ball', brick: 'Brick') -> bool:
    """
    Handle collision between ball and brick.
    
    Args:
        ball: The ball object
        brick: The brick object
        
    Returns:
        True if the brick was destroyed, False otherwise
    """
    if not brick.alive:
        return False
        
    if check_collision(ball.get_rect(), brick.get_rect()):
        # Determine which side of the brick was hit
        ball_rect = ball.get_rect()
        brick_rect = brick.get_rect()
        
        # Calculate overlap on both axes
        dx = min(abs(ball_rect.right - brick_rect.left), abs(ball_rect.left - brick_rect.right))
        dy = min(abs(ball_rect.bottom - brick_rect.top), abs(ball_rect.top - brick_rect.bottom))
        
        # Decide which axis to bounce based on the smaller overlap
        if dx < dy:
            ball.bounce(horizontal=True)
        else:
            ball.bounce(vertical=True)
            
        # Destroy the brick
        brick.destroy()
        return True
        
    return False
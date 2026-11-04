"""
Collision detection and response rules for the brick breaker game.

This module contains pure functions for detecting collisions between game objects
and determining appropriate responses.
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


def handle_ball_paddle_collision(ball: 'Ball', paddle: 'Paddle') -> None:
    """
    Handle collision between ball and paddle.

    Args:
        ball: The ball object
        paddle: The paddle object
    """
    if check_collision(ball.rect, paddle.rect):
        # Calculate bounce angle based on where ball hits paddle
        # Ball hits paddle on the top
        if ball.rect.bottom >= paddle.rect.top and ball.rect.top <= paddle.rect.top:
            ball.bounce(vertical=True)
        # Ball hits paddle on the side
        elif ball.rect.right >= paddle.rect.left and ball.rect.left <= paddle.rect.right:
            ball.bounce(horizontal=True)


def handle_ball_brick_collision(ball: 'Ball', brick: 'Brick') -> bool:
    """
    Handle collision between ball and brick.

    Args:
        ball: The ball object
        brick: The brick object

    Returns:
        True if collision occurred and brick was destroyed, False otherwise
    """
    if not brick.destroyed and check_collision(ball.rect, brick.rect):
        # Determine which side of the brick was hit
        # Calculate centers
        ball_center_x = ball.rect.centerx
        ball_center_y = ball.rect.centery
        brick_center_x = brick.rect.centerx
        brick_center_y = brick.rect.centery
        
        # Calculate relative positions
        dx = ball_center_x - brick_center_x
        dy = ball_center_y - brick_center_y
        
        # Determine which side was hit based on relative positions
        if abs(dx) > abs(dy):
            # Hit from left or right
            ball.bounce(horizontal=True)
        else:
            # Hit from top or bottom
            ball.bounce(vertical=True)
            
        # Destroy the brick
        brick.destroy()
        return True
    return False
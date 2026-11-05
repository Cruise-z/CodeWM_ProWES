"""
Collision detection and response for the brick breaker game.

This module provides pure collision rules used by the game engine
to determine interactions between game entities.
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
    if check_collision(ball.rect, paddle.rect):
        # Bounce the ball upward when it hits the paddle
        ball.bounce('y')


def handle_ball_brick_collision(ball: 'Ball', brick: 'Brick') -> bool:
    """
    Handle collision between ball and brick.

    Args:
        ball: The ball object
        brick: The brick object

    Returns:
        True if the brick was destroyed, False otherwise
    """
    if not brick.destroyed and check_collision(ball.rect, brick.rect):
        # Determine which side of the brick was hit for proper bounce direction
        # Calculate the relative positions
        ball_center_x = ball.rect.centerx
        ball_center_y = ball.rect.centery
        brick_center_x = brick.rect.centerx
        brick_center_y = brick.rect.centery
        
        # Determine the side of collision
        dx = ball_center_x - brick_center_x
        dy = ball_center_y - brick_center_y
        
        # Determine which axis to bounce based on the relative positions
        if abs(dx) > abs(dy):
            # Horizontal collision
            ball.bounce('x')
        else:
            # Vertical collision
            ball.bounce('y')
            
        # Destroy the brick
        brick.destroy()
        return True
    return False
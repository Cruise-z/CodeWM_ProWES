"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure logic functions for detecting collisions
between game entities and determining appropriate responses.
"""

import pygame
from typing import Tuple, Union


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """
    Check if two rectangles collide with each other.

    Args:
        rect1: First rectangle to check
        rect2: Second rectangle to check

    Returns:
        True if the rectangles overlap, False otherwise
    """
    return rect1.colliderect(rect2)


def handle_ball_paddle_collision(ball: 'Ball', paddle: 'Paddle') -> None:
    """
    Handle collision response between ball and paddle.

    Args:
        ball: The ball object involved in collision
        paddle: The paddle object involved in collision
    """
    if check_collision(ball.rect, paddle.rect):
        # Bounce vertically when hitting the paddle
        ball.bounce('vertical')


def handle_ball_brick_collision(ball: 'Ball', brick: 'Brick') -> bool:
    """
    Handle collision response between ball and brick.

    Args:
        ball: The ball object involved in collision
        brick: The brick object involved in collision

    Returns:
        True if collision occurred and brick was destroyed, False otherwise
    """
    if not brick.destroyed and check_collision(ball.rect, brick.rect):
        # Determine bounce direction based on where the ball hits the brick
        ball_center_x = ball.rect.centerx
        ball_center_y = ball.rect.centery
        brick_center_x = brick.rect.centerx
        brick_center_y = brick.rect.centery
        
        # Calculate relative positions to determine bounce direction
        dx = ball_center_x - brick_center_x
        dy = ball_center_y - brick_center_y
        
        # Simple collision response - bounce based on hit side
        if abs(dx) > abs(dy):
            # Horizontal collision (left/right)
            ball.bounce('horizontal')
        else:
            # Vertical collision (top/bottom)
            ball.bounce('vertical')
            
        # Destroy the brick
        brick.destroy()
        return True
    return False


def handle_wall_collisions(ball: 'Ball', screen_width: int, screen_height: int) -> None:
    """
    Handle collisions with screen walls.

    Args:
        ball: The ball object to check collisions for
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Left wall collision
    if ball.rect.left <= 0:
        ball.bounce('horizontal')
        ball.rect.left = 0
    
    # Right wall collision
    if ball.rect.right >= screen_width:
        ball.bounce('horizontal')
        ball.rect.right = screen_width
    
    # Top wall collision
    if ball.rect.top <= 0:
        ball.bounce('vertical')
        ball.rect.top = 0
    
    # Bottom wall collision (lose condition)
    if ball.rect.bottom >= screen_height:
        ball.bounce('vertical')
        ball.rect.bottom = screen_height
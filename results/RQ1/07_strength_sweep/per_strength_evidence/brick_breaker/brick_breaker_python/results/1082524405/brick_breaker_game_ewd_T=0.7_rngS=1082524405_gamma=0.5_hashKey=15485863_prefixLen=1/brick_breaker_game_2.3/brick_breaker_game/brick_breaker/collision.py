"""
Collision detection logic for the brick breaker game.

This module provides functions for detecting collisions between game entities
and handling collision responses.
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
        True if the rectangles intersect, False otherwise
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
        # Calculate bounce angle based on where the ball hits the paddle
        # Get the relative position of the ball on the paddle (0.0 to 1.0)
        relative_intercept_x = (ball.rect.centerx - paddle.rect.centerx) / (paddle.rect.width / 2)
        
        # Adjust bounce angle (more extreme angles at edges)
        ball.speed_y = -abs(ball.speed_y)  # Always bounce upward
        ball.speed_x = relative_intercept_x * 5  # Horizontal speed based on hit position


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
        # Determine which side was hit
        # Calculate centers
        ball_center_x, ball_center_y = ball.get_position()
        brick_center_x, brick_center_y = brick.get_position()
        
        # Calculate relative positions
        dx = ball_center_x - brick_center_x
        dy = ball_center_y - brick_center_y
        
        # Determine collision side based on relative positions
        if abs(dx) > abs(dy):
            # Horizontal collision (left or right)
            ball.bounce(horizontal=True)
        else:
            # Vertical collision (top or bottom)
            ball.bounce(vertical=True)
            
        # Destroy the brick
        brick.destroy()
        return True
    return False


def handle_wall_collisions(ball: 'Ball', screen_width: int, screen_height: int) -> None:
    """
    Handle collisions with screen walls.

    Args:
        ball: The ball object
        screen_width: Width of the screen
        screen_height: Height of the screen
    """
    # Left and right wall collisions
    if ball.rect.left <= 0 or ball.rect.right >= screen_width:
        ball.bounce(horizontal=True)
        
    # Top wall collision
    if ball.rect.top <= 0:
        ball.bounce(vertical=True)
        
    # Bottom wall collision (lose condition)
    if ball.rect.bottom >= screen_height:
        # Reset ball position for simplicity in this implementation
        ball.rect.x = screen_width // 2
        ball.rect.y = screen_height // 2
        ball.speed_x = 4.0
        ball.speed_y = -4.0
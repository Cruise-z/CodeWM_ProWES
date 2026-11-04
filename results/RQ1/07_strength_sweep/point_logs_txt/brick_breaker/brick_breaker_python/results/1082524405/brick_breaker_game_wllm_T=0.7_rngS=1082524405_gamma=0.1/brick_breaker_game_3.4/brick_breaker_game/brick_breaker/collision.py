"""
Collision detection rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between
game entities and determining appropriate responses.
"""

import pygame
from typing import Any


def check_collision(obj1: Any, obj2: Any) -> bool:
    """
    Check if two objects collide based on their rectangular bounds.
    
    This function determines if two pygame.Rect-based objects are overlapping
    by comparing their bounding rectangles.
    
    Args:
        obj1: First object with a rect attribute (pygame.Rect)
        obj2: Second object with a rect attribute (pygame.Rect)
        
    Returns:
        True if the objects' rectangles intersect, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_paddle_collision(ball: Any, paddle: Any) -> None:
    """
    Handle collision response between ball and paddle.
    
    This function reverses the ball's vertical direction when it hits the paddle,
    and optionally adds some horizontal movement based on where the ball hits
    the paddle.
    
    Args:
        ball: The ball object with rect and speed attributes
        paddle: The paddle object with rect attribute
    """
    # Reverse vertical direction
    ball.bounce(vertical=True)
    
    # Optional: Add some horizontal movement based on where ball hits paddle
    # Calculate relative hit position (-1.0 to 1.0)
    relative_intersect_x = (paddle.rect.centerx - ball.rect.centerx) / (paddle.rect.width / 2)
    # Adjust ball's horizontal speed based on hit position
    ball.speed_x = -relative_intersect_x * abs(ball.speed_x)


def handle_ball_brick_collision(ball: Any, brick: Any) -> None:
    """
    Handle collision response between ball and brick.
    
    This function reverses the ball's direction when it hits a brick and marks
    the brick as destroyed.
    
    Args:
        ball: The ball object with rect and speed attributes
        brick: The brick object with rect attribute
    """
    # Determine bounce direction based on which side was hit
    # Calculate center positions
    ball_center_x, ball_center_y = ball.get_position()
    brick_center_x, brick_center_y = brick.get_position()
    
    # Calculate distances from centers
    dx = ball_center_x - brick_center_x
    dy = ball_center_y - brick_center_y
    
    # Determine which side was hit (simplified approach)
    if abs(dx) > abs(dy):
        # Hit from left or right
        ball.bounce(horizontal=True)
    else:
        # Hit from top or bottom
        ball.bounce(vertical=True)
    
    # Destroy the brick
    brick.destroy()


def handle_wall_collisions(ball: Any, screen_width: int, screen_height: int) -> None:
    """
    Handle collisions with screen boundaries.
    
    This function reverses the ball's direction when it hits the edges of the screen.
    
    Args:
        ball: The ball object with rect attribute
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Left and right wall collisions
    if ball.rect.left <= 0 or ball.rect.right >= screen_width:
        ball.bounce(horizontal=True)
    
    # Top wall collision
    if ball.rect.top <= 0:
        ball.bounce(vertical=True)
    
    # Bottom wall collision (lose condition)
    if ball.rect.bottom >= screen_height:
        # In a real game, this would trigger a game over state
        pass
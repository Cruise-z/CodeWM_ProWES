"""
Collision detection rules for the Brick Breaker game.

This module contains pure logic functions for detecting collisions
between game entities and determining appropriate responses.
"""

import pygame
from typing import Union


def check_collision(obj1: Union[pygame.Rect, object], obj2: Union[pygame.Rect, object]) -> bool:
    """
    Check if two objects collide.
    
    Args:
        obj1: First object (either a pygame.Rect or an object with a rect attribute)
        obj2: Second object (either a pygame.Rect or an object with a rect attribute)
        
    Returns:
        bool: True if the objects collide, False otherwise
    """
    # Get rectangles from objects
    rect1 = obj1.rect if hasattr(obj1, 'rect') else obj1
    rect2 = obj2.rect if hasattr(obj2, 'rect') else obj2
    
    # Use pygame's colliderect method to check for collision
    return rect1.colliderect(rect2)


def calculate_bounce_direction(ball: object, brick: object) -> str:
    """
    Determine the direction to bounce the ball based on where it hits the brick.
    
    Args:
        ball: The ball object (must have rect attribute)
        brick: The brick object (must have rect attribute)
        
    Returns:
        str: Direction of bounce ('horizontal', 'vertical', or 'none')
    """
    # Get rectangles
    ball_rect = ball.rect
    brick_rect = brick.rect
    
    # Calculate overlap in both directions
    overlap_x = min(ball_rect.right - brick_rect.left, brick_rect.right - ball_rect.left)
    overlap_y = min(ball_rect.bottom - brick_rect.top, brick_rect.bottom - ball_rect.top)
    
    # Determine which axis has less overlap (i.e., where the ball hit)
    if overlap_x < overlap_y:
        # Horizontal collision (left or right side)
        return 'horizontal'
    elif overlap_y < overlap_x:
        # Vertical collision (top or bottom)
        return 'vertical'
    else:
        # Equal overlap - treat as vertical for simplicity
        return 'vertical'


def handle_ball_paddle_collision(ball: object, paddle: object) -> None:
    """
    Handle collision between ball and paddle.
    
    Args:
        ball: The ball object (must have rect and speed attributes)
        paddle: The paddle object (must have rect attribute)
    """
    if check_collision(ball, paddle):
        # Calculate bounce direction
        bounce_direction = calculate_bounce_direction(ball, paddle)
        ball.bounce(bounce_direction)


def handle_ball_brick_collision(ball: object, brick: object) -> bool:
    """
    Handle collision between ball and brick.
    
    Args:
        ball: The ball object (must have rect and speed attributes)
        brick: The brick object (must have rect and destroyed attributes)
        
    Returns:
        bool: True if collision occurred and brick was destroyed, False otherwise
    """
    if check_collision(ball, brick) and not brick.destroyed:
        # Calculate bounce direction
        bounce_direction = calculate_bounce_direction(ball, brick)
        ball.bounce(bounce_direction)
        
        # Destroy the brick
        brick.destroy()
        return True
    return False


def handle_wall_collisions(ball: object, screen_width: int, screen_height: int) -> None:
    """
    Handle collisions with screen walls.
    
    Args:
        ball: The ball object (must have rect and speed attributes)
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Left and right wall collisions
    if ball.rect.left <= 0 or ball.rect.right >= screen_width:
        ball.bounce('horizontal')
    
    # Top wall collision
    if ball.rect.top <= 0:
        ball.bounce('vertical')
    
    # Bottom wall collision (lose condition)
    if ball.rect.bottom >= screen_height:
        # In a real implementation, this would trigger a game over
        pass
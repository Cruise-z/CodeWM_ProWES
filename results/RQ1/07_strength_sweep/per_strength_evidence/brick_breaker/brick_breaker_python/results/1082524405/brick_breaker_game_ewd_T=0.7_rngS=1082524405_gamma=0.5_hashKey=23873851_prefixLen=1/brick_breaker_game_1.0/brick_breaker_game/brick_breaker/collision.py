"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure logic functions for detecting collisions
between game entities and determining appropriate responses.
"""

import pygame
from typing import Any


def check_collision(obj1: Any, obj2: Any) -> bool:
    """
    Check if two game objects collide based on their rectangular bounds.
    
    Args:
        obj1: First game object with a 'rect' attribute (pygame.Rect)
        obj2: Second game object with a 'rect' attribute (pygame.Rect)
        
    Returns:
        True if the rectangles of the two objects overlap, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_paddle_collision(ball: Any, paddle: Any) -> None:
    """
    Handle collision response between ball and paddle.
    
    This function modifies the ball's vertical speed to simulate a bounce
    off the paddle surface.
    
    Args:
        ball: The ball object with 'rect' and 'speed_y' attributes
        paddle: The paddle object with 'rect' attribute
    """
    # Reverse vertical direction when ball hits paddle
    ball.speed_y = -abs(ball.speed_y)


def handle_ball_brick_collision(ball: Any, brick: Any) -> None:
    """
    Handle collision response between ball and brick.
    
    This function modifies the ball's vertical speed to simulate a bounce
    off the brick surface and marks the brick as destroyed.
    
    Args:
        ball: The ball object with 'rect' and 'speed_y' attributes
        brick: The brick object with 'rect' and 'destroyed' attributes
    """
    # Reverse vertical direction when ball hits brick
    ball.speed_y = -ball.speed_y
    
    # Destroy the brick
    brick.destroy()


def handle_wall_collision(ball: Any, screen_width: int, screen_height: int) -> None:
    """
    Handle collision response between ball and game boundaries.
    
    This function modifies the ball's horizontal or vertical speed based
    on which wall it hits.
    
    Args:
        ball: The ball object with 'rect', 'speed_x', and 'speed_y' attributes
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Check left and right wall collisions
    if ball.rect.left <= 0 or ball.rect.right >= screen_width:
        ball.speed_x = -ball.speed_x
        
    # Check top wall collision
    if ball.rect.top <= 0:
        ball.speed_y = -ball.speed_y
        
    # Check bottom wall collision (lose condition)
    if ball.rect.bottom >= screen_height:
        ball.speed_y = -ball.speed_y
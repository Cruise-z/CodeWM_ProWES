"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure collision rules used to determine when game
entities interact with each other.
"""

import pygame
from typing import Any


def check_collision(obj1: Any, obj2: Any) -> bool:
    """
    Check if two game objects collide based on their rectangular bounds.
    
    Args:
        obj1: First game object with a rect attribute (pygame.Rect)
        obj2: Second game object with a rect attribute (pygame.Rect)
        
    Returns:
        True if the objects' rectangles overlap, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_paddle_collision(ball: Any, paddle: Any) -> None:
    """
    Handle collision response between ball and paddle.
    
    This function modifies the ball's velocity to simulate a bounce
    off the paddle surface.
    
    Args:
        ball: The ball object with rect and speed attributes
        paddle: The paddle object with rect attribute
    """
    # Simple bounce logic - reverse vertical velocity on hit
    ball.bounce('vertical')


def handle_ball_brick_collision(ball: Any, brick: Any) -> None:
    """
    Handle collision response between ball and brick.
    
    This function destroys the brick and reverses the ball's vertical
    velocity to simulate a bounce off the brick.
    
    Args:
        ball: The ball object with rect and speed attributes
        brick: The brick object with rect and destroyed attributes
    """
    brick.destroy()
    ball.bounce('vertical')


def handle_wall_collision(ball: Any, screen_width: int, screen_height: int) -> None:
    """
    Handle collision response between ball and screen boundaries.
    
    This function reverses the ball's velocity when it hits the left,
    right, or top edges of the screen.
    
    Args:
        ball: The ball object with rect and speed attributes
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Check left and right walls
    if ball.rect.left <= 0 or ball.rect.right >= screen_width:
        ball.bounce('horizontal')
    
    # Check top wall
    if ball.rect.top <= 0:
        ball.bounce('vertical')
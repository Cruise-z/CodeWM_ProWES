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
    
    Changes the ball's vertical direction when it hits the paddle.
    
    Args:
        ball: The ball object with a rect and speed_y attribute
        paddle: The paddle object with a rect attribute
    """
    if check_collision(ball, paddle):
        ball.bounce('vertical')


def handle_ball_brick_collision(ball: Any, brick: Any) -> bool:
    """
    Handle collision response between ball and brick.
    
    Destroys the brick and changes the ball's vertical direction.
    
    Args:
        ball: The ball object with a rect and speed_y attribute
        brick: The brick object with a rect and destroyed attribute
        
    Returns:
        True if the brick was destroyed, False otherwise
    """
    if not brick.destroyed and check_collision(ball, brick):
        brick.destroy()
        ball.bounce('vertical')
        return True
    return False


def handle_wall_collisions(ball: Any, screen_width: int, screen_height: int) -> None:
    """
    Handle collisions between ball and game boundaries (walls).
    
    Changes the ball's direction when it hits the left, right, or top wall.
    The bottom wall doesn't cause a bounce - instead, it means the game is lost.
    
    Args:
        ball: The ball object with a rect and speed attributes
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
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
        obj1: First game object with a rect attribute (pygame.Rect)
        obj2: Second game object with a rect attribute (pygame.Rect)
        
    Returns:
        True if the objects' rectangles overlap, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_paddle_collision(ball: Any, paddle: Any) -> None:
    """
    Handle collision response between ball and paddle.
    
    This function modifies the ball's vertical speed to simulate bouncing
    off the paddle, with some variation based on where the ball hits the paddle.
    
    Args:
        ball: The ball object with speed_y attribute
        paddle: The paddle object with rect attribute
    """
    # Simple bounce off paddle
    ball.speed_y = -abs(ball.speed_y)


def handle_ball_brick_collision(ball: Any, brick: Any) -> None:
    """
    Handle collision response between ball and brick.
    
    This function modifies the ball's vertical speed to simulate bouncing
    off the brick.
    
    Args:
        ball: The ball object with speed_y attribute
        brick: The brick object with rect attribute
    """
    # Simple bounce off brick
    ball.speed_y = -ball.speed_y
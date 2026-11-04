"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure logic functions for detecting collisions between
game entities and determining appropriate responses.
"""

import pygame
from typing import Union


def check_collision(entity1: Union[pygame.Rect, object], entity2: Union[pygame.Rect, object]) -> bool:
    """
    Check if two entities collide.
    
    Args:
        entity1: First entity (either a pygame.Rect or an object with a rect attribute)
        entity2: Second entity (either a pygame.Rect or an object with a rect attribute)
        
    Returns:
        True if the entities collide, False otherwise
    """
    # Get rectangles from entities
    rect1 = entity1.rect if hasattr(entity1, 'rect') else entity1
    rect2 = entity2.rect if hasattr(entity2, 'rect') else entity2
    
    # Use pygame's colliderect method to check for collision
    return rect1.colliderect(rect2)


def handle_ball_paddle_collision(ball: object, paddle: object) -> None:
    """
    Handle collision response between ball and paddle.
    
    Args:
        ball: The ball object (must have rect and dy attributes)
        paddle: The paddle object (must have rect attribute)
    """
    # Simple bounce off paddle - reverse vertical direction
    ball.dy = -abs(ball.dy)


def handle_ball_brick_collision(ball: object, brick: object) -> None:
    """
    Handle collision response between ball and brick.
    
    Args:
        ball: The ball object (must have rect and dx/dy attributes)
        brick: The brick object (must have rect attribute)
    """
    # Determine bounce direction based on where ball hits brick
    # This is a simplified version - in a full implementation,
    # we might want to calculate more precise bounce angles
    
    # For now, just reverse the vertical direction
    ball.dy = -ball.dy
"""Collision detection and response rules for the Brick Breaker game."""

import pygame
from typing import Any


def check_collision(obj1: Any, obj2: Any) -> bool:
    """Check if two objects collide based on their rect attributes.
    
    Args:
        obj1: First object with a rect attribute
        obj2: Second object with a rect attribute
        
    Returns:
        True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_paddle_collision(ball: Any, paddle: Any) -> None:
    """Handle collision between ball and paddle.
    
    This function modifies the ball's trajectory when it hits the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Simple bounce off the paddle
    ball.bounce(vertical=True)


def handle_ball_brick_collision(ball: Any, brick: Any) -> None:
    """Handle collision between ball and brick.
    
    This function destroys the brick and reverses the ball's vertical direction.
    
    Args:
        ball: The ball object
        brick: The brick object
    """
    brick.destroy()
    ball.bounce(vertical=True)
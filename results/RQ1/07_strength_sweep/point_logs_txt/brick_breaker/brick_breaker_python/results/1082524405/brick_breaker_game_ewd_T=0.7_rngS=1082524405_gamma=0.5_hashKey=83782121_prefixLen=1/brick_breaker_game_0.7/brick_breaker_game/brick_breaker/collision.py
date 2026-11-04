"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure collision rules that determine when objects
interact with each other and how they should respond.
"""

import pygame
from typing import Any


def check_collision(obj1: Any, obj2: Any) -> bool:
    """
    Check if two objects collide based on their bounding rectangles.
    
    This function performs a simple axis-aligned bounding box (AABB) collision
    detection between two objects that have a 'rect' attribute.
    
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
    
    This function updates the ball's velocity when it collides with the paddle,
    based on where the ball hits the paddle.
    
    Args:
        ball: The ball object with position and velocity attributes
        paddle: The paddle object with position and rect attributes
    """
    # Calculate the relative position of the ball to the paddle
    # This determines the bounce angle
    ball_center_x = ball.position.x
    paddle_center_x = paddle.position.x + paddle.width / 2
    
    # Determine where on the paddle the ball hit (left, middle, right)
    if ball_center_x < paddle_center_x - paddle.width / 4:
        # Ball hit the left side of the paddle
        ball.bounce(horizontal=True)
    elif ball_center_x > paddle_center_x + paddle.width / 4:
        # Ball hit the right side of the paddle
        ball.bounce(horizontal=True)
    else:
        # Ball hit the center of the paddle
        ball.bounce(vertical=True)


def handle_ball_brick_collision(ball: Any, brick: Any) -> None:
    """
    Handle collision response between ball and brick.
    
    This function destroys the brick and reverses the ball's vertical velocity
    when the ball hits a brick from above or below.
    
    Args:
        ball: The ball object with velocity attribute
        brick: The brick object with destroyed attribute
    """
    # Destroy the brick
    brick.destroy()
    
    # Reverse the ball's vertical velocity
    ball.bounce(vertical=True)
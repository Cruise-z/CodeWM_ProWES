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
    
    This function modifies the ball's direction based on where it hits the paddle.
    
    Args:
        ball: The ball object with rect and speed attributes
        paddle: The paddle object with rect attribute
    """
    # Check if ball and paddle collide
    if check_collision(ball, paddle):
        # Reverse the ball's vertical direction
        ball.bounce(vertical=True)
        
        # Calculate where the ball hits the paddle (left, middle, right)
        # This affects the horizontal direction of the ball
        paddle_center = paddle.rect.centerx
        ball_center = ball.rect.centerx
        
        # Determine the relative position and adjust horizontal speed accordingly
        if ball_center < paddle_center - 10:  # Ball hits left side
            ball.bounce(horizontal=True)
        elif ball_center > paddle_center + 10:  # Ball hits right side
            ball.bounce(horizontal=True)


def handle_ball_brick_collision(ball: Any, brick: Any) -> bool:
    """Handle collision between ball and brick.
    
    This function destroys the brick and reverses the ball's direction.
    
    Args:
        ball: The ball object with rect and speed attributes
        brick: The brick object with rect and active attributes
        
    Returns:
        True if the brick was destroyed, False otherwise
    """
    # Check if ball and brick collide
    if check_collision(ball, brick) and brick.is_active():
        # Destroy the brick
        brick.destroy()
        
        # Reverse the ball's direction
        ball.bounce(vertical=True)
        
        return True
    return False
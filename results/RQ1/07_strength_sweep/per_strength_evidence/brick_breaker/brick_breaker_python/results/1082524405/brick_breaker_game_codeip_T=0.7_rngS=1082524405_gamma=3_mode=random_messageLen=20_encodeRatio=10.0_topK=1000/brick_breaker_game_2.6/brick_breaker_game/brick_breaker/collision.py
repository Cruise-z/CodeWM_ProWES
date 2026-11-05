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
    
    This function modifies the ball's velocity to simulate a bounce off the paddle.
    
    Args:
        ball: The ball object with rect and speed attributes
        paddle: The paddle object with rect attribute
    """
    # Check if ball hits the paddle
    if check_collision(ball, paddle):
        # Bounce the ball upward (reverse y velocity)
        ball.bounce(vertical=True)


def handle_ball_brick_collision(ball: Any, brick: Any) -> bool:
    """Handle collision between ball and brick.
    
    This function destroys the brick and bounces the ball.
    
    Args:
        ball: The ball object with rect and speed attributes
        brick: The brick object with rect and destroy method
        
    Returns:
        True if the brick was destroyed, False otherwise
    """
    # Check if ball hits the brick
    if check_collision(ball, brick) and not brick.is_destroyed():
        # Destroy the brick
        brick.destroy()
        
        # Bounce the ball (in both directions to simulate brick hit)
        ball.bounce(horizontal=True, vertical=True)
        
        return True
    
    return False


def handle_wall_collisions(ball: Any, screen_width: int, screen_height: int) -> None:
    """Handle collisions between ball and game boundaries.
    
    This function reverses the ball's velocity when it hits the edges of the screen.
    
    Args:
        ball: The ball object with rect and speed attributes
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Check for left and right wall collisions
    if ball.rect.left <= 0 or ball.rect.right >= screen_width:
        ball.bounce(horizontal=True)
    
    # Check for top wall collision
    if ball.rect.top <= 0:
        ball.bounce(vertical=True)
    
    # Check for bottom wall collision (game over condition)
    if ball.rect.bottom >= screen_height:
        ball.bounce(vertical=True)
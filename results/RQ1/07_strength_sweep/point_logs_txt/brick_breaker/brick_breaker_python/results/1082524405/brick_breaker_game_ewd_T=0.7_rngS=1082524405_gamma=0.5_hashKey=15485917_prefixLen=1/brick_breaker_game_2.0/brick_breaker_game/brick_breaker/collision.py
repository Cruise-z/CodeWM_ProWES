"""
Collision detection and response rules for the brick breaker game.

This module contains pure functions for detecting collisions between
game entities and determining appropriate responses.
"""

import pygame
from typing import Tuple, Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(obj1: Union[Ball, Paddle, Brick], obj2: Union[Ball, Paddle, Brick]) -> bool:
    """
    Check if two game objects collide with each other.
    
    Args:
        obj1: First game object (Ball, Paddle, or Brick)
        obj2: Second game object (Ball, Paddle, or Brick)
        
    Returns:
        bool: True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.
    
    This function modifies the ball's velocity based on where it hits the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Check if ball is colliding with paddle
    if check_collision(ball, paddle):
        # Bounce the ball vertically
        ball.bounce(vertical=True)
        
        # Optional: Add some horizontal movement based on where the ball hits the paddle
        # Calculate relative position of ball on paddle (between -1 and 1)
        relative_intersect_x = (paddle.x - ball.x) / (paddle.width / 2)
        # Adjust bounce angle based on hit position
        ball.speed_x = -relative_intersect_x * 5.0


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Handle collision response between ball and brick.
    
    This function destroys the brick and bounces the ball appropriately.
    
    Args:
        ball: The ball object
        brick: The brick object
        
    Returns:
        bool: True if the brick was destroyed, False otherwise
    """
    # Check if ball is colliding with brick
    if check_collision(ball, brick) and not brick.destroyed:
        # Destroy the brick
        brick.destroy()
        
        # Bounce the ball (simple bounce in both directions)
        ball.bounce(horizontal=True, vertical=True)
        
        return True
    
    return False


def handle_wall_collisions(ball: Ball, screen_width: int, screen_height: int) -> None:
    """
    Handle collisions between ball and game boundaries (walls).
    
    Args:
        ball: The ball object
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Left and right wall collisions
    if ball.x - ball.radius <= 0 or ball.x + ball.radius >= screen_width:
        ball.bounce(horizontal=True)
    
    # Top wall collision
    if ball.y - ball.radius <= 0:
        ball.bounce(vertical=True)
    
    # Bottom wall collision (lose condition)
    if ball.y + ball.radius >= screen_height:
        ball.bounce(vertical=True)  # Bounce back up
"""
Collision detection and response rules for the brick breaker game.

This module provides pure functions for detecting collisions between game objects
and determining appropriate responses. These functions are used by the game logic
to handle interactions between the ball, paddle, bricks, and screen boundaries.
"""

import pygame
from typing import Tuple


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """
    Check if two rectangles intersect.
    
    Args:
        rect1: First rectangle to check
        rect2: Second rectangle to check
        
    Returns:
        True if the rectangles overlap, False otherwise
    """
    return rect1.colliderect(rect2)


def handle_ball_paddle_collision(ball: 'Ball', paddle: 'Paddle') -> None:
    """
    Handle collision response between ball and paddle.
    
    This function determines how the ball should bounce off the paddle
    based on where it hits the paddle.
    
    Args:
        ball: The ball object involved in the collision
        paddle: The paddle object involved in the collision
    """
    # Check if ball is colliding with paddle
    if check_collision(ball.rect, paddle.rect):
        # Calculate the relative position of the ball on the paddle
        # This affects the angle of the bounce
        relative_x = (ball.x - paddle.x) / paddle.width
        
        # Determine bounce direction based on collision point
        # Left side of paddle
        if relative_x < 0.25:
            ball.bounce(horizontal=True, vertical=True)
        # Middle-left of paddle
        elif relative_x < 0.5:
            ball.bounce(vertical=True)
        # Middle-right of paddle
        elif relative_x < 0.75:
            ball.bounce(vertical=True)
        # Right side of paddle
        else:
            ball.bounce(horizontal=True, vertical=True)


def handle_ball_wall_collision(ball: 'Ball', screen_width: int, screen_height: int) -> None:
    """
    Handle collision response between ball and screen boundaries.
    
    This function reverses the appropriate velocity when the ball hits a wall.
    
    Args:
        ball: The ball object involved in the collision
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Check for collision with left or right walls
    if ball.rect.left <= 0 or ball.rect.right >= screen_width:
        ball.bounce(horizontal=True)
        
    # Check for collision with top wall
    if ball.rect.top <= 0:
        ball.bounce(vertical=True)
        
    # Check for collision with bottom wall (lose condition)
    if ball.rect.bottom >= screen_height:
        ball.bounce(vertical=True)


def handle_ball_brick_collision(ball: 'Ball', brick: 'Brick') -> bool:
    """
    Handle collision response between ball and brick.
    
    This function determines if a collision occurred and how the ball should respond.
    
    Args:
        ball: The ball object involved in the collision
        brick: The brick object involved in the collision
        
    Returns:
        True if a collision occurred and brick was destroyed, False otherwise
    """
    # Check if ball is colliding with brick
    if not brick.destroyed and check_collision(ball.rect, brick.rect):
        # Destroy the brick
        brick.destroy()
        
        # Bounce the ball (simple bounce in both directions)
        ball.bounce(horizontal=True, vertical=True)
        
        return True
        
    return False
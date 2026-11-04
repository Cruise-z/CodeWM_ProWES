"""
Collision detection and response rules for the brick breaker game.

This module contains pure functions for detecting collisions between game entities
and handling the appropriate responses.
"""

import pygame
from typing import Tuple, Optional


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """
    Check if two rectangles intersect.
    
    Args:
        rect1: First rectangle to check
        rect2: Second rectangle to check
        
    Returns:
        True if the rectangles intersect, False otherwise
    """
    return rect1.colliderect(rect2)


def handle_ball_paddle_collision(ball: 'Ball', paddle: 'Paddle') -> None:
    """
    Handle collision between ball and paddle.
    
    This function calculates how the ball should bounce off the paddle
    based on where it hits the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Check if ball collides with paddle
    if check_collision(ball.rect, paddle.rect):
        # Calculate where the ball hits the paddle
        paddle_center = paddle.x + paddle.width / 2
        ball_center = ball.x
        
        # Determine the hit position relative to the center
        offset = (ball_center - paddle_center) / (paddle.width / 2)
        
        # Adjust bounce angle based on where the ball hits the paddle
        # This creates more dynamic gameplay
        ball.speed_y = -abs(ball.speed_y)  # Always bounce up
        ball.speed_x = offset * 5  # Horizontal speed depends on hit position


def handle_ball_brick_collision(ball: 'Ball', brick: 'Brick') -> bool:
    """
    Handle collision between ball and brick.
    
    This function determines how the ball should respond to hitting a brick
    and marks the brick as destroyed.
    
    Args:
        ball: The ball object
        brick: The brick object
        
    Returns:
        True if a collision occurred and brick was destroyed, False otherwise
    """
    # Check if ball collides with brick
    if not brick.destroyed and check_collision(ball.rect, brick.rect):
        # Mark brick as destroyed
        brick.destroy()
        
        # Determine bounce direction based on collision side
        # Get centers of ball and brick
        ball_center_x = ball.x
        ball_center_y = ball.y
        brick_center_x = brick.x + brick.width / 2
        brick_center_y = brick.y + brick.height / 2
        
        # Calculate overlap in both directions
        overlap_x = min(abs(ball_center_x - brick_center_x), 
                        ball.radius + brick.width / 2)
        overlap_y = min(abs(ball_center_y - brick_center_y), 
                        ball.radius + brick.height / 2)
        
        # Determine which axis had less overlap
        if overlap_x < overlap_y:
            # Horizontal collision
            ball.bounce(horizontal=True)
        else:
            # Vertical collision
            ball.bounce(vertical=True)
        
        return True
    
    return False


def handle_wall_collisions(ball: 'Ball', screen_width: int, screen_height: int) -> None:
    """
    Handle collisions between ball and screen boundaries.
    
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
        ball.bounce(vertical=True)  # Bounce back up instead of losing
        # Note: In a real game, this would typically end the game
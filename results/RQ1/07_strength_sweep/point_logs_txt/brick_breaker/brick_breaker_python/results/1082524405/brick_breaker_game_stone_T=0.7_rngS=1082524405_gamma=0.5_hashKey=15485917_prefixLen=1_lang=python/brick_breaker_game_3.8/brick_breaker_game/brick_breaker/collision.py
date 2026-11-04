"""
Collision detection and response for the brick breaker game.

This module provides functions for detecting collisions between game entities
and handling appropriate responses.
"""

import pygame
from typing import Union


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
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Check if ball collides with paddle
    if check_collision(ball.get_rect(), paddle.get_rect()):
        # Bounce the ball upward
        ball.bounce(vertical=True)
        
        # Add some horizontal movement based on where the ball hits the paddle
        # Calculate relative contact point (-1.0 to 1.0)
        relative_intersect_x = (paddle.x + paddle.width / 2) - (ball.x + ball.radius)
        normalized_relative_intersect_x = relative_intersect_x / (paddle.width / 2)
        
        # Calculate bounce angle (between -60 and 60 degrees)
        bounce_angle = normalized_relative_intersect_x * 60
        # Convert to radians
        bounce_angle_rad = bounce_angle * 3.14159 / 180
        
        # Adjust ball speed based on angle
        # Keep the same speed but change direction
        speed = (ball.dx**2 + ball.dy**2)**0.5
        ball.dx = speed * pygame.math.Vector2(1, 0).rotate(bounce_angle).x
        ball.dy = -speed * pygame.math.Vector2(1, 0).rotate(bounce_angle).y


def handle_ball_brick_collision(ball: 'Ball', brick: 'Brick') -> bool:
    """
    Handle collision between ball and brick.
    
    Args:
        ball: The ball object
        brick: The brick object
        
    Returns:
        True if the brick was destroyed, False otherwise
    """
    if not brick.alive:
        return False
        
    if check_collision(ball.get_rect(), brick.get_rect()):
        # Determine which side was hit
        ball_left = ball.x - ball.radius
        ball_right = ball.x + ball.radius
        ball_top = ball.y - ball.radius
        ball_bottom = ball.y + ball.radius
        
        brick_left = brick.x
        brick_right = brick.x + brick.width
        brick_top = brick.y
        brick_bottom = brick.y + brick.height
        
        # Calculate overlap on each axis
        overlap_left = ball_right - brick_left
        overlap_right = brick_right - ball_left
        overlap_top = ball_bottom - brick_top
        overlap_bottom = brick_bottom - ball_top
        
        # Find minimum overlap to determine collision side
        min_overlap = min(overlap_left, overlap_right, overlap_top, overlap_bottom)
        
        # Bounce based on the side of collision
        if min_overlap == overlap_left or min_overlap == overlap_right:
            ball.bounce(horizontal=True)
        else:
            ball.bounce(vertical=True)
            
        # Destroy the brick
        brick.destroy()
        return True
        
    return False


def handle_wall_collisions(ball: 'Ball', screen_width: int, screen_height: int) -> None:
    """
    Handle collisions with screen walls.
    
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
        # In a real game, this would set a game over state
        # For now, we just bounce to keep the ball in play
        ball.bounce(vertical=True)
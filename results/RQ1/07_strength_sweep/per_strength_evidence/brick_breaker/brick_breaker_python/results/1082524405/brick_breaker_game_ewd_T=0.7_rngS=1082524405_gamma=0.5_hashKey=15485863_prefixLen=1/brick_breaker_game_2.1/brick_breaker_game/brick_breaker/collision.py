"""
Collision detection and response for the brick breaker game.

This module provides pure collision rules used by the game logic
to detect collisions between game entities and respond appropriately.
"""

import pygame
from typing import Union


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """
    Check if two rectangles collide.
    
    Args:
        rect1: First rectangle to check
        rect2: Second rectangle to check
        
    Returns:
        True if the rectangles overlap, False otherwise
    """
    return rect1.colliderect(rect2)


def handle_ball_paddle_collision(ball: 'Ball', paddle: 'Paddle') -> None:
    """
    Handle collision between ball and paddle.
    
    This function updates the ball's direction when it collides with the paddle.
    
    Args:
        ball: The ball object involved in the collision
        paddle: The paddle object involved in the collision
    """
    if check_collision(ball.rect, paddle.rect):
        # Calculate where the ball hits the paddle
        # This affects the bounce angle
        relative_x = (paddle.rect.centerx - ball.rect.centerx) / (paddle.width / 2)
        
        # Reverse vertical direction and add some angle based on where it hits
        ball.speed_y = -abs(ball.speed_y)
        
        # Adjust horizontal speed based on where the ball hits the paddle
        ball.speed_x = -relative_x * 5


def handle_ball_brick_collision(ball: 'Ball', brick: 'Brick') -> bool:
    """
    Handle collision between ball and brick.
    
    This function updates the ball's direction and marks the brick as destroyed
    when a collision occurs.
    
    Args:
        ball: The ball object involved in the collision
        brick: The brick object involved in the collision
        
    Returns:
        True if a collision occurred and the brick was destroyed, False otherwise
    """
    if not brick.destroyed and check_collision(ball.rect, brick.rect):
        # Determine which side was hit
        # Calculate the overlap on each axis
        overlap_x = min(ball.rect.right - brick.rect.left, brick.rect.right - ball.rect.left)
        overlap_y = min(ball.rect.bottom - brick.rect.top, brick.rect.bottom - ball.rect.top)
        
        # Determine the side of collision based on the smallest overlap
        if overlap_x < overlap_y:
            # Horizontal collision
            ball.bounce(horizontal=True)
        else:
            # Vertical collision
            ball.bounce(vertical=True)
            
        # Destroy the brick
        brick.destroy()
        return True
        
    return False


def handle_wall_collisions(ball: 'Ball', screen_width: int, screen_height: int) -> None:
    """
    Handle collisions between ball and screen boundaries.
    
    This function updates the ball's direction when it hits the screen edges.
    
    Args:
        ball: The ball object to check collisions for
        screen_width: Width of the screen
        screen_height: Height of the screen
    """
    # Left and right wall collisions
    if ball.rect.left <= 0 or ball.rect.right >= screen_width:
        ball.bounce(horizontal=True)
        
    # Top wall collision
    if ball.rect.top <= 0:
        ball.bounce(vertical=True)
        
    # Bottom wall collision (lose condition)
    if ball.rect.bottom >= screen_height:
        # Reset ball position for now
        # In a real implementation, this would trigger a game over
        ball.reset_position(screen_width // 2, screen_height // 2)
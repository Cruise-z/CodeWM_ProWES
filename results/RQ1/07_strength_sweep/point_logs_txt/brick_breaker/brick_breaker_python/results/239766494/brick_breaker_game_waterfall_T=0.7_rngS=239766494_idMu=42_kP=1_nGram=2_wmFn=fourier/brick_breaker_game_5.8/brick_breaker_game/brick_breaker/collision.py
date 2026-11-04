"""Collision detection and response rules for the brick breaker game."""

import pygame
from typing import Union


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """Check if two rectangles collide.
    
    Args:
        rect1: First rectangle
        rect2: Second rectangle
        
    Returns:
        True if the rectangles overlap, False otherwise
    """
    return rect1.colliderect(rect2)


def handle_wall_collision(ball: 'Ball', screen_width: int, screen_height: int) -> None:
    """Handle collision with screen walls.
    
    Args:
        ball: The ball object
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Left and right wall collisions
    if ball.rect.left <= 0 or ball.rect.right >= screen_width:
        ball.bounce(horizontal=True)
    
    # Top wall collision
    if ball.rect.top <= 0:
        ball.bounce(vertical=True)
    
    # Bottom wall collision (lose condition)
    if ball.rect.bottom >= screen_height:
        ball.bounce(vertical=True)


def handle_paddle_collision(ball: 'Ball', paddle: 'Paddle') -> bool:
    """Handle collision with the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
        
    Returns:
        True if collision occurred, False otherwise
    """
    if check_collision(ball.rect, paddle.rect):
        # Calculate bounce angle based on where ball hits paddle
        paddle_center = paddle.rect.centerx
        ball_center = ball.rect.centerx
        diff = ball_center - paddle_center
        
        # Adjust bounce angle based on hit position
        if diff < -20:
            # Hit on left side
            ball.bounce(horizontal=True, vertical=True)
        elif diff > 20:
            # Hit on right side
            ball.bounce(horizontal=True, vertical=True)
        else:
            # Hit in center
            ball.bounce(vertical=True)
            
        return True
    return False


def handle_brick_collision(ball: 'Ball', brick: 'Brick') -> bool:
    """Handle collision with a brick.
    
    Args:
        ball: The ball object
        brick: The brick object
        
    Returns:
        True if collision occurred and brick was destroyed, False otherwise
    """
    if not brick.destroyed and check_collision(ball.rect, brick.rect):
        # Determine which side was hit
        old_rect = ball.rect.copy()
        
        # Simple bounce logic - in a real implementation,
        # you would determine the precise side of collision
        ball.bounce(horizontal=True, vertical=True)
        brick.destroy()
        return True
    return False
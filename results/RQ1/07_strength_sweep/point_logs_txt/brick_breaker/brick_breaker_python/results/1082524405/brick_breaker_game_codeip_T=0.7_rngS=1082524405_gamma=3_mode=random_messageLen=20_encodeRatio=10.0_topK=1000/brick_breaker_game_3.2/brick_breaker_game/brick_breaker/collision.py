"""Collision detection and response rules for the Brick Breaker game."""

import pygame
from typing import Any


def check_collision(obj1: Any, obj2: Any) -> bool:
    """Check if two objects collide based on their rect attributes.
    
    Args:
        obj1: First object with a rect attribute (pygame.Rect)
        obj2: Second object with a rect attribute (pygame.Rect)
        
    Returns:
        True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_paddle_collision(ball: Any, paddle: Any) -> None:
    """Handle collision between ball and paddle.
    
    Args:
        ball: Ball object with rect and speed attributes
        paddle: Paddle object with rect attribute
    """
    if check_collision(ball, paddle):
        # Reverse vertical direction when ball hits paddle
        ball.bounce(vertical=True)
        
        # Add some horizontal movement based on where the ball hits the paddle
        # Calculate relative hit position (-1.0 to 1.0)
        relative_intersect_x = (paddle.rect.centerx - ball.rect.centerx) / (paddle.rect.width / 2)
        # Adjust bounce angle
        ball.speed_x = -relative_intersect_x * 5.0


def handle_ball_brick_collision(ball: Any, brick: Any) -> bool:
    """Handle collision between ball and brick.
    
    Args:
        ball: Ball object with rect and speed attributes
        brick: Brick object with rect attribute
        
    Returns:
        True if the brick was destroyed, False otherwise
    """
    if check_collision(ball, brick) and not brick.is_destroyed():
        # Determine which side of the brick was hit
        # Get the overlap on each axis
        overlap_x = min(ball.rect.right - brick.rect.left, brick.rect.right - ball.rect.left)
        overlap_y = min(ball.rect.bottom - brick.rect.top, brick.rect.bottom - ball.rect.top)
        
        # Determine which axis has less overlap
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


def handle_wall_collisions(ball: Any, screen_width: int, screen_height: int) -> None:
    """Handle collisions with screen walls.
    
    Args:
        ball: Ball object with rect and speed attributes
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
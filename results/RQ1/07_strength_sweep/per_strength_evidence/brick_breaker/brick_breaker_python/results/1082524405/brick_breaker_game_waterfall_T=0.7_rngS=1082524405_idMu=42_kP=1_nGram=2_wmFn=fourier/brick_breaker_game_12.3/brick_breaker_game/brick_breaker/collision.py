"""Collision detection and response rules for the brick breaker game."""

import pygame
from typing import Union


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """Check if two rectangles collide.
    
    Args:
        rect1: First rectangle.
        rect2: Second rectangle.
        
    Returns:
        True if the rectangles collide, False otherwise.
    """
    return rect1.colliderect(rect2)


def handle_ball_paddle_collision(ball: object, paddle: object) -> bool:
    """Handle collision between ball and paddle.
    
    Args:
        ball: The ball object with a rect attribute.
        paddle: The paddle object with a rect attribute.
        
    Returns:
        True if a collision occurred, False otherwise.
    """
    if check_collision(ball.get_rect(), paddle.get_rect()):
        # Calculate the relative position of the ball to the paddle
        ball_center_x = ball.get_rect().centerx
        paddle_center_x = paddle.get_rect().centerx
        
        # Calculate the hit position on the paddle (from -1.0 to 1.0)
        hit_pos = (ball_center_x - paddle_center_x) / (paddle.get_rect().width / 2)
        
        # Adjust the ball's vertical velocity based on where it hit the paddle
        # Make sure we don't get zero vertical velocity
        if ball.velocity[1] == 0:
            ball.velocity[1] = -5
        
        # Change horizontal velocity based on hit position
        ball.velocity[0] = hit_pos * 5
        
        # Ensure the ball moves upwards after hitting the paddle
        if ball.velocity[1] > 0:
            ball.velocity[1] *= -1
            
        return True
    return False


def handle_ball_brick_collision(ball: object, brick: object) -> bool:
    """Handle collision between ball and brick.
    
    Args:
        ball: The ball object with a rect attribute.
        brick: The brick object with a rect attribute.
        
    Returns:
        True if a collision occurred and the brick was destroyed, False otherwise.
    """
    if check_collision(ball.get_rect(), brick.get_rect()) and not brick.is_destroyed():
        # Determine which side was hit
        ball_rect = ball.get_rect()
        brick_rect = brick.get_rect()
        
        # Calculate overlap in each axis
        overlap_x = min(ball_rect.right - brick_rect.left, brick_rect.right - ball_rect.left)
        overlap_y = min(ball_rect.bottom - brick_rect.top, brick_rect.bottom - ball_rect.top)
        
        # Determine the axis of least penetration
        if overlap_x < overlap_y:
            # Horizontal collision (left or right)
            ball.bounce(horizontal=True)
        else:
            # Vertical collision (top or bottom)
            ball.bounce(vertical=True)
            
        # Destroy the brick
        brick.destroy()
        return True
    return False


def handle_wall_collisions(ball: object, screen_width: int, screen_height: int) -> None:
    """Handle collisions with walls.
    
    Args:
        ball: The ball object with a rect attribute.
        screen_width: Width of the screen.
        screen_height: Height of the screen.
    """
    ball_rect = ball.get_rect()
    
    # Left and right wall collisions
    if ball_rect.left <= 0 or ball_rect.right >= screen_width:
        ball.bounce(horizontal=True)
    
    # Top wall collision
    if ball_rect.top <= 0:
        ball.bounce(vertical=True)
    
    # Bottom wall collision (lose condition)
    if ball_rect.bottom >= screen_height:
        # For this implementation, we're just handling the bounce
        # Actual game over logic should be handled elsewhere
        ball.bounce(vertical=True)
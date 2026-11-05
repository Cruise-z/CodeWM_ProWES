"""Collision detection and response rules for the brick breaker game."""

import pygame
from typing import Union


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """Check if two rectangles collide.
    
    Args:
        rect1: First rectangle
        rect2: Second rectangle
        
    Returns:
        True if the rectangles collide, False otherwise
    """
    return rect1.colliderect(rect2)


def handle_ball_paddle_collision(ball: object, paddle: object) -> bool:
    """Handle collision between ball and paddle.
    
    Args:
        ball: The ball object with rect attribute
        paddle: The paddle object with rect attribute
        
    Returns:
        True if collision occurred, False otherwise
    """
    if check_collision(ball.rect, paddle.rect):
        # Calculate bounce direction based on where ball hits paddle
        paddle_center = paddle.rect.centerx
        ball_center = ball.rect.centerx
        
        # Adjust ball direction based on hit position
        if ball_center < paddle_center:
            # Hit left side of paddle
            ball.bounce(horizontal=True)
        elif ball_center > paddle_center:
            # Hit right side of paddle
            ball.bounce(horizontal=True)
        else:
            # Hit center of paddle
            ball.bounce(vertical=True)
            
        return True
    return False


def handle_ball_brick_collision(ball: object, brick: object) -> bool:
    """Handle collision between ball and brick.
    
    Args:
        ball: The ball object with rect attribute
        brick: The brick object with rect attribute
        
    Returns:
        True if collision occurred and brick was destroyed, False otherwise
    """
    if check_collision(ball.rect, brick.rect) and not brick.destroyed:
        # Determine bounce direction based on overlap
        if ball.rect.right > brick.rect.left and ball.rect.left < brick.rect.right:
            # Hit from top or bottom
            ball.bounce(vertical=True)
        else:
            # Hit from left or right
            ball.bounce(horizontal=True)
            
        brick.destroy()
        return True
    return False


def handle_wall_collisions(ball: object, screen_width: int, screen_height: int) -> None:
    """Handle collisions with game walls.
    
    Args:
        ball: The ball object with rect attribute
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
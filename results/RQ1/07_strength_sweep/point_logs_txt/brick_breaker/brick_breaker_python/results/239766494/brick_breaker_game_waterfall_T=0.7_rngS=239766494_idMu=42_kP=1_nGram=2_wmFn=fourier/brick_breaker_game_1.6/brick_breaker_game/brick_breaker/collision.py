"""Collision detection and response rules for the brick breaker game."""

import pygame
from typing import Union


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """Check if two rectangles collide.
    
    Args:
        rect1: First rectangle to check.
        rect2: Second rectangle to check.
        
    Returns:
        True if the rectangles overlap, False otherwise.
    """
    return rect1.colliderect(rect2)


def handle_ball_paddle_collision(ball: 'Ball', paddle: 'Paddle') -> bool:
    """Handle collision between ball and paddle.
    
    Args:
        ball: The ball object.
        paddle: The paddle object.
        
    Returns:
        True if a collision occurred, False otherwise.
    """
    if check_collision(ball.rect, paddle.rect):
        # Calculate bounce direction based on where the ball hits the paddle
        # For simplicity, we'll just reverse the vertical direction
        ball.bounce(vertical=True)
        return True
    return False


def handle_ball_brick_collision(ball: 'Ball', brick: 'Brick') -> bool:
    """Handle collision between ball and brick.
    
    Args:
        ball: The ball object.
        brick: The brick object.
        
    Returns:
        True if a collision occurred and the brick was destroyed, False otherwise.
    """
    if not brick.destroyed and check_collision(ball.rect, brick.rect):
        # Destroy the brick
        brick.destroy()
        
        # Bounce the ball (for now, just reverse vertical direction)
        ball.bounce(vertical=True)
        return True
    return False


def handle_wall_collisions(ball: 'Ball', screen_width: int, screen_height: int) -> None:
    """Handle collisions with screen walls.
    
    Args:
        ball: The ball object.
        screen_width: Width of the game screen.
        screen_height: Height of the game screen.
    """
    # Left and right wall collisions
    if ball.rect.left <= 0 or ball.rect.right >= screen_width:
        ball.bounce(horizontal=True)
    
    # Top wall collision
    if ball.rect.top <= 0:
        ball.bounce(vertical=True)
    
    # Bottom wall collision (lose condition)
    if ball.rect.bottom >= screen_height:
        # In a real implementation, this would trigger a game over
        # For now, we just bounce vertically to keep the ball in play
        ball.bounce(vertical=True)
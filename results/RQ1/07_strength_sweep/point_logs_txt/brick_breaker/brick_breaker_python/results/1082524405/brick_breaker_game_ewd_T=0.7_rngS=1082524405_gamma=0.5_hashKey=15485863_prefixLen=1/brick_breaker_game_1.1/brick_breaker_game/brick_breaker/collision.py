"""
Collision detection and response rules for the brick breaker game.

This module contains pure logic functions for detecting collisions between
game entities and determining appropriate responses.
"""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(obj1: Union[Ball, Brick, Paddle], obj2: Union[Ball, Brick, Paddle]) -> bool:
    """
    Check if two game objects collide with each other.
    
    Args:
        obj1: First game object (Ball, Brick, or Paddle)
        obj2: Second game object (Ball, Brick, or Paddle)
        
    Returns:
        bool: True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle the collision response when the ball hits a brick.
    
    This function updates the ball's direction based on which side of the
    brick was hit, and marks the brick as destroyed.
    
    Args:
        ball: The ball object that collided with the brick
        brick: The brick object that was hit by the ball
    """
    # Get the rectangles for both objects
    ball_rect = ball.rect
    brick_rect = brick.rect
    
    # Calculate overlap on both axes
    dx = ball_rect.centerx - brick_rect.centerx
    dy = ball_rect.centery - brick_rect.centery
    
    # Determine which side was hit based on the overlap
    if abs(dx) > abs(dy):
        # Horizontal collision (left or right side)
        ball.bounce(horizontal=True)
    else:
        # Vertical collision (top or bottom side)
        ball.bounce(vertical=True)
    
    # Destroy the brick
    brick.destroy()


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle the collision response when the ball hits the paddle.
    
    This function updates the ball's direction based on where it hits the paddle.
    
    Args:
        ball: The ball object that collided with the paddle
        paddle: The paddle object that was hit by the ball
    """
    # Get the rectangles for both objects
    ball_rect = ball.rect
    paddle_rect = paddle.rect
    
    # Calculate overlap on both axes
    dx = ball_rect.centerx - paddle_rect.centerx
    dy = ball_rect.centery - paddle_rect.centery
    
    # Determine which side was hit based on the overlap
    if abs(dx) > abs(dy):
        # Horizontal collision (left or right side)
        ball.bounce(horizontal=True)
    else:
        # Vertical collision (top or bottom side)
        ball.bounce(vertical=True)
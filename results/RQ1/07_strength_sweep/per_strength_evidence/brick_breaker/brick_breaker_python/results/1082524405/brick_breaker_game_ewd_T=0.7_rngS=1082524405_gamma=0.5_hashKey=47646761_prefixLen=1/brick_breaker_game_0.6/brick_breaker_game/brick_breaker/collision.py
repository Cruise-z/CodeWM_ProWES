"""
Collision detection rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between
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
        True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response between ball and brick.
    
    When the ball hits a brick, the brick is destroyed and the ball bounces.
    
    Args:
        ball: The ball object
        brick: The brick object that was hit
    """
    if not brick.is_active:
        return
        
    # Destroy the brick
    brick.destroy()
    
    # Bounce the ball (simple bounce in both directions)
    ball.bounce("horizontal")
    ball.bounce("vertical")


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.
    
    When the ball hits the paddle, it bounces vertically.
    
    Args:
        ball: The ball object
        paddle: The paddle object that was hit
    """
    # Bounce the ball vertically
    ball.bounce("vertical")


def handle_wall_collision(ball: Ball) -> None:
    """
    Handle collision response when ball hits a wall.
    
    Args:
        ball: The ball object
    """
    # Check horizontal walls (left/right)
    if ball.rect.left <= 0 or ball.rect.right >= 800:  # Assuming screen width is 800
        ball.bounce("horizontal")
        
    # Check vertical walls (top)
    if ball.rect.top <= 0:
        ball.bounce("vertical")
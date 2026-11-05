"""
Collision detection and response for the Brick Breaker game.

This module provides functions for detecting collisions between game entities
and determining appropriate responses.
"""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(obj1: Union[Ball, Brick, Paddle], obj2: Union[Ball, Brick, Paddle]) -> bool:
    """
    Check if two game objects collide with each other.
    
    Args:
        obj1: First game object (Ball, Brick, or Paddle).
        obj2: Second game object (Ball, Brick, or Paddle).
        
    Returns:
        bool: True if the objects collide, False otherwise.
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response when the ball hits a brick.
    
    Args:
        ball: The ball object.
        brick: The brick object that was hit.
    """
    if not brick.destroyed:
        # Simple bounce logic - reverse vertical direction
        ball.bounce('vertical')
        brick.destroy()


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response when the ball hits the paddle.
    
    Args:
        ball: The ball object.
        paddle: The paddle object.
    """
    # Bounce the ball off the paddle
    ball.bounce('vertical')


def handle_wall_collision(ball: Ball, screen_width: int, screen_height: int) -> None:
    """
    Handle collision response when the ball hits the screen walls.
    
    Args:
        ball: The ball object.
        screen_width: Width of the game screen.
        screen_height: Height of the game screen.
    """
    # Check left and right wall collisions
    if ball.rect.left <= 0 or ball.rect.right >= screen_width:
        ball.bounce('horizontal')
    
    # Check top wall collision
    if ball.rect.top <= 0:
        ball.bounce('vertical')
    
    # Check bottom wall collision (lose condition)
    if ball.rect.bottom >= screen_height:
        # In a real implementation, this would trigger a game over state
        pass
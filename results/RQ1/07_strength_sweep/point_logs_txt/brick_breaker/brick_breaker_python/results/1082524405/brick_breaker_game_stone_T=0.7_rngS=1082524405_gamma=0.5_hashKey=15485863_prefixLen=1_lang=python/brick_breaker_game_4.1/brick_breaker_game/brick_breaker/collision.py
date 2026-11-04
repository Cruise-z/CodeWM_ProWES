"""
Collision detection and response for the brick breaker game.

This module contains pure collision rules used to detect collisions
between game entities and determine appropriate responses.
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


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.
    
    Changes the ball's vertical direction when it hits the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    ball.bounce('vertical')


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response between ball and brick.
    
    Changes the ball's vertical direction when it hits a brick
    and marks the brick as destroyed.
    
    Args:
        ball: The ball object
        brick: The brick object
    """
    ball.bounce('vertical')
    brick.destroy()


def handle_wall_collision(ball: Ball, screen_width: int, screen_height: int) -> None:
    """
    Handle collision response with screen walls.
    
    Changes ball direction when it hits the left, right, or top wall.
    The bottom wall doesn't cause a bounce - it's where the game ends.
    
    Args:
        ball: The ball object
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Left wall collision
    if ball.rect.left <= 0:
        ball.bounce('horizontal')
        
    # Right wall collision
    if ball.rect.right >= screen_width:
        ball.bounce('horizontal')
        
    # Top wall collision
    if ball.rect.top <= 0:
        ball.bounce('vertical')
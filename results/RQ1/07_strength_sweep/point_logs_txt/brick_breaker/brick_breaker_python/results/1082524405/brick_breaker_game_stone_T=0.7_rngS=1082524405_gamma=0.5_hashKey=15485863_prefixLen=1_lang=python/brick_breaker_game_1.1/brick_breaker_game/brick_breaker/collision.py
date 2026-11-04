"""
Collision detection and response for the brick breaker game.

This module provides pure collision rules used by the game logic
to determine when objects intersect and how to respond.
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


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.
    
    Changes the ball's vertical velocity to bounce it upward when hitting the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    ball.bounce('vertical')


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response between ball and brick.
    
    Destroys the brick and bounces the ball vertically.
    
    Args:
        ball: The ball object
        brick: The brick object
    """
    brick.destroy()
    ball.bounce('vertical')


def handle_wall_collision(ball: Ball, screen_width: int, screen_height: int) -> None:
    """
    Handle collision response with screen walls.
    
    Bounces the ball horizontally or vertically depending on which wall is hit.
    
    Args:
        ball: The ball object
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Wall collision detection
    if ball.rect.left <= 0 or ball.rect.right >= screen_width:
        ball.bounce('horizontal')
    if ball.rect.top <= 0:
        ball.bounce('vertical')
    # Ball falls below screen (bottom wall) - game over condition
    if ball.rect.bottom >= screen_height:
        # This would normally trigger game over logic
        # For now, just bounce vertically to keep the ball in play
        ball.bounce('vertical')
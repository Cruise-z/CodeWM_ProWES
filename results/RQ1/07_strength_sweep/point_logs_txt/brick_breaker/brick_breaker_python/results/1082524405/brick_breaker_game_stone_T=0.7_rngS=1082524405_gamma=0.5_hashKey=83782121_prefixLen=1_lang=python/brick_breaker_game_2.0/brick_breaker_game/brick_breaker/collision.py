"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure collision rules that determine when objects
interact with each other and how they respond.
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
    Handle the collision response between the ball and a brick.
    
    When the ball hits a brick, the brick is destroyed and the ball bounces.
    
    Args:
        ball: The ball object
        brick: The brick object that was hit
    """
    if not brick.destroyed:
        brick.destroy()
        # Reverse the ball's vertical direction when hitting a brick
        ball.bounce('vertical')


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle the collision response between the ball and the paddle.
    
    When the ball hits the paddle, it bounces off in a direction determined
    by where it hit the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Reverse the ball's vertical direction when hitting the paddle
    ball.bounce('vertical')


def handle_wall_collision(ball: Ball, screen_width: int, screen_height: int) -> None:
    """
    Handle collisions between the ball and the screen boundaries.
    
    Args:
        ball: The ball object
        screen_width: The width of the game screen
        screen_height: The height of the game screen
    """
    # Check for left and right wall collisions
    if ball.rect.left <= 0 or ball.rect.right >= screen_width:
        ball.bounce('horizontal')
    
    # Check for top wall collision
    if ball.rect.top <= 0:
        ball.bounce('vertical')
    
    # Check for bottom wall collision (game over condition)
    if ball.rect.bottom >= screen_height:
        ball.bounce('vertical')
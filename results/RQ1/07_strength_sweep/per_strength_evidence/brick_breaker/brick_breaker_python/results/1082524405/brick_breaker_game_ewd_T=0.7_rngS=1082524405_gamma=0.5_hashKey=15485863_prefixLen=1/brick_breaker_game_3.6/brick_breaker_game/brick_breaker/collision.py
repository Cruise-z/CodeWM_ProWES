"""
Collision detection and response for the brick breaker game.

This module provides pure collision rules used by the game logic
to detect collisions between game entities and respond appropriately.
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
    
    When a ball hits a brick, the brick is destroyed and the ball bounces.
    
    Args:
        ball: The ball object
        brick: The brick object
    """
    if not brick.alive:
        return
        
    brick.destroy()
    
    # Simple bounce logic - reverse direction on collision
    # In a more complex implementation, this could be more sophisticated
    ball.bounce(horizontal=True, vertical=True)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.
    
    When a ball hits the paddle, it bounces upward.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Simple bounce logic - reverse vertical direction on paddle hit
    ball.bounce(vertical=True)


def handle_wall_collision(ball: Ball, screen_width: int, screen_height: int) -> None:
    """
    Handle collision response between ball and screen walls.
    
    When a ball hits a wall, it bounces off the wall.
    
    Args:
        ball: The ball object
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Wall collision detection and response
    if ball.rect.left <= 0 or ball.rect.right >= screen_width:
        ball.bounce(horizontal=True)
    if ball.rect.top <= 0:
        ball.bounce(vertical=True)
    # Note: No bounce on bottom wall - this would be game over condition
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
        True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response between ball and brick.

    When the ball hits a brick, the brick is destroyed and the ball bounces.

    Args:
        ball: The ball object
        brick: The brick object
    """
    if not brick.alive:
        return
        
    brick.destroy()
    
    # Simple bounce logic - in a real game this would be more sophisticated
    # For now, we'll just reverse the Y direction
    ball.bounce(vertical=True)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.

    When the ball hits the paddle, it bounces off with possible angle change
    based on where it hit the paddle.

    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Simple bounce logic - reverse vertical direction
    ball.bounce(vertical=True)
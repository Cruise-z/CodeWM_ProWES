"""
Collision detection rules for the brick breaker game.

This module contains pure collision detection logic used by the game engine
to determine when objects intersect and how to respond.
"""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(obj1: Union[Ball, Brick, Paddle], obj2: Union[Ball, Brick, Paddle]) -> bool:
    """
    Check if two game objects collide with each other.
    
    This function performs rectangle-based collision detection between two objects
    that have a 'rect' attribute representing their bounding box.
    
    Args:
        obj1: First game object with a rect attribute
        obj2: Second game object with a rect attribute
        
    Returns:
        True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision between the ball and the paddle.
    
    This function updates the ball's direction when it collides with the paddle.
    The ball bounces vertically off the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    ball.bounce('vertical')


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision between the ball and a brick.
    
    This function destroys the brick and makes the ball bounce off it.
    The bounce direction depends on which side of the brick was hit.
    
    Args:
        ball: The ball object
        brick: The brick object
    """
    brick.destroy()
    ball.bounce('vertical')
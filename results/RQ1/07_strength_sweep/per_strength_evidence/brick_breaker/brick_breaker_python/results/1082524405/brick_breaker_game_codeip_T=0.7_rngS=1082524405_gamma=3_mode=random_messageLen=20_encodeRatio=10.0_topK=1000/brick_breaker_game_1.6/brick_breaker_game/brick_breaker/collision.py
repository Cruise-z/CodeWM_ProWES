"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure logic functions for detecting collisions
between game entities and determining appropriate responses.
"""

from typing import Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, other: Union[Paddle, Brick]) -> bool:
    """
    Check if the ball collides with another object.
    
    Args:
        ball: The ball object to check collision for
        other: The other object (paddle or brick) to check collision against
        
    Returns:
        bool: True if collision occurred, False otherwise
    """
    return ball.rect.colliderect(other.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.
    
    Changes the ball's vertical direction when it hits the paddle.
    
    Args:
        ball: The ball object involved in collision
        paddle: The paddle object involved in collision
    """
    ball.bounce('vertical')


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response between ball and brick.
    
    Changes the ball's direction and marks the brick as destroyed when hit.
    
    Args:
        ball: The ball object involved in collision
        brick: The brick object involved in collision
    """
    ball.bounce('both')
    brick.destroy()
"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure collision detection functions used to determine
when the ball collides with various game objects and how to respond.
"""

from typing import Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, other: Union[Paddle, Brick]) -> bool:
    """
    Check if the ball collides with a paddle or brick.
    
    Args:
        ball (Ball): The ball object to check collision for.
        other (Union[Paddle, Brick]): The paddle or brick to check collision with.
        
    Returns:
        bool: True if there is a collision, False otherwise.
    """
    return ball.rect.colliderect(other.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle the collision response when the ball hits the paddle.
    
    This function modifies the ball's direction based on where it hits the paddle.
    
    Args:
        ball (Ball): The ball object involved in the collision.
        paddle (Paddle): The paddle object involved in the collision.
    """
    # Bounce vertically when hitting the paddle
    ball.bounce('vertical')


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle the collision response when the ball hits a brick.
    
    This function destroys the brick and bounces the ball in the appropriate direction.
    
    Args:
        ball (Ball): The ball object involved in the collision.
        brick (Brick): The brick object involved in the collision.
    """
    # Destroy the brick
    brick.destroy()
    
    # Bounce the ball (in this simple implementation, we just bounce vertically)
    ball.bounce('vertical')
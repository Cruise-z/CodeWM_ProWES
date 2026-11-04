"""
Collision detection and response for the Brick Breaker game.

This module provides functions for detecting collisions between game entities
and determining appropriate responses.
"""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, entity: Union[Brick, Paddle]) -> bool:
    """
    Check if the ball collides with a brick or paddle.
    
    Args:
        ball (Ball): The ball object to check collision for.
        entity (Union[Brick, Paddle]): The brick or paddle to check collision against.
        
    Returns:
        bool: True if there is a collision, False otherwise.
    """
    return ball.rect.colliderect(entity.rect)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle the collision response when the ball hits a brick.
    
    Args:
        ball (Ball): The ball object involved in the collision.
        brick (Brick): The brick object involved in the collision.
    """
    if not brick.destroyed:
        # Simple bounce logic - in a real implementation this might be more sophisticated
        ball.bounce('vertical')
        brick.destroy()


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle the collision response when the ball hits the paddle.
    
    Args:
        ball (Ball): The ball object involved in the collision.
        paddle (Paddle): The paddle object involved in the collision.
    """
    # Simple bounce logic - in a real implementation this might be more sophisticated
    ball.bounce('vertical')


def handle_wall_collision(ball: Ball, screen_width: int, screen_height: int) -> None:
    """
    Handle collision responses when the ball hits the screen boundaries.
    
    Args:
        ball (Ball): The ball object involved in the collision.
        screen_width (int): The width of the game screen.
        screen_height (int): The height of the game screen.
    """
    # Check left and right wall collisions
    if ball.rect.left <= 0 or ball.rect.right >= screen_width:
        ball.bounce('horizontal')
    
    # Check top wall collision
    if ball.rect.top <= 0:
        ball.bounce('vertical')
    
    # Check bottom wall collision (game over condition)
    if ball.rect.bottom >= screen_height:
        # In a real implementation, this would trigger a game over
        pass
"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure logic functions for detecting collisions
between game entities and determining appropriate responses.
"""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, other: Union[Brick, Paddle]) -> bool:
    """
    Check if the ball collides with a brick or paddle.
    
    Args:
        ball: The ball object to check collision for
        other: The brick or paddle object to check collision against
        
    Returns:
        True if there is a collision, False otherwise
    """
    return ball.rect.colliderect(other.rect)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle the collision response when the ball hits a brick.
    
    Args:
        ball: The ball object involved in the collision
        brick: The brick object involved in the collision
    """
    if not brick.destroyed:
        # Simple bounce logic - reverse vertical direction
        ball.bounce('vertical')
        brick.destroy()


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle the collision response when the ball hits the paddle.
    
    Args:
        ball: The ball object involved in the collision
        paddle: The paddle object involved in the collision
    """
    # Bounce the ball off the paddle
    ball.bounce('vertical')


def handle_wall_collisions(ball: Ball, screen_width: int, screen_height: int) -> None:
    """
    Handle collisions with the game boundaries (walls).
    
    Args:
        ball: The ball object to check wall collisions for
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Left and right wall collisions
    if ball.rect.left <= 0 or ball.rect.right >= screen_width:
        ball.bounce('horizontal')
    
    # Top wall collision
    if ball.rect.top <= 0:
        ball.bounce('vertical')
    
    # Bottom wall collision (game over condition)
    if ball.rect.bottom >= screen_height:
        # In a real implementation, this would trigger game over logic
        pass
"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure collision detection functions that determine
when game entities intersect and how they should respond.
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
        ball: The ball that collided with the brick
        brick: The brick that was hit
    """
    if not brick.destroyed:
        # Simple bounce logic - reverse vertical direction
        ball.bounce('vertical')
        brick.destroy()


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle the collision response when the ball hits the paddle.
    
    Args:
        ball: The ball that collided with the paddle
        paddle: The paddle that was hit
    """
    # Reverse vertical direction when hitting paddle
    ball.bounce('vertical')


def handle_wall_collisions(ball: Ball, screen_width: int, screen_height: int) -> None:
    """
    Handle collisions with the game window walls.
    
    Args:
        ball: The ball to check wall collisions for
        screen_width: Width of the game window
        screen_height: Height of the game window
    """
    # Left and right wall collisions
    if ball.rect.left <= 0 or ball.rect.right >= screen_width:
        ball.bounce('horizontal')
    
    # Top wall collision
    if ball.rect.top <= 0:
        ball.bounce('vertical')
    
    # Bottom wall collision (lose condition)
    if ball.rect.bottom >= screen_height:
        # In a real game, this would trigger a game over state
        pass
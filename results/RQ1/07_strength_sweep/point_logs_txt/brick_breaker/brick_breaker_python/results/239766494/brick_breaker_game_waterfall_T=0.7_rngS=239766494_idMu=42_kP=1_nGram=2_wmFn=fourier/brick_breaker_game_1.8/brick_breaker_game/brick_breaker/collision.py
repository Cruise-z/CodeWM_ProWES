"""Collision detection and response rules for the brick breaker game."""

from typing import Union
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick


def check_collision(obj1: Union[Ball, Paddle, Brick], obj2: Union[Ball, Paddle, Brick]) -> bool:
    """Check if two game objects collide.
    
    Args:
        obj1: First game object (Ball, Paddle, or Brick)
        obj2: Second game object (Ball, Paddle, or Brick)
        
    Returns:
        bool: True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """Handle collision between ball and paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Reverse vertical direction on collision
    ball.bounce(vertical=True)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """Handle collision between ball and brick.
    
    Args:
        ball: The ball object
        brick: The brick object
    """
    # Destroy the brick
    brick.destroy()
    
    # Reverse ball direction based on which side was hit
    # Simple implementation: reverse both directions for simplicity
    ball.bounce(horizontal=True, vertical=True)
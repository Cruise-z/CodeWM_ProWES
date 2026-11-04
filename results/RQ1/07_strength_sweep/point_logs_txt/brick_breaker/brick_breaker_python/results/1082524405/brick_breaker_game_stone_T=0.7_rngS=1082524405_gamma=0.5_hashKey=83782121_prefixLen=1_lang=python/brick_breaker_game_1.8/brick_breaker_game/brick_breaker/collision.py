"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure collision rules that determine when and how
entities interact with each other in the game.
"""

from typing import Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(entity1: Union[Ball, Paddle, Brick], 
                   entity2: Union[Ball, Paddle, Brick]) -> bool:
    """
    Check if two entities collide with each other.

    Args:
        entity1: First entity (Ball, Paddle, or Brick).
        entity2: Second entity (Ball, Paddle, or Brick).

    Returns:
        bool: True if the entities collide, False otherwise.
    """
    return entity1.rect.colliderect(entity2.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle the collision between the ball and the paddle.

    Args:
        ball: The ball entity.
        paddle: The paddle entity.
    """
    # Simple vertical bounce when hitting the paddle
    ball.bounce('vertical')


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle the collision between the ball and a brick.

    Args:
        ball: The ball entity.
        brick: The brick entity.
    """
    # Destroy the brick
    brick.destroy()
    
    # Bounce the ball (simple bounce in both directions)
    ball.bounce('horizontal')
    ball.bounce('vertical')
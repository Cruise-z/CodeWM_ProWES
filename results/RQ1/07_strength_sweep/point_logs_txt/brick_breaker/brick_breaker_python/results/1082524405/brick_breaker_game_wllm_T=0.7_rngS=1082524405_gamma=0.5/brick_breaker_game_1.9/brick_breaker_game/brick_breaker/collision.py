"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure collision rules that determine when game entities
interact with each other, such as ball-brick collisions or ball-paddle collisions.
"""

from typing import Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(entity_a: Union[Ball, Paddle, Brick], entity_b: Union[Ball, Paddle, Brick]) -> bool:
    """
    Check if two game entities collide with each other.

    Args:
        entity_a: First game entity (Ball, Paddle, or Brick)
        entity_b: Second game entity (Ball, Paddle, or Brick)

    Returns:
        True if the entities collide, False otherwise
    """
    return entity_a.rect.colliderect(entity_b.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.

    Args:
        ball: The ball entity
        paddle: The paddle entity
    """
    # Simple vertical bounce when hitting the paddle
    ball.bounce('vertical')


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response between ball and brick.

    Args:
        ball: The ball entity
        brick: The brick entity
    """
    # Destroy the brick on collision
    brick.destroy()
    
    # Bounce the ball (simple bounce in both directions)
    ball.bounce('both')
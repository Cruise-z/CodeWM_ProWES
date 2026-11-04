"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure collision rules that determine when and how
the ball interacts with other game entities.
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
        entity (Union[Brick, Paddle]): The brick or paddle to check collision with.

    Returns:
        bool: True if collision occurs, False otherwise.
    """
    return ball.rect.colliderect(entity.rect)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle the collision response between ball and brick.

    When the ball hits a brick, the brick is destroyed and the ball bounces.

    Args:
        ball (Ball): The ball involved in the collision.
        brick (Brick): The brick involved in the collision.
    """
    if not brick.destroyed:
        # Destroy the brick
        brick.destroy()
        
        # Bounce the ball (assume vertical bounce for brick collision)
        ball.bounce('vertical')


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle the collision response between ball and paddle.

    When the ball hits the paddle, it bounces vertically.

    Args:
        ball (Ball): The ball involved in the collision.
        paddle (Paddle): The paddle involved in the collision.
    """
    # Bounce the ball vertically when hitting the paddle
    ball.bounce('vertical')
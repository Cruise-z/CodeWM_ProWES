"""
Collision detection and response for the brick breaker game.

This module contains pure logic functions for detecting collisions between
game entities and handling their responses.
"""

import pygame
from typing import Union

from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(entity1: Union[Ball, Paddle, Brick], 
                   entity2: Union[Ball, Paddle, Brick]) -> bool:
    """
    Check if two game entities collide with each other.

    Args:
        entity1: First game entity (Ball, Paddle, or Brick)
        entity2: Second game entity (Ball, Paddle, or Brick)

    Returns:
        bool: True if the entities collide, False otherwise
    """
    return entity1.rect.colliderect(entity2.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.

    Args:
        ball: The ball entity
        paddle: The paddle entity
    """
    # Determine collision side for bounce direction
    if ball.speed_y > 0:  # Ball moving downward
        # Ball hits top of paddle
        if ball.rect.bottom >= paddle.rect.top and ball.rect.top < paddle.rect.top:
            ball.bounce('vertical')
        # Ball hits bottom of paddle
        elif ball.rect.top <= paddle.rect.bottom and ball.rect.bottom > paddle.rect.bottom:
            ball.bounce('vertical')
        # Ball hits side of paddle
        else:
            ball.bounce('horizontal')
    else:  # Ball moving upward
        # Ball hits bottom of paddle
        if ball.rect.top <= paddle.rect.bottom and ball.rect.bottom > paddle.rect.bottom:
            ball.bounce('vertical')
        # Ball hits side of paddle
        else:
            ball.bounce('horizontal')


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response between ball and brick.

    Args:
        ball: The ball entity
        brick: The brick entity
    """
    # Determine collision side for bounce direction
    if ball.speed_x > 0:  # Ball moving right
        if ball.rect.right >= brick.rect.left and ball.rect.left < brick.rect.left:
            ball.bounce('horizontal')
        else:
            ball.bounce('vertical')
    else:  # Ball moving left
        if ball.rect.left <= brick.rect.right and ball.rect.right > brick.rect.right:
            ball.bounce('horizontal')
        else:
            ball.bounce('vertical')
    
    # Destroy the brick when hit
    brick.destroy()
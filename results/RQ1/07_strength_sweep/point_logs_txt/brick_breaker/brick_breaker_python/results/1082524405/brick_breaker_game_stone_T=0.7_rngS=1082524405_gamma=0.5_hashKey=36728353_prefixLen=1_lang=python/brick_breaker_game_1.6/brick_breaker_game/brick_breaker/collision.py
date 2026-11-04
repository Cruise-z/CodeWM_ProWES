"""
Collision detection and response rules for the brick breaker game.

This module contains pure logic functions for detecting collisions between
game entities and determining appropriate responses.
"""

import pygame
from typing import Tuple, Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(obj1: Union[Ball, Paddle, Brick], obj2: Union[Ball, Paddle, Brick]) -> bool:
    """
    Check if two game objects collide with each other.

    Args:
        obj1: First game object (Ball, Paddle, or Brick)
        obj2: Second game object (Ball, Paddle, or Brick)

    Returns:
        True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.

    This function modifies the ball's trajectory when it collides with the paddle.
    The ball bounces vertically off the paddle, with horizontal deflection based
    on where it hits the paddle.

    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Calculate collision overlap
    overlap_x = min(ball.rect.right, paddle.rect.right) - max(ball.rect.left, paddle.rect.left)
    overlap_y = min(ball.rect.bottom, paddle.rect.bottom) - max(ball.rect.top, paddle.rect.top)
    
    # Determine which axis has less overlap
    if overlap_x < overlap_y:
        # Horizontal collision
        ball.bounce(horizontal=True)
    else:
        # Vertical collision
        ball.bounce(vertical=True)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response between ball and brick.

    This function destroys the brick and reverses the ball's direction
    upon collision with a brick.

    Args:
        ball: The ball object
        brick: The brick object
    """
    # Destroy the brick
    brick.destroy()
    
    # Reverse ball direction
    ball.bounce(horizontal=True, vertical=True)
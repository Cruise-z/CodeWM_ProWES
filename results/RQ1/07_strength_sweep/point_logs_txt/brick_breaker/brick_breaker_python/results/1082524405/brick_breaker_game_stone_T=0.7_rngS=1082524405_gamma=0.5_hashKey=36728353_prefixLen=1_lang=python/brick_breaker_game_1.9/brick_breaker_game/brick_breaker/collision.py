"""
Collision detection and response for the brick breaker game.

This module implements pure collision rules used by the game engine
to detect collisions between game entities and respond appropriately.
"""

import pygame
from typing import Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(entity1: Union[Ball, Paddle, Brick], entity2: Union[Ball, Paddle, Brick]) -> bool:
    """
    Check if two entities are colliding.

    Args:
        entity1: First entity (Ball, Paddle, or Brick)
        entity2: Second entity (Ball, Paddle, or Brick)

    Returns:
        bool: True if the entities are colliding, False otherwise
    """
    return entity1.rect.colliderect(entity2.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision between ball and paddle.

    This function modifies the ball's trajectory when it hits the paddle.
    It bounces the ball vertically and adjusts the horizontal speed based
    on where the ball hit the paddle.

    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Calculate collision points
    ball_left = ball.x - ball.radius
    ball_right = ball.x + ball.radius
    ball_top = ball.y - ball.radius
    ball_bottom = ball.y + ball.radius
    
    paddle_left = paddle.x - paddle.width // 2
    paddle_right = paddle.x + paddle.width // 2
    paddle_top = paddle.y - paddle.height // 2
    paddle_bottom = paddle.y + paddle.height // 2
    
    # Determine collision direction
    # Calculate overlap amounts
    left_overlap = ball_right - paddle_left
    right_overlap = paddle_right - ball_left
    top_overlap = ball_bottom - paddle_top
    bottom_overlap = paddle_bottom - ball_top
    
    # Find minimum overlap to determine collision side
    min_overlap = min(left_overlap, right_overlap, top_overlap, bottom_overlap)
    
    if min_overlap == top_overlap or min_overlap == bottom_overlap:
        # Vertical collision - bounce vertically
        ball.bounce(vertical=True)
    else:
        # Horizontal collision - bounce horizontally
        ball.bounce(horizontal=True)
        
    # Adjust ball position to prevent sticking
    if min_overlap == left_overlap:
        ball.x = paddle_left - ball.radius
    elif min_overlap == right_overlap:
        ball.x = paddle_right + ball.radius
    elif min_overlap == top_overlap:
        ball.y = paddle_top - ball.radius
    elif min_overlap == bottom_overlap:
        ball.y = paddle_bottom + ball.radius


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision between ball and brick.

    This function destroys the brick and bounces the ball when they collide.

    Args:
        ball: The ball object
        brick: The brick object
    """
    # Destroy the brick
    brick.destroy()
    
    # Calculate collision points
    ball_left = ball.x - ball.radius
    ball_right = ball.x + ball.radius
    ball_top = ball.y - ball.radius
    ball_bottom = ball.y + ball.radius
    
    brick_left = brick.x
    brick_right = brick.x + brick.width
    brick_top = brick.y
    brick_bottom = brick.y + brick.height
    
    # Determine collision direction
    # Calculate overlap amounts
    left_overlap = ball_right - brick_left
    right_overlap = brick_right - ball_left
    top_overlap = ball_bottom - brick_top
    bottom_overlap = brick_bottom - ball_top
    
    # Find minimum overlap to determine collision side
    min_overlap = min(left_overlap, right_overlap, top_overlap, bottom_overlap)
    
    if min_overlap == top_overlap or min_overlap == bottom_overlap:
        # Vertical collision - bounce vertically
        ball.bounce(vertical=True)
    else:
        # Horizontal collision - bounce horizontally
        ball.bounce(horizontal=True)
        
    # Adjust ball position to prevent sticking
    if min_overlap == left_overlap:
        ball.x = brick_left - ball.radius
    elif min_overlap == right_overlap:
        ball.x = brick_right + ball.radius
    elif min_overlap == top_overlap:
        ball.y = brick_top - ball.radius
    elif min_overlap == bottom_overlap:
        ball.y = brick_bottom + ball.radius
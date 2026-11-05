"""Collision detection and response logic for the Brick Breaker game."""

import pygame
from typing import Tuple, Union


def check_collision(obj1: pygame.Rect, obj2: pygame.Rect) -> bool:
    """Check if two rectangles collide.

    Args:
        obj1: First rectangle (pygame.Rect)
        obj2: Second rectangle (pygame.Rect)

    Returns:
        bool: True if the rectangles collide, False otherwise
    """
    return obj1.colliderect(obj2)


def handle_ball_paddle_collision(ball: pygame.Rect, paddle: pygame.Rect) -> str:
    """Determine the direction of ball bounce off the paddle.

    Args:
        ball: Ball rectangle (pygame.Rect)
        paddle: Paddle rectangle (pygame.Rect)

    Returns:
        str: Direction of bounce ('horizontal', 'vertical', or 'none')
    """
    # Check if ball and paddle are colliding
    if not check_collision(ball, paddle):
        return 'none'
    
    # Determine bounce direction based on where the ball hits the paddle
    # If ball hits the top or bottom of the paddle
    if ball.bottom <= paddle.top + 10 or ball.top >= paddle.bottom - 10:
        return 'vertical'
    else:
        return 'horizontal'


def handle_ball_brick_collision(ball: pygame.Rect, brick: pygame.Rect) -> str:
    """Determine the direction of ball bounce off a brick.

    Args:
        ball: Ball rectangle (pygame.Rect)
        brick: Brick rectangle (pygame.Rect)

    Returns:
        str: Direction of bounce ('horizontal', 'vertical', or 'none')
    """
    # Check if ball and brick are colliding
    if not check_collision(ball, brick):
        return 'none'
    
    # Calculate the overlap on each axis
    overlap_x = min(ball.right - brick.left, brick.right - ball.left)
    overlap_y = min(ball.bottom - brick.top, brick.bottom - ball.top)
    
    # Determine bounce direction based on minimum overlap
    if overlap_x < overlap_y:
        return 'horizontal'
    else:
        return 'vertical'
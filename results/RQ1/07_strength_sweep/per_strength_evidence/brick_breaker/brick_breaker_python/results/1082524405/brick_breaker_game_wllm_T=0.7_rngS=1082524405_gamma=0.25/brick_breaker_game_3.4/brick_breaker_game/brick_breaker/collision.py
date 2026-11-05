"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between game entities
and determining appropriate responses.
"""

import pygame
from typing import Tuple, Union


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """
    Check if two rectangles collide with each other.

    Args:
        rect1: First rectangle to check
        rect2: Second rectangle to check

    Returns:
        True if the rectangles overlap, False otherwise
    """
    return rect1.colliderect(rect2)


def handle_ball_paddle_collision(ball: 'Ball', paddle: 'Paddle') -> None:
    """
    Handle collision response between ball and paddle.

    Args:
        ball: The ball object involved in collision
        paddle: The paddle object involved in collision
    """
    if check_collision(ball.rect, paddle.rect):
        # Bounce vertically when hitting the paddle
        ball.bounce('vertical')


def handle_ball_brick_collision(ball: 'Ball', brick: 'Brick') -> bool:
    """
    Handle collision response between ball and brick.

    Args:
        ball: The ball object involved in collision
        brick: The brick object involved in collision

    Returns:
        True if the brick was destroyed, False otherwise
    """
    if check_collision(ball.rect, brick.rect) and not brick.destroyed:
        # Determine bounce direction based on where the ball hits the brick
        # Simple implementation: always bounce vertically
        ball.bounce('vertical')
        brick.destroy()
        return True
    return False


def handle_wall_collisions(ball: 'Ball', screen_width: int, screen_height: int) -> None:
    """
    Handle collisions with game walls.

    Args:
        ball: The ball object to check collisions for
        screen_width: Width of the game screen
        screen_height: Height of the game screen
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
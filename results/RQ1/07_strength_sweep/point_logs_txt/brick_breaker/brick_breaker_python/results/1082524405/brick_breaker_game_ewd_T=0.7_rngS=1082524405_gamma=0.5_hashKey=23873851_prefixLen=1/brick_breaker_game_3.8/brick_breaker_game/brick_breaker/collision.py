"""Collision detection and response rules for the Brick Breaker game."""

import pygame
from typing import Union


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """Check if two rectangles collide.

    Args:
        rect1: First rectangle.
        rect2: Second rectangle.

    Returns:
        True if the rectangles collide, False otherwise.
    """
    return rect1.colliderect(rect2)


def handle_ball_paddle_collision(ball: 'Ball', paddle: 'Paddle') -> None:
    """Handle collision between ball and paddle.

    Args:
        ball: The ball object.
        paddle: The paddle object.
    """
    if check_collision(ball.rect, paddle.rect):
        # Calculate bounce direction based on where the ball hits the paddle
        # Simple vertical bounce for now
        ball.bounce('vertical')


def handle_ball_brick_collision(ball: 'Ball', brick: 'Brick') -> bool:
    """Handle collision between ball and brick.

    Args:
        ball: The ball object.
        brick: The brick object.

    Returns:
        True if the brick was hit and destroyed, False otherwise.
    """
    if not brick.destroyed and check_collision(ball.rect, brick.rect):
        brick.destroy()
        ball.bounce('both')
        return True
    return False
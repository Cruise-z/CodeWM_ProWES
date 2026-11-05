"""Collision detection and response rules for the Brick Breaker game."""

import pygame
from typing import Tuple, Union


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
        # Calculate bounce angle based on where the ball hits the paddle
        # This creates a more dynamic gameplay experience
        paddle_center = paddle.rect.centerx
        ball_center = ball.rect.centerx
        
        # Determine bounce direction
        if ball_center < paddle_center:
            # Ball hit left side of paddle
            ball.bounce('horizontal')
        elif ball_center > paddle_center:
            # Ball hit right side of paddle
            ball.bounce('horizontal')
        else:
            # Ball hit center of paddle
            ball.bounce('vertical')


def handle_ball_brick_collision(ball: 'Ball', brick: 'Brick') -> bool:
    """Handle collision between ball and brick.

    Args:
        ball: The ball object.
        brick: The brick object.

    Returns:
        True if the brick was destroyed, False otherwise.
    """
    if not brick.destroyed and check_collision(ball.rect, brick.rect):
        # Simple bounce logic - in a real implementation,
        # we might want to consider which side of the brick was hit
        ball.bounce('vertical')
        brick.destroy()
        return True
    return False


def is_ball_off_screen(ball: 'Ball', screen_height: int) -> bool:
    """Check if the ball has gone off the bottom of the screen.

    Args:
        ball: The ball object.
        screen_height: The height of the game screen.

    Returns:
        True if the ball is below the screen, False otherwise.
    """
    return ball.rect.top > screen_height


def is_ball_out_of_bounds(ball: 'Ball', screen_width: int, screen_height: int) -> bool:
    """Check if the ball is out of screen bounds.

    Args:
        ball: The ball object.
        screen_width: The width of the game screen.
        screen_height: The height of the game screen.

    Returns:
        True if the ball is out of bounds, False otherwise.
    """
    return (ball.rect.left < 0 or 
            ball.rect.right > screen_width or 
            ball.rect.top < 0 or 
            ball.rect.bottom > screen_height)
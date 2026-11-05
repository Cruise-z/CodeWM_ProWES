"""Collision detection and response rules for the Brick Breaker game."""

import pygame
from typing import Any


def check_collision(obj1: Any, obj2: Any) -> bool:
    """Check if two objects collide based on their rect attributes.
    
    Args:
        obj1: First object with a rect attribute (pygame.Rect).
        obj2: Second object with a rect attribute (pygame.Rect).
        
    Returns:
        True if the objects collide, False otherwise.
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_paddle_collision(ball: Any, paddle: Any) -> None:
    """Handle collision between ball and paddle.
    
    This function modifies the ball's velocity based on where it hits the paddle.
    
    Args:
        ball: The ball object with rect and speed attributes.
        paddle: The paddle object with rect attribute.
    """
    # Calculate the relative position of the ball on the paddle
    ball_center_x = ball.get_position()[0]
    paddle_center_x = paddle.get_center_x()
    
    # Determine the hit position on the paddle (left, center, right)
    if ball_center_x < paddle_center_x - paddle.width / 4:
        # Hit on the left side
        ball.bounce(horizontal=True, vertical=True)
    elif ball_center_x > paddle_center_x + paddle.width / 4:
        # Hit on the right side
        ball.bounce(horizontal=True, vertical=True)
    else:
        # Hit in the center
        ball.bounce(vertical=True)


def handle_ball_brick_collision(ball: Any, brick: Any) -> None:
    """Handle collision between ball and brick.
    
    This function destroys the brick and reverses the ball's vertical direction.
    
    Args:
        ball: The ball object with rect and speed attributes.
        brick: The brick object with rect attribute.
    """
    brick.destroy()
    ball.bounce(vertical=True)
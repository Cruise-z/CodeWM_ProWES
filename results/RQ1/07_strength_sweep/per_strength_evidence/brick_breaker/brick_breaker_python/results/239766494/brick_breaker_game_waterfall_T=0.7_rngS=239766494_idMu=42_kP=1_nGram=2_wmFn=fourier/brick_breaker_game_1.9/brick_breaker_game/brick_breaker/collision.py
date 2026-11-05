"""Collision detection and response rules for the brick breaker game."""

from typing import Any
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(rect1: Any, rect2: Any) -> bool:
    """Check if two rectangles collide.
    
    Args:
        rect1: First rectangle (pygame.Rect or similar with colliderect method).
        rect2: Second rectangle (pygame.Rect or similar with colliderect method).
        
    Returns:
        bool: True if the rectangles collide, False otherwise.
    """
    return rect1.colliderect(rect2)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """Handle collision between ball and paddle.
    
    Args:
        ball: The ball object.
        paddle: The paddle object.
    """
    if check_collision(ball.rect, paddle.rect):
        # Bounce the ball upward when hitting the paddle
        ball.bounce(vertical=True)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> bool:
    """Handle collision between ball and brick.
    
    Args:
        ball: The ball object.
        brick: The brick object.
        
    Returns:
        bool: True if the brick was destroyed, False otherwise.
    """
    if not brick.destroyed and check_collision(ball.rect, brick.rect):
        # Destroy the brick
        brick.destroy()
        
        # Bounce the ball in the appropriate direction
        # For simplicity, we'll bounce vertically
        ball.bounce(vertical=True)
        
        return True
    return False
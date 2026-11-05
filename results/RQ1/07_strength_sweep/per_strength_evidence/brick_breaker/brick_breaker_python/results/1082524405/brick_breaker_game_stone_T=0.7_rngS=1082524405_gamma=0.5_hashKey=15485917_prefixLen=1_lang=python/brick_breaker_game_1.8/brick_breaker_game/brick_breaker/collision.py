"""
Collision detection and response rules for the brick breaker game.

This module contains pure functions for detecting collisions between
game entities and determining appropriate responses.
"""

from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, other: object) -> bool:
    """
    Check if the ball collides with another object.
    
    Args:
        ball: The ball object to check collision for
        other: The other object (brick, paddle, or wall) to check collision against
        
    Returns:
        bool: True if collision occurs, False otherwise
    """
    if isinstance(other, Brick):
        return ball.rect.colliderect(other.rect)
    elif isinstance(other, Paddle):
        return ball.rect.colliderect(other.rect)
    else:
        # For wall collisions, we assume the other object is a pygame.Rect
        # or has a rect attribute
        try:
            return ball.rect.colliderect(other.rect)
        except AttributeError:
            # If no rect attribute, fall back to direct collision check
            return ball.rect.colliderect(other)


def handle_ball_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response when ball hits a brick.
    
    Args:
        ball: The ball object
        brick: The brick object that was hit
    """
    # Mark brick as destroyed
    brick.destroy()
    
    # Reverse ball direction - simple bounce
    ball.bounce(horizontal=False, vertical=True)


def handle_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response when ball hits the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object that was hit
    """
    # Reverse ball's vertical direction
    ball.bounce(horizontal=False, vertical=True)
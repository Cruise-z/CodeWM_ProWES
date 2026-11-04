"""
Collision detection and response rules for the brick breaker game.

This module contains pure functions for detecting collisions between game entities
and determining appropriate responses, such as ball bouncing.
"""

from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, other: object) -> bool:
    """
    Check if the ball collides with another object.
    
    Args:
        ball (Ball): The ball object to check collision for
        other (object): The other object to check collision against 
                        (must have a rect attribute)
    
    Returns:
        bool: True if collision occurs, False otherwise
    """
    return ball.rect.colliderect(other.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.
    
    This function modifies the ball's trajectory when it hits the paddle.
    
    Args:
        ball (Ball): The ball object
        paddle (Paddle): The paddle object
    """
    # Reverse vertical direction when hitting paddle
    ball.bounce(vertical=True)
    

def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response between ball and brick.
    
    This function modifies the ball's trajectory when it hits a brick
    and marks the brick as destroyed.
    
    Args:
        ball (Ball): The ball object
        brick (Brick): The brick object
    """
    # Destroy the brick
    brick.destroy()
    
    # Reverse ball direction (simple bounce)
    ball.bounce(horizontal=True, vertical=True)
"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between
game entities and determining appropriate responses.
"""

from typing import Tuple, Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(rect1: Union[Tuple[float, float, int, int], Ball, Paddle, Brick],
                   rect2: Union[Tuple[float, float, int, int], Ball, Paddle, Brick]) -> bool:
    """
    Check if two rectangles collide.
    
    Args:
        rect1: First rectangle represented as (x, y, width, height)
               or an object with a get_rect() method
        rect2: Second rectangle represented as (x, y, width, height)
               or an object with a get_rect() method
        
    Returns:
        True if the rectangles collide, False otherwise
    """
    # Extract rectangle data from objects if needed
    if hasattr(rect1, 'get_rect'):
        rect1 = rect1.get_rect()
    if hasattr(rect2, 'get_rect'):
        rect2 = rect2.get_rect()
    
    x1, y1, w1, h1 = rect1
    x2, y2, w2, h2 = rect2
    
    # Check for collision
    return (x1 < x2 + w2 and
            x1 + w1 > x2 and
            y1 < y2 + h2 and
            y1 + h1 > y2)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Simple bounce off paddle
    ball.bounce(vertical=True)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response between ball and brick.
    
    Args:
        ball: The ball object
        brick: The brick object
    """
    # Destroy the brick
    brick.destroy()
    
    # Bounce the ball (simple bounce)
    ball.bounce(vertical=True)
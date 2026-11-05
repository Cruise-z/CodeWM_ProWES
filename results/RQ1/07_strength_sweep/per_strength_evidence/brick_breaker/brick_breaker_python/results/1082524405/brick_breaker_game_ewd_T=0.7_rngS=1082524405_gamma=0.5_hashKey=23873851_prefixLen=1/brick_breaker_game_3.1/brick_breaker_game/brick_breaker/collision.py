"""Collision detection and response rules for the Brick Breaker game."""

from typing import Tuple, Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(obj1: Union[Ball, Paddle, Brick], 
                   obj2: Union[Ball, Paddle, Brick]) -> bool:
    """Check if two game objects collide based on their rectangles.

    Args:
        obj1: First game object with a get_rect() method
        obj2: Second game object with a get_rect() method

    Returns:
        bool: True if the objects collide, False otherwise
    """
    rect1 = obj1.get_rect()
    rect2 = obj2.get_rect()
    
    # Unpack rectangles: (x, y, width, height)
    x1, y1, w1, h1 = rect1
    x2, y2, w2, h2 = rect2
    
    # Check for collision using axis-aligned bounding box (AABB) method
    return (x1 < x2 + w2 and
            x1 + w1 > x2 and
            y1 < y2 + h2 and
            y1 + h1 > y2)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """Handle collision between ball and paddle.

    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Simple bounce off the paddle
    ball.bounce('vertical')


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """Handle collision between ball and brick.

    Args:
        ball: The ball object
        brick: The brick object
    """
    # Destroy the brick
    brick.destroy()
    
    # Bounce the ball (simple bounce off brick)
    ball.bounce('both')
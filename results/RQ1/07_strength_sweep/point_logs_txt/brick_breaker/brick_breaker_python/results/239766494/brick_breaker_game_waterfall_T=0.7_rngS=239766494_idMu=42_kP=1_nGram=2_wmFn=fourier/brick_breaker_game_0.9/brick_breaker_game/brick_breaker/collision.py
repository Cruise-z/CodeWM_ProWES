"""Collision detection and response rules for the brick breaker game."""

from typing import Tuple
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick


def check_collision(obj1: object, obj2: object) -> bool:
    """Check if two objects collide based on their bounding boxes.
    
    Args:
        obj1: First object with a get_bounds() method.
        obj2: Second object with a get_bounds() method.
        
    Returns:
        True if the objects collide, False otherwise.
    """
    bounds1 = obj1.get_bounds()
    bounds2 = obj2.get_bounds()
    
    x1, y1, w1, h1 = bounds1
    x2, y2, w2, h2 = bounds2
    
    return (x1 < x2 + w2 and
            x1 + w1 > x2 and
            y1 < y2 + h2 and
            y1 + h1 > y2)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """Handle collision between ball and paddle.
    
    Args:
        ball: The ball object.
        paddle: The paddle object.
    """
    if check_collision(ball, paddle):
        # Bounce the ball vertically when hitting the paddle
        ball.bounce(vertical=True)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """Handle collision between ball and brick.
    
    Args:
        ball: The ball object.
        brick: The brick object.
    """
    if brick.exists and check_collision(ball, brick):
        # Destroy the brick
        brick.destroy()
        # Bounce the ball
        ball.bounce(vertical=True)
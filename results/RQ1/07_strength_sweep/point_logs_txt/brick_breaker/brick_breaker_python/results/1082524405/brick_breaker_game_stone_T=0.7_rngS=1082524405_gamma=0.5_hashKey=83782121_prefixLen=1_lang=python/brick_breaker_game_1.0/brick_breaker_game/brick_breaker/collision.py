"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure logic functions for detecting collisions
between game entities and determining appropriate responses.
"""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, other: Union[Brick, Paddle]) -> bool:
    """
    Check if a ball collides with a brick or paddle.
    
    Args:
        ball: The ball object to check collision for
        other: The brick or paddle object to check collision against
        
    Returns:
        bool: True if collision occurs, False otherwise
    """
    # Calculate the closest point on the rectangle to the circle
    closest_x = max(other.x, min(ball.x, other.x + other.width))
    closest_y = max(other.y, min(ball.y, other.y + other.height))
    
    # Calculate the distance between the circle's center and this closest point
    distance_x = ball.x - closest_x
    distance_y = ball.y - closest_y
    
    # If the distance is less than the circle's radius, an intersection occurs
    distance_squared = (distance_x ** 2) + (distance_y ** 2)
    return distance_squared < (ball.radius ** 2)


def resolve_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Resolve collision between ball and brick.
    
    This function handles the response when a ball hits a brick,
    including changing ball direction and marking brick as destroyed.
    
    Args:
        ball: The ball that collided with the brick
        brick: The brick that was hit by the ball
    """
    if brick.destroy():
        # Determine bounce direction based on where the ball hit the brick
        # Simple approach: bounce vertically if hit from top/bottom, horizontally otherwise
        ball.bounce('vertical')


def resolve_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Resolve collision between ball and paddle.
    
    This function handles the response when a ball hits the paddle,
    including changing ball direction based on where it hits the paddle.
    
    Args:
        ball: The ball that collided with the paddle
        paddle: The paddle that was hit by the ball
    """
    # Determine bounce direction based on where the ball hit the paddle
    # Simple approach: bounce vertically
    ball.bounce('vertical')
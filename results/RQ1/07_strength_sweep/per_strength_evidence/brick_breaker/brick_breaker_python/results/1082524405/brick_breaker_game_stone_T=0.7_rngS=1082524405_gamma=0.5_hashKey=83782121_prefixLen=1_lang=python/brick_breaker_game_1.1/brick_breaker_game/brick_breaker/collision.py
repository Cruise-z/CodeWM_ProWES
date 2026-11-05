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
    including changing ball direction and destroying the brick.
    
    Args:
        ball: The ball that collided with the brick
        brick: The brick that was hit
    """
    if brick.destroy():
        # Determine bounce direction based on where the ball hit the brick
        ball_center_x = ball.x
        ball_center_y = ball.y
        
        brick_center_x = brick.x + brick.width / 2
        brick_center_y = brick.y + brick.height / 2
        
        # Simple horizontal/vertical bounce logic
        if abs(ball_center_x - brick_center_x) > abs(ball_center_y - brick_center_y):
            # Hit from left or right
            ball.bounce('horizontal')
        else:
            # Hit from top or bottom
            ball.bounce('vertical')


def resolve_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Resolve collision between ball and paddle.
    
    This function handles the response when a ball hits the paddle,
    including changing ball direction based on where it hits the paddle.
    
    Args:
        ball: The ball that collided with the paddle
        paddle: The paddle that was hit
    """
    # Determine bounce direction based on where the ball hit the paddle
    ball_center_x = ball.x
    
    paddle_center_x = paddle.x + paddle.width / 2
    
    # Simple horizontal bounce logic
    if ball_center_x < paddle_center_x:
        # Hit on the left side of the paddle
        ball.bounce('horizontal')
    else:
        # Hit on the right side of the paddle
        ball.bounce('horizontal')
    
    # Always bounce vertically when hitting the paddle
    ball.bounce('vertical')
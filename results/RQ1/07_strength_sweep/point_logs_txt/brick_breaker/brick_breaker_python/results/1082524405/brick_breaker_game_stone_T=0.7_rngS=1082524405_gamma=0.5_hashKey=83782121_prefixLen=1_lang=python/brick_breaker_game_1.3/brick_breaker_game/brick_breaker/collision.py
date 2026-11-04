"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure collision rules that determine when objects
interact with each other and how they should respond.
"""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, other: Union[Brick, Paddle]) -> bool:
    """
    Check if the ball collides with a brick or paddle.
    
    Args:
        ball: The ball object to check collision for
        other: The brick or paddle object to check collision against
        
    Returns:
        bool: True if there is a collision, False otherwise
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
    Resolve the collision between the ball and a brick.
    
    This function updates the ball's direction based on which side of the
    brick was hit, and marks the brick as destroyed.
    
    Args:
        ball: The ball involved in the collision
        brick: The brick involved in the collision
    """
    # Simple collision resolution - bounce off the brick
    # In a more complex implementation, we might want to determine
    # the exact side of the brick that was hit for more realistic bouncing
    ball.bounce('vertical')
    brick.destroy()


def resolve_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Resolve the collision between the ball and the paddle.
    
    This function updates the ball's direction based on where it hit
    the paddle.
    
    Args:
        ball: The ball involved in the collision
        paddle: The paddle involved in the collision
    """
    # Simple collision resolution - bounce off the paddle
    ball.bounce('vertical')
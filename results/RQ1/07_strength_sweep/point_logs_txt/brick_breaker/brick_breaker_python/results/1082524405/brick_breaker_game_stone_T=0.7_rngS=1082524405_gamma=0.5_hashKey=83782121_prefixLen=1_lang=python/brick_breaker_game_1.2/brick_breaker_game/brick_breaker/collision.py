"""
Collision detection and response for the Brick Breaker game.

This module provides functions to detect collisions between game entities
and determine appropriate responses.
"""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, entity: Union[Brick, Paddle]) -> bool:
    """
    Check if the ball collides with a brick or paddle.
    
    Args:
        ball: The ball object to check collision for
        entity: The brick or paddle object to check collision against
        
    Returns:
        bool: True if there is a collision, False otherwise
    """
    # Calculate the closest point on the entity to the ball
    closest_x = max(entity.x, min(ball.x, entity.x + entity.width))
    closest_y = max(entity.y, min(ball.y, entity.y + entity.height))
    
    # Calculate the distance between the ball's center and this closest point
    distance_x = ball.x - closest_x
    distance_y = ball.y - closest_y
    
    # If the distance is less than the ball's radius, there's a collision
    distance_squared = (distance_x ** 2) + (distance_y ** 2)
    return distance_squared < (ball.radius ** 2)


def resolve_ball_collision(ball: Ball, entity: Union[Brick, Paddle]) -> None:
    """
    Resolve collision response for the ball with a brick or paddle.
    
    Args:
        ball: The ball object involved in the collision
        entity: The brick or paddle object involved in the collision
    """
    # For simplicity in this implementation, we'll just reverse the ball's vertical velocity
    # In a more complex implementation, we might calculate the exact bounce angle
    ball.bounce('vertical')
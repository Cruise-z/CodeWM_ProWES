"""
Collision detection rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between
game entities and determining appropriate responses.
"""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, entity: Union[Brick, Paddle]) -> bool:
    """
    Check if the ball collides with a brick or paddle.
    
    This function determines whether the ball intersects with the given 
    entity (brick or paddle) based on their positions and dimensions.
    
    Args:
        ball: The ball object to check collision for
        entity: The brick or paddle object to check collision against
        
    Returns:
        bool: True if there is a collision, False otherwise
    """
    # Calculate the closest point on the entity to the ball's center
    closest_x = max(entity.x, min(ball.x, entity.x + entity.width))
    closest_y = max(entity.y, min(ball.y, entity.y + entity.height))
    
    # Calculate the distance between the ball's center and this closest point
    distance_x = ball.x - closest_x
    distance_y = ball.y - closest_y
    
    # If the distance is less than the ball's radius, there's a collision
    return (distance_x ** 2 + distance_y ** 2) <= (ball.radius ** 2)


def handle_ball_collision(ball: Ball, entity: Union[Brick, Paddle]) -> None:
    """
    Handle collision response for the ball with a brick or paddle.
    
    This function updates the ball's direction based on which side of the
    entity it collided with.
    
    Args:
        ball: The ball object involved in the collision
        entity: The brick or paddle object the ball collided with
    """
    # Calculate the center of the entity
    entity_center_x = entity.x + entity.width / 2
    entity_center_y = entity.y + entity.height / 2
    
    # Calculate the relative position of the ball to the entity center
    rel_x = ball.x - entity_center_x
    rel_y = ball.y - entity_center_y
    
    # Determine which side was hit based on the relative position
    if abs(rel_x) > abs(rel_y):
        # Hit from left or right
        ball.bounce('x')
    else:
        # Hit from top or bottom
        ball.bounce('y')
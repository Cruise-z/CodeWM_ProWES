"""
Collision detection and response for the Brick Breaker game.

This module provides functions to detect collisions between game entities
and determine appropriate responses.
"""

from typing import Tuple
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, entity: object) -> bool:
    """
    Check if the ball collides with a given entity.
    
    Args:
        ball: The ball object to check collision for
        entity: The entity to check collision against (Brick or Paddle)
        
    Returns:
        True if collision occurs, False otherwise
    """
    # Get the bounding box of the entity
    if isinstance(entity, Brick):
        left, top, right, bottom = entity.get_bounds()
    elif isinstance(entity, Paddle):
        left, top, right, bottom = entity.get_bounds()
    else:
        # Unsupported entity type
        return False
    
    # Calculate the closest point on the rectangle to the circle
    closest_x = max(left, min(ball.x, right))
    closest_y = max(top, min(ball.y, bottom))
    
    # Calculate the distance between the circle's center and this closest point
    distance_x = ball.x - closest_x
    distance_y = ball.y - closest_y
    
    # If the distance is less than the circle's radius, an intersection occurs
    distance_squared = (distance_x ** 2) + (distance_y ** 2)
    radius_squared = ball.radius ** 2
    
    return distance_squared < radius_squared


def handle_ball_collision(ball: Ball, entity: object) -> None:
    """
    Handle collision response for the ball with a given entity.
    
    Args:
        ball: The ball object involved in collision
        entity: The entity that the ball collided with (Brick or Paddle)
    """
    # Determine collision direction based on relative positions
    if isinstance(entity, Brick):
        # For bricks, bounce in the direction opposite to the collision
        # Simple approach: bounce vertically if hit from top/bottom, horizontally otherwise
        ball.bounce('vertical')
    elif isinstance(entity, Paddle):
        # For paddle, bounce based on where the ball hits the paddle
        # Get paddle bounds
        paddle_left, paddle_top, paddle_right, paddle_bottom = entity.get_bounds()
        
        # Calculate where the ball hit the paddle
        hit_pos = (ball.x - paddle_left) / (paddle_right - paddle_left)
        
        # Determine bounce direction based on hit position
        # Hit near center: bounce straight up
        # Hit near edges: bounce at angle
        if hit_pos < 0.3:
            # Hit on left side
            ball.bounce('horizontal')
        elif hit_pos > 0.7:
            # Hit on right side
            ball.bounce('horizontal')
        else:
            # Hit in center area
            ball.bounce('vertical')
    else:
        # Unsupported entity type - do nothing
        pass
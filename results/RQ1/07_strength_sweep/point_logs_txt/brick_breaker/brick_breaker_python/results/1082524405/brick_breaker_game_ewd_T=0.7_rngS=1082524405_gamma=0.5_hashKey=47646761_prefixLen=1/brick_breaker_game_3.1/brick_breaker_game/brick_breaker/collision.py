"""
Collision detection module for the Brick Breaker game.

This module provides functions for detecting collisions between game objects
such as the ball and bricks, or the ball and paddle.
"""

from typing import Tuple
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, obj: object) -> bool:
    """
    Check if the ball collides with a given object.
    
    Args:
        ball: The ball object to check collision for
        obj: The object to check collision against (Brick or Paddle)
        
    Returns:
        True if collision occurred, False otherwise
    """
    # Get the bounds of both objects
    ball_left = ball.x - ball.radius
    ball_right = ball.x + ball.radius
    ball_top = ball.y - ball.radius
    ball_bottom = ball.y + ball.radius
    
    # Handle different object types
    if isinstance(obj, Brick):
        obj_left, obj_right, obj_top, obj_bottom = obj.get_bounds()
    elif isinstance(obj, Paddle):
        obj_left, obj_right, obj_top, obj_bottom = obj.get_bounds()
    else:
        # Unsupported object type
        return False
    
    # Check for collision
    return (ball_left < obj_right and
            ball_right > obj_left and
            ball_top < obj_bottom and
            ball_bottom > obj_top)


def resolve_collision(ball: Ball, obj: object) -> None:
    """
    Resolve collision between the ball and an object.
    
    This function determines the appropriate bounce direction based on
    which side of the object the ball hit.
    
    Args:
        ball: The ball object involved in the collision
        obj: The object the ball collided with (Brick or Paddle)
    """
    # Calculate centers
    ball_center_x = ball.x
    ball_center_y = ball.y
    
    if isinstance(obj, Brick):
        obj_left, obj_right, obj_top, obj_bottom = obj.get_bounds()
    elif isinstance(obj, Paddle):
        obj_left, obj_right, obj_top, obj_bottom = obj.get_bounds()
    else:
        return
    
    # Calculate distances to each edge
    dist_left = abs(ball_center_x - obj_left)
    dist_right = abs(ball_center_x - obj_right)
    dist_top = abs(ball_center_y - obj_top)
    dist_bottom = abs(ball_center_y - obj_bottom)
    
    # Find minimum distance
    min_dist = min(dist_left, dist_right, dist_top, dist_bottom)
    
    # Determine bounce direction based on closest edge
    if min_dist == dist_left or min_dist == dist_right:
        ball.bounce('horizontal')
    elif min_dist == dist_top or min_dist == dist_bottom:
        ball.bounce('vertical')
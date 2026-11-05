"""
Collision detection logic for the Brick Breaker game.

This module provides functions for detecting collisions between game entities
and determining appropriate responses.
"""

from typing import Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, other: object) -> bool:
    """
    Check if a ball collides with another object.
    
    Args:
        ball: The ball object to check collision for
        other: The other object (paddle or brick) to check collision against
        
    Returns:
        True if collision occurs, False otherwise
    """
    # Get bounds of the ball (treat as rectangle for collision detection)
    ball_left = ball.x - ball.radius
    ball_top = ball.y - ball.radius
    ball_right = ball.x + ball.radius
    ball_bottom = ball.y + ball.radius
    
    # Get bounds of the other object
    if isinstance(other, Paddle):
        other_left, other_top, other_right, other_bottom = other.get_bounds()
    elif isinstance(other, Brick):
        if not other.exists:
            return False  # Don't collide with destroyed bricks
        other_left, other_top, other_right, other_bottom = other.get_bounds()
    else:
        # Unsupported type for collision checking
        return False
    
    # Check for collision using axis-aligned bounding box (AABB) method
    return (
        ball_left < other_right and
        ball_right > other_left and
        ball_top < other_bottom and
        ball_bottom > other_top
    )


def handle_ball_collision(ball: Ball, other: object) -> None:
    """
    Handle collision response for the ball with another object.
    
    Args:
        ball: The ball object that collided
        other: The object the ball collided with
    """
    # Determine collision direction and respond appropriately
    if isinstance(other, (Paddle, Brick)):
        # Calculate center positions
        ball_center_x = ball.x
        ball_center_y = ball.y
        
        if isinstance(other, Paddle):
            other_left, other_top, other_right, other_bottom = other.get_bounds()
        else:  # Brick
            other_left, other_top, other_right, other_bottom = other.get_bounds()
        
        # Calculate relative positions
        ball_center_x_rel = ball_center_x - other_left
        ball_center_y_rel = ball_center_y - other_top
        
        # Calculate dimensions
        other_width = other_right - other_left
        other_height = other_bottom - other_top
        
        # Determine which side was hit
        # Calculate distances to each edge
        dist_left = ball_center_x_rel
        dist_right = other_width - ball_center_x_rel
        dist_top = ball_center_y_rel
        dist_bottom = other_height - ball_center_y_rel
        
        # Find minimum distance
        min_dist = min(dist_left, dist_right, dist_top, dist_bottom)
        
        # Bounce based on which side was hit
        if min_dist == dist_left or min_dist == dist_right:
            # Horizontal collision (left or right side)
            ball.bounce(horizontal=True)
        elif min_dist == dist_top or min_dist == dist_bottom:
            # Vertical collision (top or bottom side)
            ball.bounce(vertical=True)
    else:
        # Unknown object type - do nothing
        pass
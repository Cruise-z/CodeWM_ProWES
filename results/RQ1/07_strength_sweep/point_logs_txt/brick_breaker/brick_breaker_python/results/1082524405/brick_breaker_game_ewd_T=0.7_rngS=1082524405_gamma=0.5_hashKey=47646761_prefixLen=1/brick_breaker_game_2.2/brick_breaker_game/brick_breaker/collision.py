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
    
    This function determines whether the ball intersects with either a brick
    or a paddle based on their bounding boxes.
    
    Args:
        ball: The ball object to check collision for
        entity: The entity (brick or paddle) to check collision against
        
    Returns:
        True if there is a collision, False otherwise
    """
    # Get ball bounds
    ball_left = ball.x - ball.radius
    ball_top = ball.y - ball.radius
    ball_right = ball.x + ball.radius
    ball_bottom = ball.y + ball.radius
    
    # Get entity bounds
    if isinstance(entity, Brick):
        entity_left, entity_top, entity_right, entity_bottom = entity.get_bounds()
    elif isinstance(entity, Paddle):
        entity_left, entity_top, entity_right, entity_bottom = entity.get_bounds()
    else:
        # If entity is neither brick nor paddle, no collision possible
        return False
    
    # Check for collision
    return (
        ball_left < entity_right and
        ball_right > entity_left and
        ball_top < entity_bottom and
        ball_bottom > entity_top
    )


def handle_collision(ball: Ball, entity: object) -> None:
    """
    Handle collision response between ball and entity.
    
    This function determines the type of collision and updates the ball's
    direction accordingly.
    
    Args:
        ball: The ball object involved in collision
        entity: The entity (brick or paddle) that was hit
    """
    # Get ball bounds
    ball_left = ball.x - ball.radius
    ball_top = ball.y - ball.radius
    ball_right = ball.x + ball.radius
    ball_bottom = ball.y + ball.radius
    
    # Get entity bounds
    if isinstance(entity, Brick):
        entity_left, entity_top, entity_right, entity_bottom = entity.get_bounds()
    elif isinstance(entity, Paddle):
        entity_left, entity_top, entity_right, entity_bottom = entity.get_bounds()
    else:
        # No handling for unknown entity types
        return
    
    # Calculate overlap in each direction
    left_overlap = ball_right - entity_left
    right_overlap = entity_right - ball_left
    top_overlap = ball_bottom - entity_top
    bottom_overlap = entity_bottom - ball_top
    
    # Find minimum overlap to determine collision side
    min_overlap = min(left_overlap, right_overlap, top_overlap, bottom_overlap)
    
    # Determine collision side and respond appropriately
    if min_overlap == left_overlap or min_overlap == right_overlap:
        # Horizontal collision (left or right side)
        ball.bounce('horizontal')
    elif min_overlap == top_overlap or min_overlap == bottom_overlap:
        # Vertical collision (top or bottom side)
        ball.bounce('vertical')
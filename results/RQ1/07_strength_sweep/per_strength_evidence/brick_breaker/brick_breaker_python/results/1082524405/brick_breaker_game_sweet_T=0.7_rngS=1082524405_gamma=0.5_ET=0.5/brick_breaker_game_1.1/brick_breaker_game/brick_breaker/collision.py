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
    # Determine collision direction based on relative positions
    # This is a simplified approach for demonstration purposes
    
    # Calculate centers
    ball_center_x = ball.x
    ball_center_y = ball.y
    
    if isinstance(other, Paddle):
        other_left, other_top, other_right, other_bottom = other.get_bounds()
        other_center_x = (other_left + other_right) / 2
        other_center_y = (other_top + other_bottom) / 2
        
        # Simple collision response - bounce vertically if hitting paddle
        # This could be enhanced with more sophisticated physics
        ball.bounce(vertical=True)
        
    elif isinstance(other, Brick):
        if not other.exists:
            return  # Nothing to do with destroyed bricks
            
        other_left, other_top, other_right, other_bottom = other.get_bounds()
        other_center_x = (other_left + other_right) / 2
        other_center_y = (other_top + other_bottom) / 2
        
        # Simple collision response - bounce in both directions
        # In a real implementation, this would depend on where the ball hits the brick
        ball.bounce(horizontal=True, vertical=True)
        
        # Destroy the brick on collision
        other.destroy()
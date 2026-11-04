"""
Collision detection and response rules for the brick breaker game.

This module implements the core collision detection logic used by the game,
including ball-paddle collisions and ball-brick collisions.
"""

from typing import Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, other: object) -> bool:
    """
    Check if a ball collides with another object.
    
    This function determines whether a ball intersects with either a paddle
    or a brick based on their bounding boxes.
    
    Args:
        ball: The ball object to check collision for
        other: The other object (paddle or brick) to check collision against
        
    Returns:
        bool: True if collision occurs, False otherwise
    """
    # Get the bounding box of the other object
    if isinstance(other, Paddle):
        left, top, right, bottom = other.get_bounds()
    elif isinstance(other, Brick):
        left, top, right, bottom = other.get_bounds()
    else:
        # Unsupported object type
        return False
    
    # Check if ball's center is within the object's bounds
    # This is a simplified collision detection for a circle (ball) 
    # against a rectangle (paddle/brick)
    if ball.x >= left and ball.x <= right and ball.y >= top and ball.y <= bottom:
        return True
    
    # Check if any of the corners of the object are within the ball's radius
    # Top-left corner
    dx = ball.x - left
    dy = ball.y - top
    if dx*dx + dy*dy <= ball.radius * ball.radius:
        return True
    
    # Top-right corner
    dx = ball.x - right
    dy = ball.y - top
    if dx*dx + dy*dy <= ball.radius * ball.radius:
        return True
    
    # Bottom-left corner
    dx = ball.x - left
    dy = ball.y - bottom
    if dx*dx + dy*dy <= ball.radius * ball.radius:
        return True
    
    # Bottom-right corner
    dx = ball.x - right
    dy = ball.y - bottom
    if dx*dx + dy*dy <= ball.radius * ball.radius:
        return True
    
    return False


def handle_collision(ball: Ball, other: object) -> None:
    """
    Handle collision response between ball and another object.
    
    This function modifies the ball's velocity based on the type of object
    it collided with, implementing appropriate bounce behavior.
    
    Args:
        ball: The ball that has collided
        other: The object the ball has collided with (paddle or brick)
    """
    if isinstance(other, Paddle):
        # For paddle collision, bounce vertically
        ball.bounce(vertical=True)
    elif isinstance(other, Brick):
        # For brick collision, bounce in both directions
        # In a more complex implementation, this could depend on where
        # the ball hit the brick
        ball.bounce(horizontal=True, vertical=True)
"""
Collision detection rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between game entities
and determining appropriate responses.
"""

from typing import Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(obj1: object, obj2: object) -> bool:
    """
    Check if two game objects collide based on their bounding boxes.
    
    Args:
        obj1: First game object with a get_bounds() method
        obj2: Second game object with a get_bounds() method
        
    Returns:
        True if the objects collide, False otherwise
    """
    # Get bounding boxes for both objects
    bounds1 = obj1.get_bounds()
    bounds2 = obj2.get_bounds()
    
    # Extract coordinates
    left1, top1, right1, bottom1 = bounds1
    left2, top2, right2, bottom2 = bounds2
    
    # Check for collision using axis-aligned bounding box (AABB) method
    return not (right1 <= left2 or 
                right2 <= left1 or 
                bottom1 <= top2 or 
                bottom2 <= top1)


def handle_ball_collision(ball: Ball, obj: object) -> None:
    """
    Handle collision response for the ball with another object.
    
    Args:
        ball: The ball object that collided
        obj: The object the ball collided with (paddle or brick)
    """
    # Get the bounding boxes for both objects
    ball_bounds = ball.get_bounds()
    obj_bounds = obj.get_bounds()
    
    # Calculate overlap in each dimension
    ball_left, ball_top, ball_right, ball_bottom = ball_bounds
    obj_left, obj_top, obj_right, obj_bottom = obj_bounds
    
    # Calculate overlaps
    overlap_left = ball_right - obj_left
    overlap_right = obj_right - ball_left
    overlap_top = ball_bottom - obj_top
    overlap_bottom = obj_bottom - ball_top
    
    # Find minimum overlap to determine collision direction
    min_overlap = min(overlap_left, overlap_right, overlap_top, overlap_bottom)
    
    # Determine collision direction based on minimum overlap
    if min_overlap == overlap_left or min_overlap == overlap_right:
        ball.bounce('horizontal')
    elif min_overlap == overlap_top or min_overlap == overlap_bottom:
        ball.bounce('vertical')


def get_ball_bounds(ball: Ball) -> Tuple[float, float, float, float]:
    """
    Get the bounding box coordinates of the ball.
    
    Args:
        ball: The ball object
        
    Returns:
        Tuple of (left, top, right, bottom) coordinates
    """
    return (ball.x - ball.radius, ball.y - ball.radius, 
            ball.x + ball.radius, ball.y + ball.radius)


# Add the get_bounds method to Ball class dynamically
def _patch_ball_bounds():
    """Add get_bounds method to Ball class."""
    original_get_bounds = getattr(Ball, 'get_bounds', None)
    
    if original_get_bounds is None:
        def get_bounds(self):
            return (self.x - self.radius, self.y - self.radius,
                    self.x + self.radius, self.y + self.radius)
        
        Ball.get_bounds = get_bounds

# Apply the patch
_patch_ball_bounds()
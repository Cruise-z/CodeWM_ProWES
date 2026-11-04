"""
Collision detection rules for the Brick Breaker game.

This module provides pure collision detection functions used by the game logic
to determine when objects intersect or collide with each other.
"""

from typing import Dict, Tuple


def check_collision(obj1: Dict[str, float], obj2: Dict[str, float]) -> bool:
    """
    Check if two rectangular objects collide with each other.
    
    This function implements axis-aligned bounding box (AABB) collision detection.
    It takes two objects, each represented as a dictionary with 'x', 'y', 'width', 
    and 'height' keys, and determines if their bounding boxes overlap.
    
    Args:
        obj1 (Dict[str, float]): First object with keys 'x', 'y', 'width', 'height'
        obj2 (Dict[str, float]): Second object with keys 'x', 'y', 'width', 'height'
        
    Returns:
        bool: True if the objects collide, False otherwise
        
    Example:
        >>> obj1 = {'x': 0, 'y': 0, 'width': 10, 'height': 10}
        >>> obj2 = {'x': 5, 'y': 5, 'width': 10, 'height': 10}
        >>> check_collision(obj1, obj2)
        True
    """
    # Calculate the boundaries of the first object
    left1: float = obj1['x']
    right1: float = obj1['x'] + obj1['width']
    top1: float = obj1['y']
    bottom1: float = obj1['y'] + obj1['height']
    
    # Calculate the boundaries of the second object
    left2: float = obj2['x']
    right2: float = obj2['x'] + obj2['width']
    top2: float = obj2['y']
    bottom2: float = obj2['y'] + obj2['height']
    
    # Check if the rectangles overlap
    # If any of these conditions is true, there's no collision
    if (right1 <= left2 or   # obj1 is completely to the left of obj2
        right2 <= left1 or   # obj2 is completely to the left of obj1
        bottom1 <= top2 or   # obj1 is completely above obj2
        bottom2 <= top1):    # obj2 is completely above obj1
        return False
    
    # If none of the non-collision conditions are met, there must be a collision
    return True


def get_collision_direction(ball_pos: Tuple[float, float], 
                          brick_pos: Tuple[float, float],
                          brick_size: Tuple[float, float]) -> Tuple[bool, bool]:
    """
    Determine the direction of collision between a ball and a brick.
    
    This function helps determine whether a collision occurred from the left/right
    or top/bottom of the brick, which is useful for calculating bounce directions.
    
    Args:
        ball_pos (Tuple[float, float]): Current position of the ball (x, y)
        brick_pos (Tuple[float, float]): Position of the brick (x, y)
        brick_size (Tuple[float, float]): Size of the brick (width, height)
        
    Returns:
        Tuple[bool, bool]: A tuple of (horizontal_collision, vertical_collision)
                           where True indicates a collision from that direction
    """
    ball_x, ball_y = ball_pos
    brick_x, brick_y = brick_pos
    brick_width, brick_height = brick_size
    
    # Calculate the center positions
    ball_center_x = ball_x
    ball_center_y = ball_y
    brick_center_x = brick_x + brick_width / 2
    brick_center_y = brick_y + brick_height / 2
    
    # Calculate relative positions
    dx = ball_center_x - brick_center_x
    dy = ball_center_y - brick_center_y
    
    # Calculate half sizes
    half_width = brick_width / 2
    half_height = brick_height / 2
    
    # Check if collision occurred from horizontal or vertical direction
    # We consider a collision from a side if the ball's center is within the brick's 
    # corresponding half-size along that axis
    horizontal_collision = abs(dx) < (half_width + 1e-6)  # Small epsilon to handle floating point precision
    vertical_collision = abs(dy) < (half_height + 1e-6)
    
    return (horizontal_collision, vertical_collision)
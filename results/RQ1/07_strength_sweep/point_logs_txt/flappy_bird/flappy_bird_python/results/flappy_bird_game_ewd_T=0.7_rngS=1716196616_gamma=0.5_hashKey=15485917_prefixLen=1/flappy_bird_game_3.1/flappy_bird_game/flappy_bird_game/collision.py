"""Collision detection functions for the Flappy Bird game.

This module contains pure functions for detecting collisions between
the bird and game boundaries or pipes.
"""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """Check if the bird hits the top or bottom boundaries of the world.
    
    Args:
        bird: The bird instance to check
        world_height: The total height of the game world
        
    Returns:
        True if the bird hits either boundary, False otherwise
    """
    bird_bounds = bird.bounds()
    bird_top = bird_bounds[1]
    bird_bottom = bird_bounds[3]
    
    # Check if bird hits top or bottom boundary
    return bird_top < 0 or bird_bottom > world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """Check if the bird collides with a pipe.
    
    This function checks collision with both the upper and lower pipe regions.
    
    Args:
        bird: The bird instance to check
        pipe: The pipe instance to check against
        world_height: The total height of the game world
        
    Returns:
        True if the bird collides with the pipe, False otherwise
    """
    bird_bounds = bird.bounds()
    upper_region, lower_region = pipe.body_regions(world_height)
    
    # Check collision with upper pipe
    if rects_intersect(bird_bounds, upper_region):
        return True
    
    # Check collision with lower pipe
    if rects_intersect(bird_bounds, lower_region):
        return True
    
    return False


def rects_intersect(rect_a: Tuple[float, float, float, float], 
                   rect_b: Tuple[float, float, float, float]) -> bool:
    """Check if two rectangles intersect.
    
    Args:
        rect_a: First rectangle as (left, top, right, bottom)
        rect_b: Second rectangle as (left, top, right, bottom)
        
    Returns:
        True if the rectangles intersect, False otherwise
    """
    left_a, top_a, right_a, bottom_a = rect_a
    left_b, top_b, right_b, bottom_b = rect_b
    
    # Check if rectangles don't overlap
    if (right_a <= left_b or  # a is left of b
        right_b <= left_a or  # b is left of a
        bottom_a <= top_b or  # a is above b
        bottom_b <= top_a):   # b is above a
        return False
    
    return True
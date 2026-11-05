"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """
    Check if the bird has hit the top or bottom boundary of the world.
    
    Args:
        bird: The bird object to check
        world_height: The total height of the game world
        
    Returns:
        True if the bird has hit a boundary, False otherwise
    """
    left, top, right, bottom = bird.bounds()
    
    # Check if bird hits top or bottom boundary
    if top <= 0 or bottom >= world_height:
        return True
    
    return False


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird has hit the pipe (either upper or lower section).
    
    Args:
        bird: The bird object to check
        pipe: The pipe object to check against
        world_height: The total height of the game world
        
    Returns:
        True if the bird has hit the pipe, False otherwise
    """
    # Get the bounding boxes for the upper and lower pipe regions
    upper_pipe_region, lower_pipe_region = pipe.body_regions(world_height)
    
    # Get the bird's bounding box
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Check if bird intersects with either pipe region
    if (rects_intersect((bird_left, bird_top, bird_right, bird_bottom), upper_pipe_region) or
        rects_intersect((bird_left, bird_top, bird_right, bird_bottom), lower_pipe_region)):
        return True
    
    return False


def rects_intersect(a: Tuple[float, float, float, float], 
                   b: Tuple[float, float, float, float]) -> bool:
    """
    Check if two rectangles intersect.
    
    Args:
        a: First rectangle as (left, top, right, bottom)
        b: Second rectangle as (left, top, right, bottom)
        
    Returns:
        True if the rectangles intersect, False otherwise
    """
    a_left, a_top, a_right, a_bottom = a
    b_left, b_top, b_right, b_bottom = b
    
    # Check if rectangles don't overlap
    if (a_right <= b_left or  # a is to the left of b
        a_left >= b_right or  # a is to the right of b
        a_bottom <= b_top or  # a is above b
        a_top >= b_bottom):   # a is below b
        return False
    
    return True
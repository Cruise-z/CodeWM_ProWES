"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def rects_intersect(a: Tuple[float, float, float, float], 
                   b: Tuple[float, float, float, float]) -> bool:
    """Check if two rectangles intersect.
    
    Rectangles are defined as (left, top, right, bottom).
    Two rectangles intersect if their projections on both axes overlap.
    
    Args:
        a: First rectangle as (left, top, right, bottom)
        b: Second rectangle as (left, top, right, bottom)
        
    Returns:
        True if rectangles intersect, False otherwise
    """
    a_left, a_top, a_right, a_bottom = a
    b_left, b_top, b_right, b_bottom = b
    
    # Check if rectangles don't overlap on either axis
    if (a_right <= b_left or 
        b_right <= a_left or 
        a_bottom <= b_top or 
        b_bottom <= a_top):
        return False
    
    return True


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """Check if the bird hits the top or bottom boundary of the world.
    
    Args:
        bird: The bird object to check
        world_height: Total height of the game world
        
    Returns:
        True if bird hits top or bottom boundary, False otherwise
    """
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Check if bird hits top or bottom boundary
    if bird_top <= 0 or bird_bottom >= world_height:
        return True
    
    return False


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """Check if the bird collides with a pipe.
    
    Args:
        bird: The bird object to check
        pipe: The pipe object to check
        world_height: Total height of the game world
        
    Returns:
        True if bird collides with pipe, False otherwise
    """
    # Get bird's bounding box
    bird_bounds = bird.bounds()
    
    # Get pipe's body regions (upper and lower pipes)
    upper_region, lower_region = pipe.body_regions(world_height)
    
    # Check if bird intersects with either pipe region
    if rects_intersect(bird_bounds, upper_region) or rects_intersect(bird_bounds, lower_region):
        return True
    
    return False
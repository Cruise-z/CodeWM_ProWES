"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def rects_intersect(a: Tuple[float, float, float, float], 
                   b: Tuple[float, float, float, float]) -> bool:
    """
    Determine if two rectangles intersect.
    
    Args:
        a: First rectangle as (left, top, right, bottom)
        b: Second rectangle as (left, top, right, bottom)
        
    Returns:
        True if rectangles intersect, False otherwise
    """
    a_left, a_top, a_right, a_bottom = a
    b_left, b_top, b_right, b_bottom = b
    
    # Check if rectangles don't overlap
    if (a_right <= b_left or 
        b_right <= a_left or 
        a_bottom <= b_top or 
        b_bottom <= a_top):
        return False
    
    return True


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """
    Check if the bird hits the top or bottom boundaries.
    
    Args:
        bird: The bird object
        world_height: Total height of the game world
        
    Returns:
        True if bird hits boundary, False otherwise
    """
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Check if bird hits top or bottom boundary
    if bird_top <= 0.0 or bird_bottom >= world_height:
        return True
    
    return False


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird collides with a pipe.
    
    Args:
        bird: The bird object
        pipe: The pipe object
        world_height: Total height of the game world
        
    Returns:
        True if bird collides with pipe, False otherwise
    """
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    bird_rect = (bird_left, bird_top, bird_right, bird_bottom)
    
    # Get pipe body regions
    upper_region, lower_region = pipe.body_regions(world_height)
    
    # Check if bird intersects with either pipe region
    if rects_intersect(bird_rect, upper_region) or rects_intersect(bird_rect, lower_region):
        return True
    
    return False
"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """
    Check if the bird hits the top or bottom boundary of the world.

    Args:
        bird: The bird object to check
        world_height: Height of the game world

    Returns:
        True if the bird hits a boundary, False otherwise
    """
    bird_bounds = bird.bounds()
    top_bound = bird_bounds[1]
    bottom_bound = bird_bounds[3]
    
    return top_bound < 0 or bottom_bound > world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird collides with a pipe.

    Args:
        bird: The bird object to check
        pipe: The pipe object to check against
        world_height: Height of the game world

    Returns:
        True if the bird collides with the pipe, False otherwise
    """
    # Get bird bounding box
    bird_bounds = bird.bounds()
    
    # Get pipe body regions (upper and lower sections)
    upper_region, lower_region = pipe.body_regions(world_height)
    
    # Check collision with either pipe section
    return (rects_intersect(bird_bounds, upper_region) or 
            rects_intersect(bird_bounds, lower_region))


def rects_intersect(a: Tuple[float, float, float, float], 
                   b: Tuple[float, float, float, float]) -> bool:
    """
    Check if two rectangles intersect.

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
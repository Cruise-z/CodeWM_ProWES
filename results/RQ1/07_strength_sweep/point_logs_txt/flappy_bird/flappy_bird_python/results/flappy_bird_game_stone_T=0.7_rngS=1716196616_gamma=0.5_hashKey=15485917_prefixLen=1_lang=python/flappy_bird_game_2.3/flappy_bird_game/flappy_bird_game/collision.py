"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """
    Check if the bird hits the top or bottom boundary of the world.

    Args:
        bird: The bird object
        world_height: Height of the game world

    Returns:
        True if bird hits boundary, False otherwise
    """
    bird_bounds = bird.bounds()
    _, top, _, bottom = bird_bounds
    
    # Check if bird hits top or bottom boundary
    return top < 0 or bottom > world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird collides with a pipe.

    Args:
        bird: The bird object
        pipe: The pipe object
        world_height: Height of the game world

    Returns:
        True if bird collides with pipe, False otherwise
    """
    bird_bounds = bird.bounds()
    bird_left, bird_top, bird_right, bird_bottom = bird_bounds
    
    # Get pipe body regions
    upper_region, lower_region = pipe.body_regions(world_height)
    upper_left, upper_top, upper_right, upper_bottom = upper_region
    lower_left, lower_top, lower_right, lower_bottom = lower_region
    
    # Check collision with upper pipe
    if rects_intersect((bird_left, bird_top, bird_right, bird_bottom),
                       (upper_left, upper_top, upper_right, upper_bottom)):
        return True
    
    # Check collision with lower pipe
    if rects_intersect((bird_left, bird_top, bird_right, bird_bottom),
                       (lower_left, lower_top, lower_right, lower_bottom)):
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
        True if rectangles intersect, False otherwise
    """
    a_left, a_top, a_right, a_bottom = a
    b_left, b_top, b_right, b_bottom = b
    
    # Check if rectangles don't intersect
    if (a_right <= b_left or 
        a_left >= b_right or 
        a_bottom <= b_top or 
        a_top >= b_bottom):
        return False
    
    return True
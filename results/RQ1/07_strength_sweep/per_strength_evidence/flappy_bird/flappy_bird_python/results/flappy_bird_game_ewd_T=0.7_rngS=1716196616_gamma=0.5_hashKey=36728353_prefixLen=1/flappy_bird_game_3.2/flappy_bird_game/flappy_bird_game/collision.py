"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """
    Check if the bird has hit the top or bottom boundary of the world.

    Args:
        bird: The Bird instance to check
        world_height: The total height of the game world

    Returns:
        True if the bird has hit a boundary, False otherwise
    """
    bird_bounds = bird.bounds()
    _, top, _, bottom = bird_bounds
    
    # Check if bird hits top or bottom boundary
    return top < 0 or bottom > world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird has hit the pipe (upper or lower body).

    Args:
        bird: The Bird instance to check
        pipe: The Pipe instance to check against
        world_height: The total height of the game world

    Returns:
        True if the bird has hit the pipe, False otherwise
    """
    bird_bounds = bird.bounds()
    upper_pipe_region, lower_pipe_region = pipe.body_regions(world_height)
    
    # Check if bird collides with either pipe region
    return (rects_intersect(bird_bounds, upper_pipe_region) or 
            rects_intersect(bird_bounds, lower_pipe_region))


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
    if (a_right <= b_left or 
        a_left >= b_right or 
        a_bottom <= b_top or 
        a_top >= b_bottom):
        return False
    
    # If we get here, they must intersect
    return True
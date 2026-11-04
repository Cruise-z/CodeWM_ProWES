"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """
    Check if the bird hits the top or bottom boundary of the world.

    Args:
        bird: The bird object to check
        world_height: The total height of the game world

    Returns:
        True if the bird hits a boundary, False otherwise
    """
    left, top, right, bottom = bird.bounds()
    return top < 0 or bottom > world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird collides with a pipe.

    Args:
        bird: The bird object to check
        pipe: The pipe object to check
        world_height: The total height of the game world

    Returns:
        True if the bird collides with the pipe, False otherwise
    """
    # Get the bird's bounding box
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get the pipe's body regions (upper and lower pipe sections)
    upper_pipe_region, lower_pipe_region = pipe.body_regions(world_height)
    
    # Check if bird intersects with either pipe region
    return (rects_intersect((bird_left, bird_top, bird_right - bird_left, bird_bottom - bird_top),
                           upper_pipe_region) or
            rects_intersect((bird_left, bird_top, bird_right - bird_left, bird_bottom - bird_top),
                           lower_pipe_region))


def rects_intersect(rect_a: Tuple[float, float, float, float], 
                   rect_b: Tuple[float, float, float, float]) -> bool:
    """
    Determine if two rectangles intersect.

    Args:
        rect_a: First rectangle as (x, y, width, height)
        rect_b: Second rectangle as (x, y, width, height)

    Returns:
        True if the rectangles intersect, False otherwise
    """
    a_left, a_top, a_width, a_height = rect_a
    b_left, b_top, b_width, b_height = rect_b
    
    a_right = a_left + a_width
    a_bottom = a_top + a_height
    b_right = b_left + b_width
    b_bottom = b_top + b_height
    
    # Check if rectangles don't overlap
    if (a_left >= b_right or 
        a_right <= b_left or 
        a_top >= b_bottom or 
        a_bottom <= b_top):
        return False
    
    return True
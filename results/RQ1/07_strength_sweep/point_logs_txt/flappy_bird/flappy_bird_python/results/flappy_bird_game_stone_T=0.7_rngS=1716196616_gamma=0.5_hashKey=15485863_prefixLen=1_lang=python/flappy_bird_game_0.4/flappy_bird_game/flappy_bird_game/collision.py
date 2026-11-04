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
    top = bird_bounds[1]
    bottom = bird_bounds[3]
    
    return top < 0 or bottom > world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird hits any part of the pipe (upper or lower body).

    Args:
        bird: The bird object
        pipe: The pipe object
        world_height: Height of the game world

    Returns:
        True if bird hits pipe, False otherwise
    """
    bird_bounds = bird.bounds()
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    return (rects_intersect(bird_bounds, upper_rect) or 
            rects_intersect(bird_bounds, lower_rect))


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
    
    # Rectangles overlap
    return True
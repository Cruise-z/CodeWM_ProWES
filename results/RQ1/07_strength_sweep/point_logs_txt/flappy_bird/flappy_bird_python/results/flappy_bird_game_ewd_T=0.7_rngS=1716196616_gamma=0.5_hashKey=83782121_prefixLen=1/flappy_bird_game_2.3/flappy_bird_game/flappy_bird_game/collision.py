"""
Collision detection functions for the Flappy Bird game.
Contains pure functions for detecting collisions between bird and boundaries/pipes.
"""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """
    Check if the bird has hit the top or bottom boundaries of the world.

    Args:
        bird: The bird object to check
        world_height: The total height of the game world

    Returns:
        True if the bird has hit a boundary, False otherwise
    """
    left, top, right, bottom = bird.bounds()
    return top <= 0 or bottom >= world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird has hit any part of the pipe (upper or lower body).

    Args:
        bird: The bird object to check
        pipe: The pipe object to check against
        world_height: The total height of the game world

    Returns:
        True if the bird has hit the pipe, False otherwise
    """
    # Get the bird's bounding box
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get the pipe's body regions (upper and lower pipes)
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Check if bird intersects with either pipe region
    return (rects_intersect((bird_left, bird_top, bird_right, bird_bottom), upper_rect) or
            rects_intersect((bird_left, bird_top, bird_right, bird_bottom), lower_rect))


def rects_intersect(a: Tuple[float, float, float, float], 
                   b: Tuple[float, float, float, float]) -> bool:
    """
    Determine if two rectangles intersect.
    
    Rectangles are defined as tuples of (left, top, right, bottom).
    Two rectangles intersect if their areas overlap (touching edges don't count as intersecting).

    Args:
        a: First rectangle as (left, top, right, bottom)
        b: Second rectangle as (left, top, right, bottom)

    Returns:
        True if the rectangles intersect, False otherwise
    """
    a_left, a_top, a_right, a_bottom = a
    b_left, b_top, b_right, b_bottom = b
    
    # Check if rectangles don't intersect
    if (a_right <= b_left or   # a is to the left of b
        a_left >= b_right or   # a is to the right of b
        a_bottom <= b_top or   # a is above b
        a_top >= b_bottom):    # a is below b
        return False
    
    # If we reach here, rectangles must intersect
    return True
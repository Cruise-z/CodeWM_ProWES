"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """Check if the bird has hit the top or bottom boundaries.
    
    Args:
        bird (Bird): The bird object to check.
        world_height (int): Height of the game world.
        
    Returns:
        bool: True if the bird hits a boundary, False otherwise.
    """
    left, top, right, bottom = bird.bounds()
    return top < 0 or bottom > world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """Check if the bird has hit any part of the pipe.
    
    Args:
        bird (Bird): The bird object to check.
        pipe (Pipe): The pipe object to check against.
        world_height (int): Height of the game world.
        
    Returns:
        bool: True if the bird hits the pipe, False otherwise.
    """
    # Get the bounding boxes for the pipe regions
    upper_region, lower_region = pipe.body_regions(world_height)
    
    # Get the bird's bounding box
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Check if bird intersects with either pipe region
    return (rects_intersect((bird_left, bird_top, bird_right, bird_bottom), upper_region) or
            rects_intersect((bird_left, bird_top, bird_right, bird_bottom), lower_region))


def rects_intersect(a: Tuple[float, float, float, float], 
                    b: Tuple[float, float, float, float]) -> bool:
    """Check if two rectangles intersect.
    
    Args:
        a (Tuple[float, float, float, float]): Rectangle a (left, top, right, bottom).
        b (Tuple[float, float, float, float]): Rectangle b (left, top, right, bottom).
        
    Returns:
        bool: True if the rectangles intersect, False otherwise.
    """
    a_left, a_top, a_right, a_bottom = a
    b_left, b_top, b_right, b_bottom = b
    
    # Check if rectangles don't overlap
    if (a_right <= b_left or  # a is left of b
        a_left >= b_right or  # a is right of b
        a_bottom <= b_top or  # a is above b
        a_top >= b_bottom):   # a is below b
        return False
    
    return True
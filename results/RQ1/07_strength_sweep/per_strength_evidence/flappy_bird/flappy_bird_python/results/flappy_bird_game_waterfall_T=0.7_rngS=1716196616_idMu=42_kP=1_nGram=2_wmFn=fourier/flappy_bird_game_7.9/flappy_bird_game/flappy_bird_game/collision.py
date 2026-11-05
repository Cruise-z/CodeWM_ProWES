"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """Check if the bird has hit the top or bottom boundaries.
    
    Args:
        bird (Bird): The bird instance to check.
        world_height (int): Height of the game world.
        
    Returns:
        bool: True if the bird hits a boundary, False otherwise.
    """
    bird_bounds = bird.bounds()
    top_bound = bird_bounds[1]  # y-coordinate of top of bird
    bottom_bound = bird_bounds[3]  # y-coordinate of bottom of bird
    
    return top_bound < 0 or bottom_bound > world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """Check if the bird has hit any part of the pipe (upper or lower body).
    
    Args:
        bird (Bird): The bird instance to check.
        pipe (Pipe): The pipe instance to check against.
        world_height (int): Height of the game world.
        
    Returns:
        bool: True if the bird hits the pipe, False otherwise.
    """
    # Get bird's bounding box
    bird_bounds = bird.bounds()
    
    # Get pipe's body regions
    upper_region, lower_region = pipe.body_regions(world_height)
    
    # Check if bird intersects with either pipe region
    return (rects_intersect(bird_bounds, upper_region) or 
            rects_intersect(bird_bounds, lower_region))


def rects_intersect(a: Tuple[float, float, float, float], 
                   b: Tuple[float, float, float, float]) -> bool:
    """Check if two rectangles intersect.
    
    Args:
        a (Tuple[float, float, float, float]): Rectangle a (left, top, right, bottom).
        b (Tuple[float, float, float, float]): Rectangle b (left, top, right, bottom).
        
    Returns:
        bool: True if the rectangles intersect, False otherwise.
    """
    left_a, top_a, right_a, bottom_a = a
    left_b, top_b, right_b, bottom_b = b
    
    # Check if rectangles don't overlap
    if (right_a <= left_b or  # a is left of b
        right_b <= left_a or  # b is left of a
        bottom_a <= top_b or  # a is above b
        bottom_b <= top_a):   # b is above a
        return False
        
    return True
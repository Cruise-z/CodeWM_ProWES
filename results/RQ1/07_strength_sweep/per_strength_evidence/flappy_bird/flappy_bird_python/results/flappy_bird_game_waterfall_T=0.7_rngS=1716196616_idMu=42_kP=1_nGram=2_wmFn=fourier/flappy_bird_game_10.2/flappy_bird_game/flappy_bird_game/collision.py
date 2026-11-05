"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """Check if the bird hits the top or bottom boundary of the world.
    
    Args:
        bird (Bird): The bird instance to check.
        world_height (int): The height of the game world.
        
    Returns:
        bool: True if the bird hits a boundary, False otherwise.
    """
    left, top, right, bottom = bird.bounds()
    return top < 0 or bottom > world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """Check if the bird collides with a pipe.
    
    Args:
        bird (Bird): The bird instance to check.
        pipe (Pipe): The pipe instance to check.
        world_height (int): The height of the game world.
        
    Returns:
        bool: True if the bird collides with the pipe, False otherwise.
    """
    # Get the bounding boxes for bird and pipe
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get the pipe body regions
    upper_rect, lower_rect = pipe.body_regions(world_height)
    upper_left, upper_top, upper_right, upper_bottom = upper_rect
    lower_left, lower_top, lower_right, lower_bottom = lower_rect
    
    # Check if bird intersects with either pipe region
    return (rects_intersect((bird_left, bird_top, bird_right, bird_bottom),
                           (upper_left, upper_top, upper_right, upper_bottom)) or
            rects_intersect((bird_left, bird_top, bird_right, bird_bottom),
                           (lower_left, lower_top, lower_right, lower_bottom)))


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
    
    return (a_left < b_right and 
            a_right > b_left and 
            a_top < b_bottom and 
            a_bottom > b_top)
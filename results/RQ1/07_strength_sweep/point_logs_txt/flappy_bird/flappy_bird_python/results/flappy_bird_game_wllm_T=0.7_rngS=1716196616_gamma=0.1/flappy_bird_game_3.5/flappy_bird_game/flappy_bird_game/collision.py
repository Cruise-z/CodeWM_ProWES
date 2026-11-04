"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """Check if the bird hits the top or bottom boundary of the world.
    
    Args:
        bird: The bird object to check
        world_height: The total height of the game world
        
    Returns:
        True if the bird hits a boundary, False otherwise
    """
    left, top, right, bottom = bird.bounds()
    return top < 0 or bottom > world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """Check if the bird collides with a pipe.
    
    This function checks collision against both the upper and lower pipe regions.
    
    Args:
        bird: The bird object to check
        pipe: The pipe object to check against
        world_height: The total height of the game world
        
    Returns:
        True if the bird collides with the pipe, False otherwise
    """
    # Get the bird's bounding box
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get the pipe's body regions (upper and lower pipes)
    upper_region, lower_region = pipe.body_regions(world_height)
    upper_left, upper_top, upper_right, upper_bottom = upper_region
    lower_left, lower_top, lower_right, lower_bottom = lower_region
    
    # Check if bird intersects with upper pipe
    if (bird_left < upper_right and 
        bird_right > upper_left and 
        bird_top < upper_bottom and 
        bird_bottom > upper_top):
        return True
    
    # Check if bird intersects with lower pipe
    if (bird_left < lower_right and 
        bird_right > lower_left and 
        bird_top < lower_bottom and 
        bird_bottom > lower_top):
        return True
    
    return False


def rects_intersect(a: Tuple[float, float, float, float], 
                   b: Tuple[float, float, float, float]) -> bool:
    """Check if two rectangles intersect.
    
    Args:
        a: First rectangle as (left, top, right, bottom)
        b: Second rectangle as (left, top, right, bottom)
        
    Returns:
        True if the rectangles intersect, False otherwise
    """
    a_left, a_top, a_right, a_bottom = a
    b_left, b_top, b_right, b_bottom = b
    
    return (a_left < b_right and 
            a_right > b_left and 
            a_top < b_bottom and 
            a_bottom > b_top)
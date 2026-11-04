"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """Check if the bird hits the top or bottom boundaries of the world.
    
    Args:
        bird: The bird instance to check
        world_height: The total height of the game world
        
    Returns:
        True if the bird hits a boundary, False otherwise
    """
    # Get bird bounds
    left, top, right, bottom = bird.bounds()
    
    # Check if bird hits top or bottom boundary
    return top < 0 or bottom > world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """Check if the bird collides with a pipe.
    
    This function checks collision against both the upper and lower pipe regions.
    
    Args:
        bird: The bird instance to check
        pipe: The pipe instance to check against
        world_height: The total height of the game world
        
    Returns:
        True if the bird collides with the pipe, False otherwise
    """
    # Get bird bounds
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get pipe body regions
    upper_rect, lower_rect = pipe.body_regions(world_height)
    upper_left, upper_top, upper_right, upper_bottom = upper_rect
    lower_left, lower_top, lower_right, lower_bottom = lower_rect
    
    # Check collision with upper pipe
    if (rects_intersect((bird_left, bird_top, bird_right, bird_bottom),
                        (upper_left, upper_top, upper_right, upper_bottom))):
        return True
    
    # Check collision with lower pipe
    if (rects_intersect((bird_left, bird_top, bird_right, bird_bottom),
                        (lower_left, lower_top, lower_right, lower_bottom))):
        return True
    
    return False


def rects_intersect(a: Tuple[float, float, float, float], 
                    b: Tuple[float, float, float, float]) -> bool:
    """Check if two rectangles intersect.
    
    Each rectangle is defined by (left, top, right, bottom) coordinates.
    
    Args:
        a: First rectangle as (left, top, right, bottom)
        b: Second rectangle as (left, top, right, bottom)
        
    Returns:
        True if the rectangles intersect, False otherwise
    """
    a_left, a_top, a_right, a_bottom = a
    b_left, b_top, b_right, b_bottom = b
    
    # Check if rectangles don't intersect
    if (a_right <= b_left or  # a is left of b
        a_left >= b_right or  # a is right of b
        a_bottom <= b_top or  # a is above b
        a_top >= b_bottom):   # a is below b
        return False
    
    return True
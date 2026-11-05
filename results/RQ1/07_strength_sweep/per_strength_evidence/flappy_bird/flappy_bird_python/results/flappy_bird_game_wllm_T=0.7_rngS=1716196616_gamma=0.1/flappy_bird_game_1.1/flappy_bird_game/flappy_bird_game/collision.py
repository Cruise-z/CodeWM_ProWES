"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """Check if the bird hits the top or bottom boundary of the world.
    
    Args:
        bird: The bird entity to check
        world_height: The total height of the game world
        
    Returns:
        True if the bird hits a boundary, False otherwise
    """
    left, top, right, bottom = bird.bounds()
    return top <= 0 or bottom >= world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """Check if the bird collides with a pipe.
    
    This function checks collision against both the upper and lower pipe regions.
    
    Args:
        bird: The bird entity to check
        pipe: The pipe to check collision against
        world_height: The total height of the game world
        
    Returns:
        True if the bird collides with the pipe, False otherwise
    """
    # Get the bird's bounding box
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get the pipe's body regions (upper and lower pipes)
    upper_pipe, lower_pipe = pipe.body_regions(world_height)
    
    # Check collision with upper pipe
    if _rects_intersect((bird_left, bird_top, bird_right, bird_bottom), upper_pipe):
        return True
    
    # Check collision with lower pipe
    if _rects_intersect((bird_left, bird_top, bird_right, bird_bottom), lower_pipe):
        return True
    
    return False


def _rects_intersect(a: Tuple[float, float, float, float], 
                     b: Tuple[float, float, float, float]) -> bool:
    """Check if two rectangles intersect.
    
    Rectangles are defined as (left, top, right, bottom).
    
    Args:
        a: First rectangle coordinates
        b: Second rectangle coordinates
        
    Returns:
        True if rectangles intersect, False otherwise
    """
    a_left, a_top, a_right, a_bottom = a
    b_left, b_top, b_right, b_bottom = b
    
    # Check if rectangles don't overlap
    if (a_right <= b_left or 
        a_left >= b_right or 
        a_bottom <= b_top or 
        a_top >= b_bottom):
        return False
    
    # If we reach here, rectangles must intersect
    return True
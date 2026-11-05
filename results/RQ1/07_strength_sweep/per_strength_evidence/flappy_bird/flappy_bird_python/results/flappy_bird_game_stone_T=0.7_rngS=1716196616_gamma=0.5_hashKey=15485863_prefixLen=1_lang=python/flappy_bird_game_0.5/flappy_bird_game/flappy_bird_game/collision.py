"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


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
    
    return True


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """
    Check if the bird hits the top or bottom boundaries.
    
    Args:
        bird: The bird object
        world_height: Height of the game world
        
    Returns:
        True if bird hits boundary, False otherwise
    """
    bird_bounds = bird.bounds()
    bird_top = bird_bounds[1]
    bird_bottom = bird_bounds[3]
    
    # Hit top boundary
    if bird_top < 0:
        return True
    
    # Hit bottom boundary
    if bird_bottom > world_height:
        return True
    
    return False


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird hits the pipe (upper or lower body).
    
    Args:
        bird: The bird object
        pipe: The pipe object
        world_height: Height of the game world
        
    Returns:
        True if bird hits pipe, False otherwise
    """
    bird_bounds = bird.bounds()
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Check collision with upper pipe
    if rects_intersect(bird_bounds, upper_rect):
        return True
    
    # Check collision with lower pipe
    if rects_intersect(bird_bounds, lower_rect):
        return True
    
    return False